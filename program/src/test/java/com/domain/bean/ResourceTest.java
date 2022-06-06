package com.domain.bean;

import com.framework.logging.PhLogger;
import com.framework.logging.bean.LogMessage;
import junit.framework.TestCase;

import java.io.IOException;
import java.util.Properties;

public class ResourceTest extends TestCase {

    private final static PhLogger logger = PhLogger.getLogger(ResourceTest.class);
    public static String TEST_RESOURCE_PATH="test.resource.path";


    public void testResource(){
        Properties prop = new Properties();

        try {

            prop.load(Thread.currentThread().getContextClassLoader().getResourceAsStream("test_resource.properties"));

            assertEquals(prop.getProperty(TEST_RESOURCE_PATH),"butterfly/program/resources");

        } catch (IOException e) {

            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);

        }

    }

}