package com;

import com.framework.logging.PhLogger;
import com.framework.logging.bean.LogMessage;
import commons.json.JSONHelper;
import org.junit.BeforeClass;

import java.util.Properties;


public class SystemPropertiesTest extends SuperTest {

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

        logger.info("System properties: " + JSONHelper.toJsonJackSonWithPrettyPrint(systemProperties));

    }

}