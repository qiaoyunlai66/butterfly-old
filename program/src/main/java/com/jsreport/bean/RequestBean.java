package com.jsreport.bean;


import java.util.List;

/**
 * @author Joe Qiao
 * @Date 09/02/2018.
 */
public class RequestBean implements Cloneable{
    private Long reportId;
    private String reportName;
    private String infoText;
    private String customerName;
    private Long customerId;
    private String agentId;
    private Long maxRows;
    private String timeZone;
    private String runForCust;
    private Report report;
    private boolean isDayLightTime;
    private boolean isRemoveChart;
    private boolean showEventType;
    //we make a default value not read cache, this can be set by customer to save report and save time later; -- Joe
    private boolean refCache=true;
    private List<ChartRequest> chartRequestList;
    private List<JSTable> jsTableList;

    public String getInfoText() {
        return infoText;
    }

    public void setInfoText(String infoText) {
        this.infoText = infoText;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public Long getMaxRows() {
        return maxRows;
    }

    public void setMaxRows(Long maxRows) {
        this.maxRows = maxRows;
    }

    public String getTimeZone() {
        return timeZone;
    }

    public void setTimeZone(String timeZone) {
        this.timeZone = timeZone;
    }

    public boolean isDayLightTime() {
        return isDayLightTime;
    }

    public void setDayLightTime(boolean dayLightTime) {
        isDayLightTime = dayLightTime;
    }

    public boolean isRemoveChart() {
        return isRemoveChart;
    }

    public void setRemoveChart(boolean removeChart) {
        isRemoveChart = removeChart;
    }

    public boolean isShowEventType() {
        return showEventType;
    }

    public void setShowEventType(boolean showEventType) {
        this.showEventType = showEventType;
    }

    public Long getReportId() {
        return reportId;
    }

    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public Report getReport() {
        return report;
    }

    public void setReport(Report report) {
        this.report = report;
    }

    public String getRunForCust() {
        return runForCust;
    }

    public void setRunForCust(String runForCust) {
        this.runForCust = runForCust;
    }

    public List<ChartRequest> getChartRequestList() {
        return chartRequestList;
    }

    public void setChartRequestList(List<ChartRequest> chartRequestList) {
        this.chartRequestList = chartRequestList;
    }

    public boolean isRefCache() {
        return refCache;
    }

    public void setRefCache(boolean refCache) {
        this.refCache = refCache;
    }

    public List<JSTable> getJsTableList() {
        return jsTableList;
    }

    public void setJsTableList(List<JSTable> jsTableList) {
        this.jsTableList = jsTableList;
    }
    
    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
