package com.clickhouse;

import com.domain.fileparser.FileReaderHelper;
import commons.json.JSONHelper;
import junit.framework.TestCase;
import com.framework.logging.PhLogger;
import commons.LogMessage;
import org.apache.commons.lang.StringUtils;

import java.io.InputStream;
import java.io.StringBufferInputStream;
import java.io.StringReader;
import java.net.URL;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/31
 */
public class PayloadTest extends TestCase {

    private final static PhLogger logger = PhLogger.getLogger(PayloadTest.class);

    public void testPayloadTest() {
        try {
            doTest();
        } catch (Exception e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR, e);
        }
    }

    private void doTest() throws Exception {
       // URL url = Thread.currentThread().getContextClassLoader().getResource("com/clickhouse/payload.json");

        Payload payload = JSONHelper.fromJackJson(FileReaderHelper.getResource("payload.json",this.getClass()),Payload.class);

        logger.info("Ingests: "+ StringUtils.join(payload.getIngests(),","));
        logger.info("querys: "+ StringUtils.join(payload.getQuerys(),","));
        logger.info("nodes: "+ StringUtils.join(payload.getNodes(),","));

    }


}