package com.drreports.impl;

import com.drreports.core.Manufacture;
import com.drreports.core.Parser;
import com.drreports.parser.JsonAnnotationParser;
import com.domain.fileparser.FileReaderHelper;
import com.framework.logging.PhLogger;
import com.framework.logging.bean.LogMessage;
import net.sf.dynamicreports.jasper.builder.export.JasperPdfExporterBuilder;
import net.sf.dynamicreports.report.exception.DRException;

import static net.sf.dynamicreports.report.builder.DynamicReports.*;

/**
 * @author Joe Qiao
 * @Date 19/01/2018.
 */
public class JsonAnnotationManuFacture extends AbstractManufacture {
    JasperPdfExporterBuilder pdfExporter = export.pdfExporter("/Users/qiaoyunlai/stackoverflow/material/customize/gen.pdf");
    private final static PhLogger logger = PhLogger.getLogger(JsonAnnotationManuFacture.class);
    public JsonAnnotationManuFacture(Parser parser){
        this.parser = parser;
    }
    @Override
    public void manufacture() {
        try {
            this.genReport().toPdf(pdfExporter);
        } catch (DRException e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }
    }

    
    public static void main(String[] args) {
        Parser parser = null;
        try {
            String path = "/Users/qiaoyunlai/stackoverflow/project/butterfly/joe-program/src/main/resources/com/joe/qiao/drreports/impl/jsonAnnotationParser.json";
            parser = new JsonAnnotationParser(FileReaderHelper.getResource(path));
        } catch (Exception e) {
            System.out.println("read json file error: ");
            e.printStackTrace();
        }
        Manufacture c= new JsonAnnotationManuFacture(parser);
        try {
            c.manufacture();
        } catch (DRException e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }
    }
}
