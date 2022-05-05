package com.server;

import com.framework.logging.PhLogger;
import commons.LogMessage;
import commons.json.JSONHelper;
import commons.redis.JedisConnectionFactory;
import org.apache.commons.lang.StringUtils;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.exceptions.JedisConnectionException;


import java.security.MessageDigest;


public class JsreportServerBean implements JsreportServer {

    private static final String JSREPORT_STATUS = "status";
    private static final String JSREPORT_REQUEST = "request";
    private static final String JSREPORT_CHANNEL = "jsreport_channel";
    private static final JsreportServer JS_SERVER_BEAN = new JsreportServerBean();
    //private static final String COMPLETE = "complete";

    private static final PhLogger logger = PhLogger.getLogger(JsreportServerBean.class);

    public JsreportServerBean() {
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

        Jedis redisConn = null;

        try {

            String hash = getHash(JSONHelper.toJackjson(request));

            redisConn = JedisConnectionFactory.getInstance().jedis();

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

    private String getHash(String str) throws Exception {

        if (StringUtils.isBlank(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder().append(str).append(new Double(Math.random()).longValue()).append(System.currentTimeMillis());
        MessageDigest md = MessageDigest.getInstance("MD5");
        md.update(sb.toString().getBytes());
        byte byteData[] = md.digest();
        StringBuilder sb1 = new StringBuilder();

        for (int i = 0; i < byteData.length; i++) {
            sb1.append(Integer.toString((byteData[i] & 0xff) + 0x100, 16).substring(1));
        }

        return sb1.toString();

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
    public static JsreportServer getJsCommunicate() {
        return JS_SERVER_BEAN;
    }

}
