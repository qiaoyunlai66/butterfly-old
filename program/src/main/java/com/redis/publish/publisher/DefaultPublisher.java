package com.redis.publish.publisher;

import com.framework.logging.PhLogger;
import com.redis.RedisHelper.*;
import com.redis.RedisHelper;
import com.redis.publish.Publisher;
import commons.LogMessage;
import commons.redis.JedisConnectionFactory;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.exceptions.JedisConnectionException;


public class DefaultPublisher<V> implements Publisher<V> {

    Channel channel;
    String msg;

    private static final PhLogger logger = PhLogger.getLogger(DefaultPublisher.class);

    public DefaultPublisher(Channel channel, String msg) {
        this.channel = channel;
        this.msg = msg;
    }

    /**
     * @return String of msg
     */
    @Override
    public V publish(){

        Jedis redisConn  = JedisConnectionFactory.getInstance().jedis();

        return publish(redisConn);

    }

    V publish(Jedis redisConn){

        try {

            redisConn.publish(channel.getChannel(), msg);

            return (V) msg;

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

}
