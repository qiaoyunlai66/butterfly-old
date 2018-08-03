package com.joe.qiao.connectwise.xslt;

import com.joe.qiao.domain.fileparser.FileReaderHelper;
import com.joe.qiao.domain.logging.ButterflyLogger;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 03/08/2018.
 */
public class XmlToJson {
    ButterflyLogger logger = ButterflyLogger.getLogger(XmlToJson.class);

    public static void main(String[] args) {
        XmlToJson testXmlToJson = new XmlToJson();
        testXmlToJson.test();
    }

    void test() {
        String xml = FileReaderHelper.parseFile("/Users/qiaoyunlai/stackoverflow/project/butterfly/resources/material/ConnectWise/CWSOAP/device-insert/afterXsltINsert.xml");
        
    }
}
