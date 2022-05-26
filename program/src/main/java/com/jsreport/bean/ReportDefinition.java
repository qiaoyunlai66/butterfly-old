package com.jsreport.bean;

public class ReportDefinition {
    private String uid;
    private String name;
    private Long reportId;
    private Long maxRows;
    private Type type;
    private Chart reportFormat;
    private String customerName;
    private Integer reportLines;
    private Long customerId;
    private Integer maxTableSize;

    public enum Type {
        REPORT_WIDGET,CHART,TABLE
    }

    private boolean reportShowSummary=false;
    private boolean showEventType=true;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getReportId() {
        return reportId;
    }

    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public Chart getReportFormat() {
        return reportFormat;
    }

    public void setReportFormat(Chart reportFormat) {
        this.reportFormat = reportFormat;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Long getMaxRows() {
        return maxRows;
    }

    public void setMaxRows(Long maxRows) {
        this.maxRows = maxRows;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public boolean isReportShowSummary() {
        return reportShowSummary;
    }

    public void setReportShowSummary(boolean reportShowSummary) {
        this.reportShowSummary = reportShowSummary;
    }

    public boolean isShowEventType() {
        return showEventType;
    }

    public void setShowEventType(boolean showEventType) {
        this.showEventType = showEventType;
    }

    public Integer getMaxTableSize() {
        return maxTableSize;
    }

    public void setMaxTableSize(Integer maxTableSize) {
        this.maxTableSize = maxTableSize;
    }

    public Integer getReportLines() {
        return reportLines;
    }

    public void setReportLines(Integer reportLines) {
        this.reportLines = reportLines;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }
}
