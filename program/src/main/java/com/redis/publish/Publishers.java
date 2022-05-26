package com.redis.publish;

import com.framework.logging.PhLogger;
import com.redis.RedisHelper;
import com.redis.publish.publisher.DefaultPublisher;
import com.redis.publish.publisher.HeartBeatPublisher;
import com.redis.publish.publisher.PayloadPublisher;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/25
 */
public class Publishers {

    private final static PhLogger logger = PhLogger.getLogger(Publishers.class);

    public static Publisher<Boolean> newHeartBeatPublisher(RedisHelper.Channel channel){

        return new HeartBeatPublisher<Boolean>(channel);

    }

    public static Publisher<String> newDefaultPublisher(RedisHelper.Channel channel,String msg){

        return new DefaultPublisher<String>(channel,msg);

    }

    public static Publisher<String> newPayloadPublisher(RedisHelper.Channel channel,Object payload) throws Exception {

        return new PayloadPublisher<String>(channel,payload);

    }

}
