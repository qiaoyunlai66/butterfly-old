package com.server;

import com.framework.logging.PhLogger;
import commons.LogMessage;
import junit.framework.TestCase;

public class JsreportServerBeanTest extends TestCase {

    private static final PhLogger logger = PhLogger.getLogger(JsreportServerBeanTest.class);

    public void testPublish() {

        for(int i=0;i<1;i++){

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
            }

            JsreportServerBean.getJsCommunicate().publish("request");

        }
    }
}