/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.schedule;

import java.io.IOException;
import java.net.InetAddress;

import com.framework.logging.PhLogger;
import com.framework.logging.bean.LogMessage;
import com.framework.logging.bean.Pair;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

/**
 *
 * @author mli
 */
public abstract class AbstractJob implements Job {

    private static final PhLogger logger = PhLogger.getLogger(AbstractJob.class);
    
    public final void execute(JobExecutionContext arg0) throws JobExecutionException {
      //  if (!SecureContexts.isInitialized()) return;
        try {
            String hostname = InetAddress.getLocalHost().getHostName();
            Pair<String, Long> schConf = null;
                    //PhoenixFileConfigHelper.getPrimaryScheduler();
           // if (schConf != null && hostname.equalsIgnoreCase(schConf.getLeft())) {
                processJob(arg0);
           // }
        } catch (Exception ex) {
            logger.error(LogMessage.PH_APPSERVER_SCHEDULE_ERROR, ex);
        }
    }

    /**
     * Processing job
     * 
     * @param ctx Job's context
     * @throws JobExecutionException
     */
    protected abstract void processJob(JobExecutionContext ctx) throws JobExecutionException, IOException;

}
