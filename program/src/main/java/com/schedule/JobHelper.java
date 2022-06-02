package com.schedule;

import com.framework.logging.PhLogger;
import com.schedule.jobworker.HeartBeatJob;
import commons.LogMessage;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.Trigger;
import org.quartz.impl.StdSchedulerFactory;

import java.util.concurrent.CyclicBarrier;

import static org.quartz.JobBuilder.newJob;
import static org.quartz.SimpleScheduleBuilder.simpleSchedule;
import static org.quartz.TriggerBuilder.newTrigger;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/10
 */
public class JobHelper {
    private final static PhLogger logger = PhLogger.getLogger(JobHelper.class);

    public static int jobCount = 2;
    public static final CyclicBarrier sync = new CyclicBarrier(jobCount+1);


    public static Scheduler getJobSchedule(Class jobClazz,int interval){

            JobDetail job = newJob(jobClazz)
                    .withIdentity("job1", "group1")
                    .build();

            Trigger trigger = newTrigger()
                    .withIdentity("trigger1", "group1")
                    .startNow()
                    .withSchedule(simpleSchedule()
                            .withIntervalInSeconds(interval)
                            .repeatForever())
                    .build();

            try {
                Scheduler scheduler = StdSchedulerFactory.getDefaultScheduler();

                scheduler.scheduleJob(job, trigger);

                return scheduler;

            } catch (SchedulerException e) {

                logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
                return null;

            }
    }

}
