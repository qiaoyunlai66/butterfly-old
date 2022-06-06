package com.framework.logging.appender;

import org.apache.log4j.DailyRollingFileAppender;
import org.apache.log4j.Priority;
import org.apache.log4j.spi.LoggingEvent;

/**
 * @author Joe Qiao
 * @Date 20/03/2018.
 */
public class QuartzAppender extends DailyRollingFileAppender{
    @Override
    public boolean isAsSevereAsThreshold(Priority priority) {
        return ((threshold == null) || priority.isGreaterOrEqual(threshold));
    }

    @Override
    public synchronized void doAppend(LoggingEvent event) {
        super.doAppend(event);
    }

    @Override
    public void append(LoggingEvent event) {
        super.append(event);
    }
}
