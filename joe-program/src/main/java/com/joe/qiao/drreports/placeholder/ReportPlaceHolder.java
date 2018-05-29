package com.joe.qiao.drreports.placeholder;


import com.joe.qiao.drreports.core.PlaceHolder;
import org.apache.commons.lang3.StringUtils;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 21/05/2018.
 */
public class ReportPlaceHolder implements PlaceHolder<String,String>{
    
    private String reportId;
    
    public ReportPlaceHolder(){}

    public ReportPlaceHolder(String reportId) {
        this.reportId = reportId;
    }

    @Override
    public String placeHolder(String tem) {
        PlaceHolderConvertor placeHolderConvertor = new PlaceHolderConvertor(PlaceHolderConvertor.PLACE_HOLDER_REPORTID);
        return StringUtils.isNotEmpty(reportId)?placeHolderConvertor.format(tem,reportId):tem;
    }

    public String getReportId() {
        return reportId;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
    }
}
