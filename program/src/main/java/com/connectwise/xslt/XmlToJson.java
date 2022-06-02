package com.connectwise.xslt;

import com.domain.fileparser.FileReaderHelper;
import com.framework.logging.PhLogger;
import commons.json.JSONHelper;
import org.json.XML;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 03/08/2018.
 */
public class XmlToJson {
    PhLogger logger = PhLogger.getLogger(XmlToJson.class);

    public static void main(String[] args) {
        XmlToJson testXmlToJson = new XmlToJson();
        try {
           // testXmlToJson.configTransfer();
            testXmlToJson.ticketTransfer();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void configTransfer() throws Exception {
        String xml = FileReaderHelper.getResource("/Users/qiaoyunlai/stackoverflow/project/butterfly/resources/material/ConnectWise/CWSOAP/device-insert/rest_request_config.xml");
        logger.info(JSONHelper.toJsonJackSonWithPrettyPrint(XML.toJSONObject(xml).toString()));
    }
    void ticketTransfer() throws Exception {
        String xml = FileReaderHelper.getResource("/Users/qiaoyunlai/stackoverflow/project/butterfly/resources/material/ConnectWise/CWSOAP/Incident-Outbound/request-ticket.xml");
        logger.info(JSONHelper.toJsonJackSonWithPrettyPrint(XML.toJSONObject(xml).toString()));
    }
}
