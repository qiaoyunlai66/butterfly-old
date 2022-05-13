package com.redis.client;

import com.framework.logging.PhLogger;
import com.redis.RedisHelper;
import com.redis.subscribe.SubscribeManagerHelper;
import com.schedule.JobHelper;
import com.schedule.jobworker.HeartBeatJob;
import commons.LogMessage;
import junit.framework.TestCase;
import org.quartz.Scheduler;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;


public class SubscribeManagerTest extends TestCase {

    private static final PhLogger logger = PhLogger.getLogger(SubscribeManagerTest.class);

    public void testSubscribe() {

       // subscribe();

    }

    private void subscribe() {

        Executor executor = Executors.newWorkStealingPool();

        Scheduler scheduler = JobHelper.getJobSchedule(HeartBeatJob.class,5);

        executor.execute(()-> {

                    try {

                        scheduler.start();

                    } catch (Exception e) {
                        logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
                    }

                }

        );

        try {

             Thread.sleep(100000);
             scheduler.shutdown(true);

        } catch (Exception e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }

        assertEquals(true, RedisHelper.channelHeartbeat(SubscribeManagerHelper.Channel.JSREPORT.getChannel()).booleanValue());


    }

}