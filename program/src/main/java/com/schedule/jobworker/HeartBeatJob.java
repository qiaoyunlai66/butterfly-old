package com.schedule.jobworker;

import com.framework.logging.PhLogger;
import com.redis.RedisHelper;
import com.redis.subscribe.SubscribeManagerHelper;
import com.schedule.AbstractJob;
import com.redis.client.Bean.JsreportClientBean;
import commons.LogMessage;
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

            if(Boolean.TRUE.equals(RedisHelper.channelHeartbeat(JsreportClientBean.JSREPORT_CHANNEL))){
               logger.debug("channel["+ JsreportClientBean.JSREPORT_CHANNEL+"] health : OK");
               return;
            }

            logger.info("restarting unhealthy channel ["+JsreportClientBean.JSREPORT_CHANNEL+"]");
            SubscribeManagerHelper.getSubscribeManager(SubscribeManagerHelper.Channel.JSREPORT).subscribe();
            logger.info("channel ["+ JsreportClientBean.JSREPORT_CHANNEL+"] started.");

        } catch (Exception e) {
           logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }

    }
}
