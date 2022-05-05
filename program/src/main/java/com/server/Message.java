package com.server;

public class Message {

    private Status status;


    public enum Status{
        Start,
        InProgress,
        Completed,
        Failed
    }

    public enum NodejsStatus{
        Preparing,
        Waiting,
        finished
    }
}
