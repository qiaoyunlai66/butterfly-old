package com.joe.qiao.connectwise.xslt;

import com.joe.qiao.domain.fileparser.FileReaderHelper;
import com.joe.qiao.domain.logging.ButterflyLogger;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.*;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 02/08/2018.
 */
public class XsltTransferConfig {
    ButterflyLogger logger = ButterflyLogger.getLogger(XsltTransferConfig.class);

    public static void main(String[] args) {
        XsltTransferConfig testXsltTransfer = new XsltTransferConfig();
        try {
           // testXsltTransfer.testSoapTransfer();
            testXsltTransfer.testRestTransfer();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void testSoapTransfer() throws Exception {
        String xml = FileReaderHelper.parseFile("/Users/qiaoyunlai/stackoverflow/project/butterfly/resources/material/ConnectWise/CWSOAP/device-insert/beforeINsert.xml");
        Document document = createDocument(new StringReader(xml), false);
        String xslt = "/Users/qiaoyunlai/stackoverflow/project/butterfly/resources/material/ConnectWise/xslt/ConnectWise-Config-Insert.xsl";
        String request = transform(document,xslt);
        logger.info(request);
    }
    void testRestTransfer() throws Exception {
        String xml = FileReaderHelper.parseFile("/Users/qiaoyunlai/stackoverflow/project/butterfly/resources/material/ConnectWise/CWSOAP/device-insert/beforeINsert.xml");
        Document document = createDocument(new StringReader(xml), false);
        String xslt = "/Users/qiaoyunlai/stackoverflow/project/butterfly/resources/material/ConnectWise/xslt/rest/CW-Configuration-Insert.xsl";
        String request = transform(document,xslt);
        logger.info(request);
    }
    
    public static String transform(Document document, String xsl) throws Exception {

        //source
        DOMSource source = new DOMSource(document);

        //result
        StringWriter outWriter = new StringWriter();
        StreamResult result = new StreamResult(outWriter);

        //transformer
        File xslt = new File(xsl);
        StreamSource xslSource = new StreamSource(xslt);
        TransformerFactory tFactory = TransformerFactory.newInstance();
        Transformer transformer = tFactory.newTransformer(xslSource);

        //transform
        transformer.transform(source, result);
        StringBuffer sb = outWriter.getBuffer();
        return sb.toString();
    }

    public static Document createDocument(Reader reader, boolean namespaceAware) throws ParserConfigurationException, SAXException, IOException {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setNamespaceAware(namespaceAware);
        DocumentBuilder db = dbf.newDocumentBuilder();
        return db.parse(new InputSource(reader));
    }
    
}
