package com.schedule.jobworker;

import com.framework.logging.PhLogger;
import com.framework.logging.bean.LogMessage;
import org.quartz.*;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/27
 */
public class InterrupteJob implements InterruptableJob {
    private final static PhLogger logger = PhLogger.getLogger(InterrupteJob.class);
    public static final AtomicBoolean interrupted = new AtomicBoolean(false);
    public static final String COUNTDOWNLATCH = "countDownLaunch";
    private CountDownLatch countDownLatch;

    private Thread currentThread;
    private JobKey jobKey;

    @Override
    public void interrupt() throws UnableToInterruptJobException {
        try {
            if (currentThread!=null) {

                currentThread.interrupt();

            } else {
                logger.error("Job[" + (jobKey!=null?jobKey.getName():"Unknown job") + "] interrupted failed.");
            }
        }catch (Exception e){
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e,"Job[" + jobKey.getName() + "] interrupted failed.");
        }

    }

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {

        jobKey = context.getJobDetail().getKey();

        this.currentThread = Thread.currentThread();

        countDownLatch = (CountDownLatch) context.getMergedJobDataMap().get(COUNTDOWNLATCH);

        try {

            Thread.sleep(100000);

            logger.debug("Job[" + jobKey.getName() + "] done.");

        } catch (InterruptedException e){

            logger.info("Job[" + jobKey.getName() +"_"+currentThread.getId()+ "] interrupted.");

        } catch (Exception exception){

            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,exception);

        }finally {

            countDownLatch.countDown();

        }

    }
}
