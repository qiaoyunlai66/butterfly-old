package com.redis.client.Bean;

import com.framework.logging.PhLogger;
import com.redis.client.RedisClient;
import commons.LogMessage;
import commons.redis.JedisConnectionFactory;
import org.apache.commons.lang.StringUtils;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.exceptions.JedisConnectionException;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/10
 */
public class HeartBeatClientBean<R extends Boolean> implements RedisClient<R> {
    private final static PhLogger logger = PhLogger.getLogger(HeartBeatClientBean.class);

    private static final HeartBeatClientBean<Boolean> HEART_BEAT_SERVER_BEAN = new HeartBeatClientBean();

    public static String HEARTBEAT = "heartbeat";
    private static String ALIVE = "alive";

    private HeartBeatClientBean(){}

    @Override
    public synchronized R publish(String channel) {

        if(StringUtils.isBlank(channel)){
            return (R) Boolean.FALSE;
        }

        Jedis redisConn = JedisConnectionFactory.getInstance().jedis();

        try {

            String key = channel+"_"+HEARTBEAT;

            redisConn.del(key);

            redisConn.publish(channel, key);

            Thread.sleep(3000);

            return (R) Boolean.valueOf(redisConn.get(channel+"_"+HEARTBEAT));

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

        return (R) Boolean.FALSE;

    }

    public static RedisClient<Boolean> getJsCommunicate() throws Exception {

        return HEART_BEAT_SERVER_BEAN;

    }


}
