package com.redis.server.bean;

import com.framework.logging.PhLogger;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/11
 */
public class Reply {
    private final static PhLogger logger = PhLogger.getLogger(Reply.class);


    public Reply(Status status,String msg) {
        this.msg = msg;
        this.status = status;
    }

    private String msg;
    private Status status;

    public enum Status{
        TERMINATED,
        ERROR
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
