package com.schedule;

import com.framework.logging.PhLogger;
import com.schedule.jobworker.HeartBeatJob;
import commons.LogMessage;
import junit.framework.TestCase;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.Trigger;
import org.quartz.impl.StdSchedulerFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import static org.quartz.JobBuilder.newJob;
import static org.quartz.SimpleScheduleBuilder.simpleSchedule;
import static org.quartz.TriggerBuilder.newTrigger;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/8
 */
public class AbstractJobTest extends TestCase {

    private final static PhLogger logger = PhLogger.getLogger(AbstractJobTest.class);

    public void testAbstractJob(){
       dotest();
    }

    private void dotest() {
        Executor executer = Executors.newWorkStealingPool();
        try {
            // Grab the Scheduler instance from the Factory
            Scheduler scheduler = StdSchedulerFactory.getDefaultScheduler();

            scheduler.start();

            executer.execute(()->{
                // define the job and tie it to our HelloJob class
                JobDetail job = newJob(HeartBeatJob.class)
                        .withIdentity("job1", "group1")
                        .build();

                // Trigger the job to run now, and then repeat every 40 seconds
                Trigger trigger = newTrigger()
                        .withIdentity("trigger1", "group1")
                        .startNow()
                        .withSchedule(simpleSchedule()
                                .withIntervalInSeconds(30)
                               // .repeatForever()
                                .withRepeatCount(10))
                        .build();

                // Tell quartz to schedule the job using our trigger
                try {

                    scheduler.scheduleJob(job, trigger);

                } catch (SchedulerException e) {
                    logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
                }

            });

            try {
                Thread.sleep(600000);
            } catch (InterruptedException e) {
                logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
            }

            logger.info("shutting down schedule "+scheduler.getSchedulerName());
            scheduler.shutdown();

        } catch (SchedulerException se) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,se);
        }
    }


}