package com.joe.qiao.drreports.impl;

import com.joe.qiao.domain.logging.ButterflyLogger;
import com.joe.qiao.domain.logging.LogMessage;
import com.joe.qiao.drreports.core.Manufacture;
import com.joe.qiao.drreports.core.Parser;
import com.joe.qiao.drreports.core.Sectional;
import com.joe.qiao.drreports.parser.JsonAnnotationParser;
import com.joe.qiao.drreports.section.CoverPageSectional;
import com.joe.qiao.drreports.section.ContentSectional;
import com.joe.qiao.domain.fileparser.FileReaderHelper;
import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.jasper.builder.export.JasperPdfExporterBuilder;
import net.sf.dynamicreports.report.builder.component.ComponentBuilder;
import net.sf.dynamicreports.report.constant.LineStyle;
import net.sf.dynamicreports.report.constant.SplitType;
import net.sf.dynamicreports.report.exception.DRException;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import static net.sf.dynamicreports.report.builder.DynamicReports.*;

/**
 * @author Joe Qiao
 * @Date 19/01/2018.
 */
public class JsonAnnotationManuFacture extends AbstractManufacture {
    JasperPdfExporterBuilder pdfExporter = export.pdfExporter("/Users/qiaoyunlai/stackoverflow/material/customize/gen.pdf");
    private final static ButterflyLogger logger = ButterflyLogger.getLogger(JsonAnnotationManuFacture.class);
    public JsonAnnotationManuFacture(Parser parser){
        this.parser = parser;
    }
    @Override
    public void manufacture() {
        try {
            this.genReport().toPdf(pdfExporter);
        } catch (DRException e) {
            logger.error(LogMessage.PH_APPSERVER_JOE_PROGRAM_GENERIC_ERROR,e);
        }
    }

    
    public static void main(String[] args) {
        Parser parser = null;
        try {
            String path = "/Users/qiaoyunlai/stackoverflow/project/butterfly/joe-program/src/main/resources/com/joe/qiao/drreports/impl/jsonAnnotationParser.json";
            parser = new JsonAnnotationParser(FileReaderHelper.parseFile(path));
        } catch (Exception e) {
            System.out.println("read json file error: ");
            e.printStackTrace();
        }
        Manufacture c= new JsonAnnotationManuFacture(parser);
        try {
            c.manufacture();
        } catch (DRException e) {
            logger.error(LogMessage.PH_APPSERVER_JOE_PROGRAM_GENERIC_ERROR,e);
        }
    }
}
