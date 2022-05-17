package com.jsreport.bean;

import com.domain.fileparser.FileReaderHelper;
import commons.LogMessage;
import commons.json.JSONHelper;
import junit.framework.TestCase;
import com.framework.logging.PhLogger;

import java.io.IOException;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/16
 */
public class DesignerTest extends TestCase {

    private final static PhLogger logger = PhLogger.getLogger(DesignerTest.class);

    public void testDesignerTest() {
        try {
            doTest();
        } catch (Exception e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }
    }

    private void doTest() throws Exception {

        String json = FileReaderHelper.parseFile("/Users/joeqiao/projects/butterfly/program/src/test/resources/com/jsreport/jsreport_bundle_router_health_design.json");

        Designer designer = JSONHelper.fromJackJson(json,Designer.class);

        logger.debug(JSONHelper.toJsonJackSonWithPrettyPrint(designer.getProperties()));

    }


}