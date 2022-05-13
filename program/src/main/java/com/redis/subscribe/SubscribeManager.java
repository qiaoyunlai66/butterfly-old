package com.redis.subscribe;

import com.framework.logging.PhLogger;
import com.redis.RedisHelper;
import com.redis.client.Bean.HeartBeatClientBean;
import commons.LogMessage;
import commons.redis.JedisConnectionFactory;
import org.apache.commons.lang.StringUtils;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPubSub;
import redis.clients.jedis.exceptions.JedisConnectionException;

import java.util.*;
import java.util.concurrent.*;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/11
 */
public class SubscribeManager {


    private final static PhLogger logger = PhLogger.getLogger(SubscribeManager.class);

    private ExecutorService executor;
    private SubscribeServer server;
    private Map<String, Task> remainingTasks;
    private Task runningTask;
    private String channel;

    protected SubscribeManager(String channel) {
        this.channel=channel;
        server = new SubscribeServer(channel);
        executor = Executors.newSingleThreadExecutor();
        remainingTasks = new HashMap<>();
    }

    public synchronized void subscribe() {

        try {

            if(server.isSubscribed()){

                if(RedisHelper.channelHeartbeat(channel)){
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

        Future<Reply> feature = executor.submit(new SubscriptionCallable(this, threadName,server));

        remainingTasks.put(threadName, new Task(feature, threadName));


    }

    public boolean isSubscribed() {
        return server.isSubscribed();
    }

    private void flush() {

        try {

            executor.shutdownNow();

        }catch (Exception e){
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }finally {
            if(runningTask!=null){
                runningTask=null;
            }
            remainingTasks.clear();
            server.close();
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

    SubscribeManager singleThreadExecutorTest;
    SubscribeServer server;
    String name;

    public SubscriptionCallable(SubscribeManager singleThreadExecutorTest, String name, SubscribeServer server) throws Exception {
        if(singleThreadExecutorTest==null|| StringUtils.isBlank(name)){
            throw new Exception("Invalid parameter.");
        }
        this.singleThreadExecutorTest = singleThreadExecutorTest;
        this.name = name;
        this.server = server;
    }


    @Override
    public Reply call() throws Exception {
        Thread thread = Thread.currentThread();
        try {
            thread.setName(name);
            singleThreadExecutorTest.notifyStart(thread);

            server.subscribe();

            return new Reply(Reply.Status.TERMINATED,"Thread " + name+  "Subscription terminated.") ;
        } catch (JedisConnectionException connEx) {

            String msg = "Task "+name+  ": Subscribe failed, Redis connection failed : "+ connEx.getMessage();
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,connEx,msg);
            return new Reply(Reply.Status.ERROR,msg) ;

        } catch (Exception ex) {

            String msg = "Task " +name+  ": Subscribe failed : "+ ex.getMessage();

            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,ex,msg);

            return new Reply(Reply.Status.ERROR,msg) ;

        }finally {
            singleThreadExecutorTest.notifyEnd(thread);
        }
    }

}

class SubscribeServer {

    private static final PhLogger logger = PhLogger.getLogger(SubscribeServer.class);

    // private static final String EXPORT_RESULT_CHANNEL = "jsreport_channel";

    private String channel;

    private Jedis redisConn;

    protected SubscribeServer(String channel){
        this.channel = channel;
    }

    private static final JedisPubSub jedisPubSub = new JedisPubSub() {
        @Override
        public void onUnsubscribe(String channel, int subscribedChannels) {
            logger.info("Channel unsubscribed for " + channel +", subscribed channels:"+subscribedChannels);
        }

        @Override
        public void onSubscribe(String channel, int subscribedChannels) {
            logger.info("Channel subscribed for " + channel +", subscribed channels:"+subscribedChannels);
        }

        @Override
        public void onPUnsubscribe(String pattern, int subscribedChannels) {

            logger.info("Channel pUnsubscribed " +", subscribed channels:"+subscribedChannels);

        }

        @Override
        public void onPSubscribe(String pattern, int subscribedChannels) {

            logger.info("Channel onPSubscribed " +", subscribed channels:"+subscribedChannels);


        }

        @Override
        public void onPMessage(String pattern, String channel, String message) {
            logger.info("message received from " + channel +", message :"+message);
        }

        @Override
        public void onMessage(String channel, String message) {

            logger.debug("Message received in channel " + channel + ": " + message);

            if ((channel+"_"+ HeartBeatClientBean.HEARTBEAT).equals(message)){
                JedisConnectionFactory.getInstance().jedis().set(channel+"_"+ HeartBeatClientBean.HEARTBEAT,"true");
            }

        }
    };

    protected synchronized void subscribe() {

        if(redisConn==null){

            redisConn = JedisConnectionFactory.getInstance().jedis();

        }

        redisConn.subscribe(jedisPubSub, channel);

    }

    protected void close(){

        if (jedisPubSub.isSubscribed()) {
            jedisPubSub.unsubscribe();
        }

        if(redisConn!=null) {
            redisConn.close();
            redisConn = null;
        }

    }

    protected boolean isSubscribed(){

        return jedisPubSub.isSubscribed();

    }

}
