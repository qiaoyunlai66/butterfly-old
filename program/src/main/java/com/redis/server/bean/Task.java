package com.redis.server.bean;

import com.framework.logging.PhLogger;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/11
 */
public class Task implements Future{
    private final static PhLogger logger = PhLogger.getLogger(Task.class);
    private Future<Reply> task;
    private String name;

    public Task(Future<Reply> task,String name) throws Exception {
        if(task==null){
            throw new Exception("Invalid parameter.");
        }
        this.task = task;
        this.name = name;
    }

    @Override
    public boolean cancel(boolean mayInterruptIfRunning) {
        return task.cancel(mayInterruptIfRunning);
    }

    @Override
    public boolean isCancelled() {
        return task.isCancelled();
    }

    @Override
    public boolean isDone() {
        return task.isDone();
    }

    @Override
    public Reply get() throws InterruptedException, ExecutionException {
        return task.get();
    }

    @Override
    public Reply get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        return task.get(timeout,unit);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
