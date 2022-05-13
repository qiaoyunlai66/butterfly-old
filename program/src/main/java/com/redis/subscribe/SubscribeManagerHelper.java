package com.redis.subscribe;

public class SubscribeManagerHelper {

    public enum Channel{
        JSREPORT("jsreport_channel");

        private String channel;

        Channel(String channel) {
            this.channel = channel;
        }

        public String getChannel() {
            return channel;
        }
    }
    private final static SubscribeManager jsreportSubscribeManager = new SubscribeManager(Channel.JSREPORT.channel);

    public static SubscribeManager getSubscribeManager(Channel channel){

        switch (channel){
            case JSREPORT:return jsreportSubscribeManager;
            default:return jsreportSubscribeManager;
        }

    }

}

