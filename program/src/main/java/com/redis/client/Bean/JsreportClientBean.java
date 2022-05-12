package com.redis.client.Bean;

import com.framework.logging.PhLogger;
import com.redis.RedisHelper;
import com.redis.client.RedisClient;
import commons.LogMessage;
import commons.json.JSONHelper;
import commons.redis.JedisConnectionFactory;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.exceptions.JedisConnectionException;


public class JsreportClientBean implements RedisClient {

    private static final String JSREPORT_STATUS = "status";
    private static final String JSREPORT_REQUEST = "request";
    private static final RedisClient JS_SERVER_BEAN = new JsreportClientBean();
    public static final String JSREPORT_CHANNEL = "jsreport_channel";

    //private static final String COMPLETE = "complete";

    private static final PhLogger logger = PhLogger.getLogger(JsreportClientBean.class);

    public JsreportClientBean() {
    }

    public enum Status{
        Start,
        InProgress,
        Completed,
        Failed
    }

    public enum NodejsStatus{
        Preparing,
        Waiting,
        finished
    }

    private  String errmsg;

    private int progress ;
    private int status;

    /**
     *
     * @param request
     * @return key
     */
    @Override
    public String publish(String request){

        Jedis redisConn  = JedisConnectionFactory.getInstance().jedis();

        try {

            String hash = RedisHelper.getHash(JSONHelper.toJackjson(request));

            redisConn.hset(hash, JSREPORT_REQUEST, request);
            redisConn.hset(hash, JSREPORT_STATUS, Status.Start.toString());

            redisConn.publish(JSREPORT_CHANNEL, hash);

            return hash;
        } catch (JedisConnectionException connEx) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,connEx,"Redis connection failed : "+ connEx.getMessage());
        } catch (Exception ex) {

            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,ex);

        } finally {
            if (redisConn != null) {
                redisConn.close();
                redisConn = null;
            }
        }

        return null;

    }

/**

    public String getStatus(String key) {
        Jedis redisConn = null;
        try {
            redisConn = JedisConnectionFactory.getInstance().getJedisPool().getResource();

            int timeout = 300; //sec.

            try {
                timeout = PhoenixConfiguration.getDefaultPhoenixConfiguration().getIntValue(PhoenixConfiguration.PHOENIX_CONF_GLOBAL_SEC, PhoenixConfiguration.PHOENIX_NODEJS_GRAPHING_TIMEOUT, 300);
            } catch (IOException exp) {
                timeout = 300;
            }

            StringBuilder sb = new StringBuilder().append(key).append("_").append(JSREPORT_STATUS);
            String tmpkey = sb.toString();
            List<String> keys = redisConn.blpop(timeout, tmpkey);
            if (CollectionUtils.isNotEmpty(keys) && keys.size() == 2) {
                StringBuilder sb1 = new StringBuilder();
                sb1.append("got redis message ").append(keys.get(0)).append(":").append(keys.get(1));
                logger.info(CUSTOMIZE_PDF+" -  "+JS_REPORT+" - "+sb1);
                if (tmpkey.equals(keys.get(0)) && COMPLETE.equals(keys.get(1))) {
                   return keys.get(1);
                }
            } else {
                StringBuilder sb1 = new StringBuilder();
                logger.info(CUSTOMIZE_PDF + " - "+JS_REPORT+" - Nothing returned from Node JS after "+ timeout + " sec for "+key);
            }
            redisConn.del(key);
            return null;
        } catch (JedisConnectionException jcExp) {
            Logger.getLogger(SVGChartGenerator.class.getName()).log(Level.SEVERE, null, jcExp);
            JedisConnectionFactory.getInstance().getJedisPool().returnBrokenResource(redisConn);
            redisConn = null;
        } catch (Exception ex) {
            Logger.getLogger(SVGChartGenerator.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (redisConn != null) {
                JedisConnectionFactory.getInstance().getJedisPool().returnResource(redisConn); //Redis.releaseRedisConnection(redisConn);
            }
        }
        return null;
    }

    @Override
    public boolean isComplete(String key) {
        String status = getStatus(key);
        if (StringUtils.isNotBlank(status) && COMPLETE.equals(status)) {
            delete(key);
            return true;
        }
        return false;
    }

    private String getValue(String key, String field) {
        if (StringUtils.isEmpty(key) || StringUtils.isBlank(key)) {
            return null;
        }

        Jedis redisConn = null;
        try {
            redisConn = JedisConnectionFactory.getInstance().getJedisPool().getResource(); //Redis.getRedisConnection();
            return redisConn.hget(key, field);
        } catch (JedisConnectionException jcExp) {
            Logger.getLogger(SVGChartGenerator.class.getName()).log(Level.SEVERE, null, jcExp);
            JedisConnectionFactory.getInstance().getJedisPool().returnBrokenResource(redisConn);
            redisConn = null;
        } catch (Exception ex) {
            Logger.getLogger(SVGChartGenerator.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (redisConn != null) {
                JedisConnectionFactory.getInstance().getJedisPool().returnResource(redisConn); //Redis.releaseRedisConnection(redisConn);
            }
        }
        return null;
    }

    public void delete(String key) {
        Jedis redisConn = null;
        try {
            redisConn = JedisConnectionFactory.getInstance().getJedisPool().getResource();
            redisConn.del(key);
        } catch (JedisConnectionException jcExp) {
            Logger.getLogger(SVGChartGenerator.class.getName()).log(Level.SEVERE, null, jcExp);
            JedisConnectionFactory.getInstance().getJedisPool().returnBrokenResource(redisConn);
            redisConn = null;
        } catch (Exception ex) {
            Logger.getLogger(SVGChartGenerator.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (redisConn != null) {
                JedisConnectionFactory.getInstance().getJedisPool().returnResource(redisConn);
            }
        }
    }

 */
    public static RedisClient getJsCommunicate() {
        return JS_SERVER_BEAN;
    }

}
