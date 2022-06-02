package com.schedule.jobworker;

import junit.framework.TestCase;
import com.framework.logging.PhLogger;
import commons.LogMessage;
import org.junit.After;
import org.junit.Before;
import org.quartz.JobKey;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SchedulerFactory;
import org.quartz.impl.StdSchedulerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.Assert.fail;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/30
 */
public class XMLScheduleJobTest extends TestCase {

    private final static PhLogger log = PhLogger.getLogger(HeartBeatJobTest.class);

    private Scheduler sched;

    @Before
    public void setUp() throws SchedulerException {

        // First we must get a reference to a scheduler
        SchedulerFactory sf = new StdSchedulerFactory("quartz.properties");
        sched = sf.getScheduler();

        log.info("------- Initialization Complete -----------");

        log.info("------- (Not Scheduling any Jobs - relying on XML definitions --");

        log.info("------- Starting Scheduler ----------------");

        // start the schedule
        sched.start();
    }

    public void testXMLScheduleJobTest() {
        try {
           // doTest();
        } catch (Exception e) {
            log.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }
    }

    private void doTest() throws Exception {

        if (!sched.checkExists(new JobKey("XmlSchedule_Job"))) {
            fail("The dummy job was not added to the scheduler, certainly because the dummy classloadhelper was not used by the plugin");
        }

        Thread.sleep(5000);

    }

    @After
    public void tearDown() throws SchedulerException {
        log.info("------- Shutting down Scheduler ----------------");
        sched.shutdown();

    }


}