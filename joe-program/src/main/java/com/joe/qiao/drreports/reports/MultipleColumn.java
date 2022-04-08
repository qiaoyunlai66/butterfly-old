/**
 * DynamicReports - Free Java reporting library for creating reports dynamically
 *
 * Copyright (C) 2010 - 2016 Ricardo Mariaca
 * http://www.dynamicreports.org
 *
 * This file is part of DynamicReports.
 *
 * DynamicReports is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * DynamicReports is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with DynamicReports. If not, see <http://www.gnu.org/licenses/>.
 */

package com.joe.qiao.drreports.reports;

import com.joe.qiao.drreports.global.PDFToImageConverter;
import com.joe.qiao.drreports.global.StyleFontTemplate;
import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.jasper.builder.export.JasperPdfExporterBuilder;
import net.sf.dynamicreports.jasper.builder.export.JasperRtfExporterBuilder;
import net.sf.dynamicreports.report.base.expression.AbstractSimpleExpression;
import net.sf.dynamicreports.report.builder.ReportBuilder;
import net.sf.dynamicreports.report.builder.component.MultiPageListBuilder;
import net.sf.dynamicreports.report.builder.component.SubreportBuilder;
import net.sf.dynamicreports.report.builder.component.VerticalListBuilder;
import net.sf.dynamicreports.report.constant.*;
import net.sf.dynamicreports.report.definition.ReportParameters;
import net.sf.dynamicreports.report.exception.DRException;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.data.JRMapCollectionDataSource;
import org.apache.commons.collections.CollectionUtils;

import java.awt.image.BufferedImage;
import java.text.SimpleDateFormat;
import java.util.*;

import static net.sf.dynamicreports.report.builder.DynamicReports.*;

/**
 * @author Ricardo Mariaca (r.mariaca@dynamicreports.org)
 */
public class MultipleColumn {
    JasperPdfExporterBuilder pdfExporter = export.pdfExporter("/Users/qiaoyunlai/Documents/pdf/test.pdf");
    JasperRtfExporterBuilder rtfExporter = export.rtfExporter("/Users/qiaoyunlai/Documents/pdf/test.rtf");
    SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd yyyy, hh:mm:ss a z");


    public MultipleColumn() {
		build();
	}

	private void build() {
		SubreportBuilder subreport = cmp.subreport(new SubreportDesign())
			.setDataSource(new SubreportData());
		try {
			JasperReportBuilder mainReport = report()
			  //.setTemplate(Templates.reportTemplate)
                    .setTemplate(StyleFontTemplate.DEFAULTTABLEREPORTTEMPLATE)
                    .setPageFormat(PageType.A4, PageOrientation.LANDSCAPE)
			  .fields(
			          field("comments", List.class),
                      field("instDate",type.longType())
              )
			  .columns(
			          col.reportRowNumberColumn("Rank"),
                      col.column("Field1", "field1", type.stringType()),
                      col.column("Field2", "field2", type.stringType()),
                      col.column("Field3", "field3", type.stringType()),
                      col.column("Field4", "field4", type.stringType()),
                      col.column("Field5", "field5", type.stringType()),
                      col.column("Field6", "field6",Date.class),
                      col.column("InstDate",new SimpleExpression("instDate")),

                      col.column("Item", "item", type.stringType()),
			  	col.column("Quantity", "quantity", type.integerType()),
			  	col.componentColumn("Comments", subreport),
                      col.column("Name", "name", type.stringType()),
                      col.column("Value", "value", type.stringType()))
			  .title(Templates.createTitleComponent("ColumnSubreportData"))
			  .pageFooter(Templates.footerComponent)
			  .setDataSource(createDataSource());
                   // .toPdf(pdfExporter);
			  //.show();
            JasperReportBuilder attachmentReport = report();
            VerticalListBuilder ver = cmp.verticalList();

            String path = "/Users/qiaoyunlai/Downloads/report-TicketID1256105ServerCPUWarningonussvnplesx55fortinet-uscominussvnplesx55fortinet-uscom192168155-1649292464589.pdf";

            List<BufferedImage> images = PDFToImageConverter.convert(path);

            if(CollectionUtils.isNotEmpty(images)){

                for(BufferedImage image:images){

                    ver.add(cmp.image(image).setImageScale(ImageScale.REAL_SIZE));

                }

            }

          //  attachmentReport.title(cmp.text("dsd"));
            attachmentReport.summary(ver);
//            attachmentReport.su
         //   attachmentReport.setPageMargin(margin().setLeft(20).setRight(20).setTop(30).setBottom(30));
           // attachmentReport.setSummarySplitType(SplitType.IMMEDIATE);
            //attachmentReport.pageFooter(template.pageFooter());
            concatenatedReport().continuousPageNumbering().concatenate(mainReport).export(rtfExporter);
		} catch (DRException e) {
			e.printStackTrace();
		}
	}

    private class SimpleExpression extends AbstractSimpleExpression<String> {
        private static final long serialVersionUID = 1L;
        private String req;
        public SimpleExpression(String req){
            this.req=req;
        }
        @Override
        public String evaluate(ReportParameters reportParameters) {
            if(req!=null) {
                Long time = reportParameters.getValue(req);
                if (time != null) {
                    try {
                        return dateFormat.format(new Date(time));
                    } catch (Exception e) {
                       // logger.error(LogMessage.PH_APPSERVER_DEVICE_CONFIG_ERROR, e);
                        return "";
                    }
                }
            }
            return "";
        }
    }

	private class SubreportDesign extends AbstractSimpleExpression<JasperReportBuilder> {
		private static final long serialVersionUID = 1L;

		@Override
		public JasperReportBuilder evaluate(ReportParameters reportParameters) {
			JasperReportBuilder report = report()
				.columns(col.column("comment", type.stringType()));
			return report;
		}
	}

	private class SubreportData extends AbstractSimpleExpression<JRDataSource> {
		private static final long serialVersionUID = 1L;

		@Override
		public JRDataSource evaluate(ReportParameters reportParameters) {
			Collection<Map<String, ?>> value = reportParameters.getValue("comments");
			return new JRMapCollectionDataSource(value);
		}
	}

  private JRDataSource createDataSource() {
  	    List<ReportData> datasource = new ArrayList<ReportData>();
        for(int i=0;i<45;i++) {
            ReportData data = new ReportData();
            List<Map<String, Object>> comments = new ArrayList<Map<String, Object>>();
            Map<String, Object> values = new HashMap<String, Object>();
            values.put("comment", "comment1");
            comments.add(values);
            values = new HashMap<String, Object>();
            values.put("comment", "comment2");
            comments.add(values);
            values = new HashMap<String, Object>();
            values.put("comment", "comment3");
            comments.add(values);
            data.setItem("Book");
            data.setQuantity(new Integer(10));
             data.setComments(comments);
             data.setName("HOST-2002:ac14:1414:0:20c:29ff:fe4f:5a4c");
             data.setField1("HOST-2002:ac14:1414:0:20c:29ff:fe4f:5a4c");
            data.setField2("HOST-2002:ac14:1414:0:20c:29ff:fe4f:5a4c");
            data.setField3("HOST-2002:ac14:1414:0:20c:29ff:fe4f:5a4c");
            data.setField4("HOST-2002:ac14:1414:0:20c:29ff:fe4f:5a4c");
            data.setField5("HOST-2002:ac14:1414:0:20c:29ff:fe4f:5a4c");
            data.setField6(new Date());
            data.setInstDate(new Date().getTime());
            datasource.add(data);
        
//            data = new ReportData();
//            comments = new ArrayList<Map<String, Object>>();
//            values = new HashMap<String, Object>();
//            values.put("comment", "comment1");
//            comments.add(values);
//            values = new HashMap<String, Object>();
//            values.put("comment", "comment2");
//            comments.add(values);
//            data.setItem("Notebook");
//            data.setQuantity(new Integer(20));
//            //data.setComments(comments);
//            datasource.add(data);
        }

		return new JRBeanCollectionDataSource(datasource);
	}

	public class ReportData {
		private String item;
		private Integer quantity;
		private List<Map<String, Object>> comments;
		private String name;
		private String value;
        private String field1;
        private String field2;
        private String field3;
        private String field4;
        private String field5;
        private Date field6;
        private long instDate;

        public long getInstDate() {
            return instDate;
        }

        public void setInstDate(long instDate) {
            this.instDate = instDate;
        }

        public String getItem() {
			return item;
		}

		public void setItem(String item) {
			this.item = item;
		}

		public Integer getQuantity() {
			return quantity;
		}

		public void setQuantity(Integer quantity) {
			this.quantity = quantity;
		}

		public List<Map<String, Object>> getComments() {
			return comments;
		}

		public void setComments(List<Map<String, Object>> comments) {
			this.comments = comments;
		}

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public String getField1() {
            return field1;
        }

        public void setField1(String field1) {
            this.field1 = field1;
        }

        public String getField2() {
            return field2;
        }

        public void setField2(String field2) {
            this.field2 = field2;
        }

        public String getField3() {
            return field3;
        }

        public void setField3(String field3) {
            this.field3 = field3;
        }

        public String getField4() {
            return field4;
        }

        public void setField4(String field4) {
            this.field4 = field4;
        }

        public String getField5() {
            return field5;
        }

        public void setField5(String field5) {
            this.field5 = field5;
        }

        public Date getField6() {
            return field6;
        }

        public void setField6(Date field6) {
            this.field6 = field6;
        }
    }

	public static void main(String[] args) {
		new MultipleColumn();
	}
}