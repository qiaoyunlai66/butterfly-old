package com.redis.server.bean;

import com.framework.logging.PhLogger;
import com.redis.RedisHelper;
import com.redis.client.Bean.JsreportClientBean;
import com.redis.server.RedisServer;
import commons.LogMessage;
import org.apache.commons.lang.StringUtils;
import redis.clients.jedis.exceptions.JedisConnectionException;

import java.util.*;
import java.util.concurrent.*;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/11
 */
public class JsreportServerBean implements RedisServer {

    private final static PhLogger logger = PhLogger.getLogger(JsreportServerBean.class);

    private ExecutorService executor = Executors.newSingleThreadExecutor();
    private Map<String,Task> remainingTasks = new HashMap();
    private Task runningTask;
    private enum status{
        START,
        INPROCESS,
        COMPLETE,
        FAILED
    }

    private final static RedisServer JSREPORT_SUBSCRIPTION_SERVICE = new JsreportServerBean();

    private JsreportServerBean(){}

    public enum Status{
        CHANNEL_ALIVE,
        TASK_START,
    }

    @Override
    public synchronized void subscribe() {

        try {

            if(JsreportServer.getJsCommunicate().isSubscribed()){

                if(RedisHelper.channelHeartbeat(JsreportClientBean.JSREPORT_CHANNEL)){
                    return;
                }

                flush();
                doSubScribe();
                return;

            }

            if(runningTask==null){
                doSubScribe();
                return;
            }

            try {

                String name = null;

                synchronized (runningTask){
                    name = runningTask.getName();
                    runningTask.cancel(true);
                }

                remainingTasks.remove(name);

            }catch (Exception e){
                logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
                flush();
            }finally {
                if(runningTask!=null){
                    runningTask=null;
                }
            }

            doSubScribe();

        }catch (JedisConnectionException connEx) {

            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,connEx,"Redis connection failed : "+ connEx.getMessage());

        } catch (Exception ex) {

            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,ex);

        }

    }

    private void doSubScribe() throws Exception {

        String threadName = "Task_" + String.valueOf(System.currentTimeMillis()) + "_" + new Random().nextInt();

        Future<Reply> feature = executor.submit(new SubscriptionCallable(this, threadName));

        remainingTasks.put(threadName, new Task(feature, threadName));


    }

    @Override
    public boolean isSubscribed() {
        return JsreportServer.getJsCommunicate().isSubscribed();
    }

    public static RedisServer getSubscriptionService(){
        return JSREPORT_SUBSCRIPTION_SERVICE;
    }

    @Override
    public void flush() {

        try {

            executor.shutdownNow();

        }catch (Exception e){
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }finally {
            if(runningTask!=null){
                runningTask=null;
            }
            remainingTasks.clear();
            JsreportServer.getJsCommunicate().close();
            executor = Executors.newSingleThreadExecutor();
        }

    }

    protected void notifyStart(Thread thread) {
        runningTask = remainingTasks.get(thread.getName());
    }

    protected void notifyEnd(Thread thread) {
        remainingTasks.remove(thread.getName());
        runningTask = null;
    }

}

class SubscriptionCallable implements Callable {

    private final static PhLogger logger = PhLogger.getLogger(SubscriptionCallable.class);

    JsreportServerBean singleThreadExecutorTest;
    String name;

    public SubscriptionCallable(JsreportServerBean singleThreadExecutorTest, String name) throws Exception {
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

            JsreportServer.getJsCommunicate().subscribe();

            return new Reply(Reply.Status.TERMINATED,"Thread " + name+  "Subscription terminated.") ;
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
