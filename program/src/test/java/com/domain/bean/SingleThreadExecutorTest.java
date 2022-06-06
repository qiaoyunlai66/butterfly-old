package com.domain.bean;


import com.framework.logging.PhLogger;
import com.redis.subscribe.Reply;
import com.framework.logging.bean.LogMessage;
import junit.framework.TestCase;
import org.apache.commons.lang.StringUtils;
import org.junit.Test;
import redis.clients.jedis.exceptions.JedisConnectionException;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.*;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/11
 */
public class SingleThreadExecutorTest extends TestCase {

    private final static PhLogger logger = PhLogger.getLogger(SingleThreadExecutorTest.class);
    private ExecutorService executor = Executors.newSingleThreadExecutor();
    CountDownLatch countDownLatch = new CountDownLatch(10);
    private Map<String,Future> remainingTasks = new HashMap();
    private Future runningTask;
    private String runningTaskName;

    @Test
    public void testSingleThreadExecutor(){
       // doTest();
    }

    public void doTest(){

        boolean flag = true;
        try {
            for (int i = 0; i < 10; i++) {

                String threadName = String.valueOf(System.currentTimeMillis())+"_"+i;
                Future<Reply> future = executor.submit(new SubscriptionCallable(this, threadName));
                remainingTasks.put(threadName, future);

            }
        }catch (Exception e){
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }


        while (flag){
            try {
                Thread.sleep(2000);
                if(runningTask !=null) {
                    logger.info("current running task:" + runningTaskName+",remaining " + remainingTasks.keySet().size());
                }
            } catch (InterruptedException e) {
                logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
            }

            if(countDownLatch.getCount()==4){
                logger.info("shutting down task " + runningTaskName +"...");
                runningTask.cancel(true);
                logger.info("shutdown task "+runningTaskName+".");
                countDownLatch.countDown();
            }

            if(countDownLatch.getCount()==6){
                logger.info("Executing await task " + runningTaskName +"...");
                try {
                    executor.wait();
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                   logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
                }
                executor.notify();
                logger.info("notify task "+runningTaskName+".");
                countDownLatch.countDown();
            }

            if(countDownLatch.getCount()==0){
                flag =false;
            }
        }


        try {
            logger.info("count left:" + countDownLatch.getCount());
            countDownLatch.await();
            logger.info("count left:" + countDownLatch.getCount());
        } catch (InterruptedException e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }

    }

    public void notifyStart(Thread thread) {
        runningTask = remainingTasks.get(thread.getName());
        runningTaskName = thread.getName();
    }

    public void notifyEnd(Thread thread) {
        remainingTasks.remove(thread.getName());
        countDownLatch.countDown();

    }
}

class SubscriptionCallable implements Callable {

    private final static PhLogger logger = PhLogger.getLogger(SubscriptionCallable.class);

    SingleThreadExecutorTest singleThreadExecutorTest;
    String name;

    public SubscriptionCallable(SingleThreadExecutorTest singleThreadExecutorTest,String name) throws Exception {
        if(singleThreadExecutorTest==null|| StringUtils.isBlank(name)){
            throw new Exception("Invalid parameter.");
        }
        this.singleThreadExecutorTest = singleThreadExecutorTest;
        this.name = name;
    }


    @Override
    public Reply call() throws Exception {
        Thread thread = Thread.currentThread();
        try {
            thread.setName(name);
            singleThreadExecutorTest.notifyStart(thread);
            logger.info("Thread " + name + " starting...");
            Thread.sleep(3000);
            logger.info("Thread " + name + " Done.");
            return  new Reply(Reply.Status.TERMINATED,"Thread " + name+  "Subscription terminated.") ;
        } catch (JedisConnectionException connEx) {

            String msg = "Thread "+name+  "Subscribe failed, Redis connection failed : "+ connEx.getMessage();
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,connEx,msg);
            return new Reply(Reply.Status.ERROR,msg) ;

        } catch (Exception ex) {

            String msg = "Thread " +name+  "Subscribe failed : "+ ex.getMessage();

            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,msg);

            return new Reply(Reply.Status.ERROR,msg) ;

        }finally {
            singleThreadExecutorTest.notifyEnd(thread);
        }
    }

}


