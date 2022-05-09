package com.schedule.jobworker;

import com.framework.logging.PhLogger;
import com.schedule.AbstractJob;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

import java.io.IOException;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/6
 */
public class HeartBeatJob extends AbstractJob {
    PhLogger logger = PhLogger.getLogger(HeartBeatJob.class);
    @Override
    protected void processJob(JobExecutionContext ctx) throws JobExecutionException, IOException {

        logger.info("heart beat here!");

    }
}
