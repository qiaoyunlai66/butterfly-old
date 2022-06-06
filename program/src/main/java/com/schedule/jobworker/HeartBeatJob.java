package com.schedule.jobworker;

import com.framework.logging.PhLogger;
import com.redis.RedisHelper;
import com.redis.RedisHelper.*;
import com.redis.publish.Publishers;
import com.redis.subscribe.SubscribeManagerHelper;
import com.schedule.AbstractJob;
import com.framework.logging.bean.LogMessage;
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

        try {

            logger.debug("Starting heartbeat job ...");

            if(Boolean.TRUE.equals(Publishers.newHeartBeatPublisher(Channel.JSREPORT_RESULT_CHANNEL).publish())){
               logger.debug("channel["+ Channel.JSREPORT_RESULT_CHANNEL+"] health : OK");
               return;
            }

            logger.info("resubscribing unhealthy channel ["+ Channel.JSREPORT_RESULT_CHANNEL.getChannel()+"]");

            SubscribeManagerHelper.getSubscribeManager(RedisHelper.Channel.JSREPORT_RESULT_CHANNEL).subscribe();

        } catch (Exception e) {
           logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }

    }
}
