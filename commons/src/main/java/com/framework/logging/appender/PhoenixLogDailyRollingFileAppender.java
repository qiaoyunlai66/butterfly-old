package com.framework.logging.appender;

import org.apache.log4j.DailyRollingFileAppender;
import org.apache.log4j.Priority;

import java.lang.reflect.Field;

/**
 * @author Joe Qiao
 * @Date 20/03/2018.
 */
public class PhoenixLogDailyRollingFileAppender extends DailyRollingFileAppender{

    @Override
    public boolean isAsSevereAsThreshold(Priority priority) {
        int level = -1;
        try {
            Field field  = Priority.class.getDeclaredField("level");
            field.setAccessible(true);
            level = field.getInt(priority);
        } catch (Exception e) {
            System.out.println("error");
        }

        return (
                    (threshold == null)
                            ||
                    (
                            priority.isGreaterOrEqual(threshold)
                                    &&
                            level<Priority.ERROR_INT
                    )
                );
    }
}
