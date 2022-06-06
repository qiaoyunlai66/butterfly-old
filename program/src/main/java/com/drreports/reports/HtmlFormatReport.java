package com.drreports.reports;

import com.domain.fileparser.FileReaderHelper;
import com.framework.logging.PhLogger;
import com.framework.logging.bean.LogMessage;
import net.sf.dynamicreports.report.constant.Markup;

import static net.sf.dynamicreports.report.builder.DynamicReports.cmp;
import static net.sf.dynamicreports.report.builder.DynamicReports.report;
import static net.sf.dynamicreports.report.builder.DynamicReports.stl;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 25/04/2018.
 */
public class HtmlFormatReport {
    PhLogger logger = PhLogger.getLogger(HtmlFormatReport.class);
    public static void main(String[] args) {
       HtmlFormatReport htmlFormatReport = new HtmlFormatReport();
       htmlFormatReport.test();
    }
    void test(){
        try {
            report().summary(
                    cmp.text(FileReaderHelper.getResource("htmlreport.html",this.getClass()))
                           .setStyle(stl.style().setMarkup(Markup.HTML))
            ).show();
        } catch (Exception e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR);
        }
    }
}
