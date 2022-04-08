package com.joe.qiao.jira;

import com.joe.qiao.domain.fileparser.FileReaderHelper;
import com.joe.qiao.domain.json.JSONHelper;
import com.joe.qiao.drreports.global.StyleFontTemplate;
import com.joe.qiao.drreports.reports.MultipleColumn;
import com.joe.qiao.drreports.reports.Templates;
import net.sf.dynamicreports.jasper.builder.export.JasperDocxExporterBuilder;
import net.sf.dynamicreports.jasper.builder.export.JasperPdfExporterBuilder;
import net.sf.dynamicreports.report.constant.PageOrientation;
import net.sf.dynamicreports.report.constant.PageType;
import net.sf.dynamicreports.report.exception.DRException;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

import static net.sf.dynamicreports.report.builder.DynamicReports.*;

/**
 * @author Joe Qiao
 * @Date 04/04/2019.
 */
public class TransferCsv {

    JasperPdfExporterBuilder pdfExporter = export.pdfExporter("/stackoverflow/doc/jira/Jira_fields.pdf");
    JasperDocxExporterBuilder wordExporter = export.docxExporter("/stackoverflow/doc/jira/Jira_fields.docx");

    SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd yyyy, hh:mm:ss a z");
    public TransferCsv(){
        try {
            build();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new TransferCsv();
    }

    private void build() throws Exception {

        List<Field> fieldList = JSONHelper.fromJsonForObjList(FileReaderHelper.parseFile("/Users/joeqiao/stackoverflow/projects/butterfly/resources/material/jira/fields.json"),Field.class);
        JSONObject issueObject = new JSONObject(FileReaderHelper.parseFile("/Users/joeqiao/stackoverflow/projects/butterfly/resources/material/jira/issue.json"));
        Map<String,List<Field>> typeFields = new HashMap<>();  //field mapping type-->field
        Map<String,Object> issueKeyMap = new HashMap<>(); //issue key mapping key-->object
        Set<String> keyset = issueObject.keySet();
        for(String key:keyset){
            issueKeyMap.put(key,issueObject.get(key));
        }
        for(Field field:fieldList){
            String type = "not allowed to change and null type";
            if(field.getSchema()==null){
            }else {
                type =null; //field.getSchema().getType();
            }
            List<Field> fields = typeFields.get(type);
            if (fields == null) {
                fields = new ArrayList<>();
                typeFields.put(type, fields);
            }
            fields.add(field);
        }

            report()
                    .setTemplate(StyleFontTemplate.DEFAULTTABLEREPORTTEMPLATE)
                    .setPageFormat(PageType.A4, PageOrientation.LANDSCAPE)
                    .columns(
                            col.reportRowNumberColumn("Rank"),
                            col.column("Type", "type", type.stringType()),
                            col.column("Field Name", "fieldName", type.stringType()),
                            col.column("Field key", "fieldKey", type.stringType()),
                            col.column("System(true) or customer(false) defined", "custom", type.booleanType()),
                            col.column("Example", "example", type.stringType()).setFixedWidth(400)
                    )
                    .title(Templates.createTitleComponent("Jira Fileds"))
                    .pageFooter(Templates.footerComponent)
                    .setDataSource(createDataSource(typeFields,issueKeyMap))
        //            .toPdf(pdfExporter);
        .toDocx(wordExporter);
                    //.show();
    }

    private JRDataSource createDataSource(Map<String, List<Field>> typeFields, Map<String, Object> issueKeyMap) {
        List<ReportData> datasource = new ArrayList<>();
        Set<String> types = typeFields.keySet();
        for(String type:types){
            List<Field> fields = typeFields.get(type);
            for(Field field:fields){
                ReportData reportData = new ReportData();
                reportData.setType(type);
                reportData.setCustom(field.isCustom());
                reportData.setFieldKey(field.getKey());
                reportData.setFieldName(field.getName());
                Object o = issueKeyMap.get(field.getKey());
                String example = "no example now";
                if(o!=null&&!"null".equals(o.toString())){
                    try {
                        example=JSONHelper.toJsonJackSonWithPrettyPrint(o.toString());
                    } catch (Exception e) {
                        example = o.toString();
                    }
                }
                reportData.setExample(example);

                datasource.add(reportData);
            }
        }
        return new JRBeanCollectionDataSource(datasource);
    }

    public class ReportData{
        private String type;
        private String fieldName;
        private String fieldKey;
        private boolean custom;
        private String example;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getFieldName() {
            return fieldName;
        }

        public void setFieldName(String fieldName) {
            this.fieldName = fieldName;
        }

        public String getFieldKey() {
            return fieldKey;
        }

        public void setFieldKey(String fieldKey) {
            this.fieldKey = fieldKey;
        }

        public boolean isCustom() {
            return custom;
        }

        public void setCustom(boolean custom) {
            this.custom = custom;
        }

        public String getExample() {
            return example;
        }

        public void setExample(String example) {
            this.example = example;
        }
    }
}
