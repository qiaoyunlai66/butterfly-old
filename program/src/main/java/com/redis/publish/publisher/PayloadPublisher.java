package com.redis.publish.publisher;

import com.framework.logging.PhLogger;
import com.redis.RedisHelper;
import com.framework.logging.bean.LogMessage;
import commons.json.JSONHelper;
import commons.redis.JedisConnectionFactory;
import redis.clients.jedis.Jedis;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/25
 */
public class PayloadPublisher<V> extends DefaultPublisher<V>{
    private final static PhLogger logger = PhLogger.getLogger(PayloadPublisher.class);

    private static final String PAYLOAD = "payload";
    private Object payload;

    public PayloadPublisher(RedisHelper.Channel channel, Object payload) throws Exception {

        super(channel, RedisHelper.getHash(JSONHelper.toJackjson(payload)));

        this.payload = payload;

    }


    /**
     * @return hash key of payload.
     */
    @Override
    public V publish() {

        Jedis redisConn = JedisConnectionFactory.getInstance().jedis();

        try {
            String hash = msg;

            redisConn.hset(hash, PAYLOAD, JSONHelper.toJackjson(payload));

            return super.publish(redisConn);

        } catch (Exception e) {

            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e,"Redis connection failed : "+ e.getMessage());

        } finally {

            if (redisConn != null) {
                redisConn.close();
                redisConn = null;
            }
        }

        return null;

    }
}
