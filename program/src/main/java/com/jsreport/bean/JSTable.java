package com.jsreport.bean;

public class JSTable {
    private String tableUuid;
    private Integer size;
    private String reportCSVDataPath;

    public String getTableUuid() {
        return tableUuid;
    }

    public void setTableUuid(String tableUuid) {
        this.tableUuid = tableUuid;
    }

    public String getReportCSVDataPath() {
        return reportCSVDataPath;
    }

    public void setReportCSVDataPath(String reportCSVDataPath) {
        this.reportCSVDataPath = reportCSVDataPath;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }
}
