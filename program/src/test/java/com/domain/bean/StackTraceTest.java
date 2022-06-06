package com.domain.bean;

import junit.framework.TestCase;
import com.framework.logging.PhLogger;
import com.framework.logging.bean.LogMessage;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/25
 */
public class StackTraceTest extends TestCase {

    private final static PhLogger logger = PhLogger.getLogger(StackTraceTest.class);

    public void testStackTraceTest() {

        try {
            doTest();
        } catch (Exception e) {
           logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }

    }

    private void doTest() throws Exception {

       StackTraceElement[] stackTraceElements = new Throwable().getStackTrace();
       assertEquals("doTest",stackTraceElements[0].getMethodName());

    }


}