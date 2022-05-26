package com.jsreport.tools;

import com.domain.fileparser.FileReaderHelper;
import commons.LogMessage;
import junit.framework.TestCase;
import com.framework.logging.PhLogger;

import java.io.IOException;
import java.net.URISyntaxException;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/19
 */
public class DefinitionHelperTest extends TestCase {

    private final static PhLogger logger = PhLogger.getLogger(DefinitionHelperTest.class);

    public void testDefinitionHelperTest() {
        try {
           // doTest();
        }catch (Exception e){
           logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }
    }

    private void doTest() throws Exception {

        String source = FileReaderHelper.getFromCurrentClassPath("source.json",DefinitionHelperTest.class);
        String target =  FileReaderHelper.getFromCurrentClassPath("target.json",DefinitionHelperTest.class);

        logger.info(new DefinitionHelper().trans(source,target));

    }


}