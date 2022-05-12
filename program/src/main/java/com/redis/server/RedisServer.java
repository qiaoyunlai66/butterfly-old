package com.redis.server;

public interface RedisServer {

    void subscribe();

    boolean isSubscribed();

    void flush();
}
