package com.schedule.jobworker;

import com.framework.logging.PhLogger;
import commons.LogMessage;
import junit.framework.TestCase;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.Trigger;
import org.quartz.impl.StdSchedulerFactory;
import static org.quartz.JobBuilder.*;
import static org.quartz.TriggerBuilder.*;
import static org.quartz.SimpleScheduleBuilder.*;

import java.util.Properties;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;


public class AbstractJobTest extends TestCase {

    private final static PhLogger logger = PhLogger.getLogger(AbstractJobTest.class);
    private Executor executer = Executors.newWorkStealingPool();

    public void testScheduleJob() {

        try {
            // Grab the Scheduler instance from the Factory
            Scheduler scheduler = StdSchedulerFactory.getDefaultScheduler();

            logger.info("Stating!");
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
                                .withIntervalInSeconds(5)
                                .repeatForever())
                        .build();

                // Tell quartz to schedule the job using our trigger
                try {

                    scheduler.scheduleJob(job, trigger);

                } catch (SchedulerException e) {
                    logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
                }

            });

            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
            }

            logger.info("shutting down schedule "+scheduler.getSchedulerName());
            scheduler.shutdown();

        } catch (SchedulerException se) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,se);
        }

    }

    public void testTriggerXML(){

        Properties prop = new Properties();
      //  prop.load(this.getClass().getClassLoader());

    }

}