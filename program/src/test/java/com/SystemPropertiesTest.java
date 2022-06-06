package com;

import com.framework.logging.PhLogger;
import com.framework.logging.bean.LogMessage;
import commons.json.JSONHelper;
import junit.framework.TestCase;

import java.util.Properties;


public class SystemPropertiesTest extends TestCase {

    private final static PhLogger logger = PhLogger.getLogger(SystemPropertiesTest.class);


    public void testSystemProperties(){
        try {
            doTest();
        } catch (Exception exception) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,exception);
        }
    }

    private void doTest() throws Exception {

        Properties systemProperties = System.getProperties();

//        systemProperties.setProperty("joeqiao","joeqiao");

//        properties.list(System.out);

        logger.info("System properties: " + JSONHelper.toJsonJackSonWithPrettyPrint(systemProperties));

    }

}