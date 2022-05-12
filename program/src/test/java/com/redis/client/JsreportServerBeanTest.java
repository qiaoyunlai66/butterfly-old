package com.redis.client;

import com.framework.logging.PhLogger;
import com.redis.server.bean.JsreportServerBean;
import com.schedule.JobHelper;
import com.schedule.jobworker.HeartBeatJob;
import commons.LogMessage;
import junit.framework.TestCase;
import org.quartz.Scheduler;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;


public class JsreportServerBeanTest extends TestCase {

    private static final PhLogger logger = PhLogger.getLogger(JsreportServerBeanTest.class);

    public void testSubscribe() {

        subscribe();

    }

    private void subscribe() {

        Executor executor = Executors.newWorkStealingPool();

      //  CountDownLatch countDownLatch = new CountDownLatch(10);

        executor.execute(()-> {

                    try {

                        Scheduler scheduler = JobHelper.getJobSchedule(HeartBeatJob.class,5);
                        scheduler.start();

                    } catch (Exception e) {
                        logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
                    }

                }

        );
        try {

            while (true){
                Thread.sleep(20000);
                JsreportServerBean.getSubscriptionService().flush();
            }

          // countDownLatch.await();
//                logger.info(" channel["+JsreportServerBean.JSREPORT_CHANNEL+"] subscription:" + JsreportSubscriptionClient.getJsCommunicate().isSubscribed());
//                JsreportSubscriptionClient.getJsCommunicate().close();
//                Thread.sleep(2000);
//                logger.info(" channel["+JsreportServerBean.JSREPORT_CHANNEL+"] subscription:" + JsreportSubscriptionClient.getJsCommunicate().isSubscribed());


            // pthread_exit
            //  assertEquals(true,RedisHelper.channelHeartbeat(JsreportServerBean.JSREPORT_CHANNEL).booleanValue());//

//            JsreportClientBean.getJsCommunicate().unSubscribe();
//
//            assertEquals(false,RedisHelper.channelHeartbeat(JsreportServerBean.JSREPORT_CHANNEL).booleanValue());


        } catch (Exception e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }

    }

}