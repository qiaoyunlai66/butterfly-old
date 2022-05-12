package com.redis.client;

public interface RedisClient<R> {

    R publish(String request);

//    String getStatus(String key);
//
//    boolean isComplete(String key);

}
