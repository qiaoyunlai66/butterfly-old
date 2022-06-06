package com.domain.bean;

import com.domain.fileparser.FileReaderHelper;
import com.framework.logging.bean.LogMessage;
import commons.json.JSONHelper;
import junit.framework.TestCase;
import com.framework.logging.PhLogger;

import java.io.IOException;
import java.net.URISyntaxException;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/16
 */
public class JsonInnerClassTest extends TestCase {

    private final static PhLogger logger = PhLogger.getLogger(JsonInnerClassTest.class);

    public void testJsonInnerClassTest() {
        try {
            doTest();
        } catch (Exception e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }

    }

    private void doTest() throws IOException, URISyntaxException {

        String json = FileReaderHelper.getResource("testJsonInnerClass.json",JsonInnerClassTest.class);

        JsonInnerClass jsonInnerClass = JSONHelper.fromJackJson(json,JsonInnerClass.class);

        assertEquals("inner1",jsonInnerClass.getOutName());

    }


}