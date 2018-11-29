package com.joe.qiao.connectwise.xslt;

import com.joe.qiao.domain.fileparser.FileReaderHelper;
import com.joe.qiao.domain.json.JSONHelper;
import com.joe.qiao.domain.logging.ButterflyLogger;
import org.json.XML;

import java.io.IOException;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 03/08/2018.
 */
public class XmlToJson {
    ButterflyLogger logger = ButterflyLogger.getLogger(XmlToJson.class);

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
        String xml = FileReaderHelper.parseFile("/Users/qiaoyunlai/stackoverflow/project/butterfly/resources/material/ConnectWise/CWSOAP/device-insert/rest_request_config.xml");
        logger.info(JSONHelper.toJsonJackSonWithPrettyPrint(XML.toJSONObject(xml).toString()));
    }
    void ticketTransfer() throws Exception {
        String xml = FileReaderHelper.parseFile("/Users/qiaoyunlai/stackoverflow/project/butterfly/resources/material/ConnectWise/CWSOAP/Incident-Outbound/request-ticket.xml");
        logger.info(JSONHelper.toJsonJackSonWithPrettyPrint(XML.toJSONObject(xml).toString()));
    }
}
