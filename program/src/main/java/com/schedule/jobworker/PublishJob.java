package com.schedule.jobworker;

import com.framework.logging.PhLogger;
import com.redis.RedisHelper;
import com.redis.RedisHelper.Channel;
import com.redis.publish.Publishers;
import com.schedule.AbstractJob;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

import java.io.IOException;
import java.util.concurrent.CountDownLatch;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/25
 */
public class PublishJob extends AbstractJob {
    private final static PhLogger logger = PhLogger.getLogger(PublishJob.class);

    @Override
    protected void processJob(JobExecutionContext ctx) throws JobExecutionException, IOException {

        logger.debug("Publish to channel " + Channel.JSREPORT_CHANNEL.getChannel());
        Publishers.newDefaultPublisher(Channel.JSREPORT_CHANNEL,"publish job.").publish();

    }
}
