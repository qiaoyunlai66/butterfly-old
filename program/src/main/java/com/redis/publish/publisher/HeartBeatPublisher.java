package com.redis.publish.publisher;

import com.framework.logging.PhLogger;
import com.redis.RedisHelper.*;
import com.redis.publish.Publisher;
import com.framework.logging.bean.LogMessage;
import commons.redis.JedisConnectionFactory;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.exceptions.JedisConnectionException;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/10
 */
public class HeartBeatPublisher<R extends Boolean> implements Publisher<R> {
    private final static PhLogger logger = PhLogger.getLogger(HeartBeatPublisher.class);

    public static String HEARTBEAT = "heartbeat";
    private Channel channel;

    public HeartBeatPublisher(Channel channel) {
        this.channel = channel;
    }

    @Override
    public synchronized R publish() {

        if(channel==null){
            return (R) Boolean.FALSE;
        }

        Jedis redisConn = JedisConnectionFactory.getInstance().jedis();

        String chann = channel.getChannel();

        try {

            String key = chann+"_"+HEARTBEAT;

            redisConn.del(key);

            redisConn.publish(chann, key);

            Thread.sleep(3000);

            return (R) Boolean.valueOf(redisConn.get(chann+"_"+HEARTBEAT));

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

}
