package com.framework.logging.repository;


import com.framework.logging.Log4jContext;
import com.framework.logging.PhLogger;
import com.framework.logging.bean.Category;
import org.apache.log4j.Appender;
import org.apache.log4j.Logger;
import org.apache.log4j.spi.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/6/6
 */
public class Hierarchy extends org.apache.log4j.Hierarchy {

  //  private final static PhLogger logger = PhLogger.getLogger(Hierarchy.class);

    private  Map<String,Boolean> loggerInitStatus;


    /**
     * Create a new logger hierarchy.
     *
     * @param root The root of the new hierarchy.
     */
    public Hierarchy(Logger root) {
        super(root);
        loggerInitStatus = new HashMap<>();
    }

    @Override
    public Logger getLogger(String name, LoggerFactory factory) {

        Logger logger = super.getLogger(name,factory);

        if(!Boolean.TRUE.equals(loggerInitStatus.get(name))){

            Category category = Log4jContext.getContext().getCategory(name);

            if(category==null){
                return logger;
            }

            logger.setLevel(category.getLevel());

            logger.removeAllAppenders();

            logger.setAdditivity(false);

            for(Appender appender:category.getAppenderList()){

                logger.addAppender(appender);

            }

            loggerInitStatus.put(category.getKey(),Boolean.TRUE);

        }

        return logger;
    }

}
