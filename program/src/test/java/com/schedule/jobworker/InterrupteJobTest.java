package com.schedule.jobworker;

import com.SuperTest;
import junit.framework.TestCase;
import com.framework.logging.PhLogger;
import com.framework.logging.bean.LogMessage;
import org.apache.commons.collections.CollectionUtils;
import org.junit.Test;
import org.quartz.*;
import org.quartz.impl.StdSchedulerFactory;
import org.quartz.plugins.interrupt.JobInterruptMonitorPlugin;

import java.util.List;
import java.util.Properties;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import static org.quartz.JobBuilder.newJob;
import static org.quartz.SimpleScheduleBuilder.simpleSchedule;
import static org.quartz.TriggerBuilder.newTrigger;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/27
 */
public class InterrupteJobTest extends SuperTest {

    private final static PhLogger logger = getLogger(InterrupteJobTest.class);

    private int jobCount = 6;
    private CountDownLatch countDownLatch = new CountDownLatch(jobCount);

    @Test
    public void testInterruptableJoeJobTest() {
        try {
            doTest();
        } catch (Exception e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR, e);
        }
    }

    private void doTest() throws Exception {
        doAutoInterruption();
    }

    public void doAutoInterruption() throws Exception {

        Properties config = new Properties();
        config.setProperty("org.quartz.scheduler.instanceName", "InterruptableJobTest_Scheduler");
        config.setProperty("org.quartz.scheduler.instanceId", "AUTO");
        config.setProperty("org.quartz.threadPool.threadCount", "2");
        config.setProperty("org.quartz.threadPool.class", "org.quartz.simpl.SimpleThreadPool");
        config.setProperty("org.quartz.plugin.jobInterruptor.class", "org.quartz.plugins.interrupt.JobInterruptMonitorPlugin");
        config.setProperty("org.quartz.plugin.jobInterruptor.defaultMaxRunTime", "3000");

        // add a job with a trigger that will fire immediatelyJobInterruptMonitorPlugin

        JobDataMap jobDataMap = new JobDataMap();
        jobDataMap.put(JobInterruptMonitorPlugin.AUTO_INTERRUPTIBLE, "true");
        jobDataMap.put(InterrupteJob.COUNTDOWNLATCH,countDownLatch);

        Scheduler sched = new StdSchedulerFactory(config).getScheduler();
        sched.start();

        JobDetail job = newJob()
                .ofType(InterrupteJob.class)
                .withIdentity("interrupt_job","interrupt_group")
                .setJobData(jobDataMap)
                .build();

        Trigger trigger = newTrigger()
                .withIdentity("interruptableJob_trigger1")
                .withSchedule(simpleSchedule()
                        .withRepeatCount(jobCount-1)
                        .withIntervalInSeconds(6)
                )
                .forJob(job)
                .startNow()
                .build();

        sched.scheduleJob(job, trigger);

        Executor executor = Executors.newWorkStealingPool();
        executor.execute(()->{

            try {
                List<JobExecutionContext> executingJobs = sched.getCurrentlyExecutingJobs();

                while (executingJobs != null && executingJobs.size() <= jobCount) {

                    try {
                        logger.debug(((CollectionUtils.isEmpty(executingJobs) ? "0" : executingJobs.size()) + " jobs" +
                                " currently running.") + countDownLatch.getCount() + " jobs left.");
                        Thread.sleep(2000);
                    } catch (Exception e) {
                        logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR, e);
                    }

                }
            }catch (Exception e){
                logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
            }

        });


        countDownLatch.await();

        sched.clear();

        sched.shutdown();
    }



}