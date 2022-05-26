package com.jsreport;

import com.domain.fileparser.FileReaderHelper;
import commons.LogMessage;
import junit.framework.TestCase;
import com.framework.logging.PhLogger;

import java.io.IOException;
import java.net.URISyntaxException;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/18
 */
public class ParseTest extends TestCase {

    private final static PhLogger logger = PhLogger.getLogger(ParseTest.class);

    public void testParseTest() {
        try {
           // doTest();
        } catch (Exception e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }
    }

    private void doTest() throws Exception {

        String test =FileReaderHelper.getFromCurrentClassPath("parseTest.json",ParseTest.class);

        logger.info(new Parse().doParse(test));


    }


}