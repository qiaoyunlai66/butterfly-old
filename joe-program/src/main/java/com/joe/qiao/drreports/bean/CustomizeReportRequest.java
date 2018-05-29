package com.joe.qiao.drreports.bean;


import com.joe.qiao.drreports.core.PlaceHolder;

import java.util.List;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 14/05/2018.
 */
public class CustomizeReportRequest {
   private CustomizeReport customizeReport;
   
   private List<PlaceHolder> placeHolderList;
   
   public CustomizeReportRequest(){
   }

    public CustomizeReportRequest(CustomizeReport customizeReport, List<PlaceHolder> placeHolderList) {
        this.customizeReport = customizeReport;
        this.placeHolderList = placeHolderList;
    }

    public CustomizeReport getCustomizeReport() {
        return customizeReport;
    }

    public void setCustomizeReport(CustomizeReport customizeReport) {
        this.customizeReport = customizeReport;
    }

    public List<PlaceHolder> getPlaceHolderList() {
        return placeHolderList;
    }

    public void setPlaceHolderList(List<PlaceHolder> placeHolderList) {
        this.placeHolderList = placeHolderList;
    }
}
