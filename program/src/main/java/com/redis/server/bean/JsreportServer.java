package com.redis.server.bean;

import com.framework.logging.PhLogger;
import com.redis.client.Bean.HeartBeatClientBean;
import commons.redis.JedisConnectionFactory;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPubSub;


public class JsreportServer {

    private static final JsreportServer JSREPORT_SUBSCRIPTION_SERVER = new JsreportServer();

    private static final PhLogger logger = PhLogger.getLogger(JsreportServer.class);

    private static final String EXPORT_RESULT_CHANNEL = "jsreport_channel";

    private Jedis redisConn;

    private JsreportServer(){}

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
               JedisConnectionFactory.getInstance().set(channel+"_"+ HeartBeatClientBean.HEARTBEAT,"true");
           }

        }
    };

    protected synchronized void subscribe() {

        if(redisConn==null){

            redisConn = JedisConnectionFactory.getInstance().jedis();

        }

        redisConn.subscribe(jedisPubSub, EXPORT_RESULT_CHANNEL);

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

    protected static JsreportServer getJsCommunicate() {
        return JSREPORT_SUBSCRIPTION_SERVER;
    }

}
