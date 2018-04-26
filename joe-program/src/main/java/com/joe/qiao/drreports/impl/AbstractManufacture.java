package com.joe.qiao.drreports.impl;

import com.joe.qiao.domain.logging.ButterflyLogger;
import com.joe.qiao.domain.logging.LogMessage;
import com.joe.qiao.drreports.core.Manufacture;
import com.joe.qiao.drreports.core.Parser;
import com.joe.qiao.drreports.core.Sectional;
import com.joe.qiao.drreports.global.GlobalContext;
import com.joe.qiao.drreports.section.ContentSectional;
import com.joe.qiao.drreports.section.CoverPageSectional;
import net.sf.dynamicreports.jasper.builder.JasperConcatenatedReportBuilder;
import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.builder.component.ComponentBuilder;
import net.sf.dynamicreports.report.constant.SplitType;
import net.sf.dynamicreports.report.exception.DRException;

import java.util.ArrayList;
import java.util.List;

import static net.sf.dynamicreports.report.builder.DynamicReports.*;

/**
 * @author Joe Qiao
 * @Date 13/04/2018.
 */
public abstract class AbstractManufacture implements Manufacture {
    protected static final ButterflyLogger logger = ButterflyLogger.getLogger(AbstractManufacture.class);
    protected Parser<List<Sectional>> parser;
    
    public JasperConcatenatedReportBuilder genReport() throws DRException {
        if(parser ==null||!parser.parse()){
            logger.error(LogMessage.PH_APPSERVER_CUSTOMIZE_PARSE_ERROR,"Configuration parse error or nothing to parse");
            return null;
        }
        JasperReportBuilder jasperReportBuilder = null;
        List<Sectional> sectionals = parser.getResult();
        JasperReportBuilder coverPageReport = null;
        JasperReportBuilder tocReport = null;
        int tocIndex = 0;
        List<ComponentBuilder> tocBuilders = new ArrayList<>();
        if(sectionals!=null &&sectionals.size()>0){
            for(Sectional sectional:sectionals){
                if(sectional instanceof CoverPageSectional){
                    coverPageReport = report().title(((CoverPageSectional) sectional).getComponentBuilder()).setTitleSplitType(SplitType.IMMEDIATE);
                }else if(sectional instanceof ContentSectional){
                    ComponentBuilder componentBuilder = ((ContentSectional) sectional).getComponentBuilder();
                    if(componentBuilder!=null) {
                        if (tocIndex != 0) {
                            tocBuilders.add(cmp.pageBreak());
                        }
                        tocBuilders.add(componentBuilder);
                        tocIndex++;
                    }
                }
            }
        }
        tocReport=report().title(tocBuilders.toArray(new ComponentBuilder[tocBuilders.size()])).tableOfContents().setTitleSplitType(SplitType.IMMEDIATE);
        if(GlobalContext.getGlobalContext().getTocCustomize()!=null){
            tocReport.setTableOfContents(GlobalContext.getGlobalContext().getTocCustomize());
        }
        if(GlobalContext.getGlobalContext().getPageMarginBuilder()!=null){
            tocReport.setPageMargin(GlobalContext.getGlobalContext().getPageMarginBuilder());
        }
        return concatenatedReport().concatenate(
                coverPageReport,tocReport
        );
    }
}
