package com.schedule.jobworker;

import com.framework.logging.PhLogger;
import com.schedule.AbstractJob;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

import java.io.IOException;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/30
 */
public class XMLScheduleJob extends AbstractJob {
    private final static PhLogger logger = PhLogger.getLogger(XMLScheduleJob.class);

    @Override
    protected void processJob(JobExecutionContext ctx) throws JobExecutionException, IOException {

        logger.debug("Job["+ ctx.getJobDetail().getKey().getName()+"] done.");

    }
}
