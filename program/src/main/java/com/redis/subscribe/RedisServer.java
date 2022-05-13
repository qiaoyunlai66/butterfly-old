package com.redis.subscribe;

public interface RedisServer {

    void subscribe();

    boolean isSubscribed();

    void flush();
}
