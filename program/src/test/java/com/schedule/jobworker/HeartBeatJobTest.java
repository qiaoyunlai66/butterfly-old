package com.schedule.jobworker;

import static org.quartz.JobBuilder.newJob;
import static org.quartz.SimpleScheduleBuilder.simpleSchedule;
import static org.quartz.TriggerBuilder.newTrigger;

import com.framework.logging.PhLogger;
import commons.LogMessage;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.Trigger;
import org.quartz.impl.StdSchedulerFactory;
import junit.framework.TestCase;


import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/8
 */
public class HeartBeatJobTest extends TestCase{

    private final static PhLogger logger = PhLogger.getLogger(HeartBeatJobTest.class);


    public void testScheduleJob() {



    }


}