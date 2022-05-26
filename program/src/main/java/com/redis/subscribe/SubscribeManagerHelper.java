package com.redis.subscribe;

import com.redis.RedisHelper;

public class SubscribeManagerHelper {

    private final static SubscribeManager jsreportSubscribeManager = new SubscribeManager(RedisHelper.Channel.JSREPORT_RESULT_CHANNEL);

    public static SubscribeManager getSubscribeManager(RedisHelper.Channel channel){

        switch (channel){
            case JSREPORT_RESULT_CHANNEL:return jsreportSubscribeManager;
            default:return jsreportSubscribeManager;
        }

    }

}

