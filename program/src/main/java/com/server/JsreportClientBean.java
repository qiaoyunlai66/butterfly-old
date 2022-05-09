package com.server;

import com.domain.fileparser.FileWriterHelper;
import com.framework.logging.PhLogger;
import commons.LogMessage;
import commons.redis.JedisConnectionFactory;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPubSub;
import redis.clients.jedis.exceptions.JedisConnectionException;


public class JsreportClientBean implements JsreportClient{

    private static final JsreportClient JS_CLIENT_BEAN = new JsreportClientBean();

    private static final PhLogger logger = PhLogger.getLogger(JsreportClientBean.class);

    private static final String EXPORT_RESULT_CHANNEL = "jsreport_channel";

    Jedis redisConn = null;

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

           logger.info("Message received : " + message);

        }
    };



    @Override
    public void subscribe() {

        try {

            if(redisConn!=null&&redisConn.isConnected()){

                logger.info("redis connection alive.");

                return;

            }

            redisConn = JedisConnectionFactory.getInstance().jedis();

            redisConn.subscribe(jedisPubSub,EXPORT_RESULT_CHANNEL);

        } catch (JedisConnectionException connEx) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,connEx,"Redis connection failed : "+ connEx.getMessage());
        } catch (Exception ex) {

            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,ex);

        } finally {

            if (redisConn != null) {
                redisConn.close();
            }

        }

    }

    @Override
    public boolean alive(){
        return redisConn!=null&&redisConn.isConnected();
    }

    @Override
    public void disconnect() {
        if(redisConn!=null){
            redisConn.disconnect();
        }
    }

    public static JsreportClient getJsCommunicate() {
        return JS_CLIENT_BEAN;
    }


}
