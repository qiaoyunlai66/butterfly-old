/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.joe.qiao.drreports.printrequest;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.io.Serializable;

/**
 *
 * @author prospecthills
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "class"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = QueryPrintRequest.class, name = "queryPrintRequest")
})
public class PrintRequest implements Serializable {

    private static final long serialVersionUID = -4033959597990160238L;
    // like pdf, csv etc
    private String printFormat;
    // this can be used to put the texton the reports like report description or user defined messages
    private String infoText;
    private String customerName;
    private Long customerId;
    private String agentId;
    private Long maxRows;
    private String timeZone;
    private boolean isDayLightTime;
    private boolean isRemoveChart;
    private boolean showEventType;

    public Long getMaxRows() {
        return maxRows;
    }

    public void setMaxRows(Long maxRows) {
        this.maxRows = maxRows;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public String getInfoText() {
        return infoText;
    }

    public void setInfoText(String infoText) {
        this.infoText = infoText;
    }

    public String getPrintFormat() {
        return printFormat;
    }

    public void setPrintFormat(String printFormat) {
        this.printFormat = printFormat;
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

    public String getTimeZone() {
        return timeZone;
    }

    public void setTimeZone(String timeZone) {
        this.timeZone = timeZone;
    }

    public boolean getIsDayLightTime() {
        return isDayLightTime;
    }

    public void setIsDayLightTime(boolean isDayLightTime) {
        this.isDayLightTime = isDayLightTime;
    }

    public boolean getIsRemoveChart() {
        return isRemoveChart;
    }

    public void setIsRemoveChart(boolean isRemoveChart) {
        this.isRemoveChart = isRemoveChart;
    }


    public boolean isShowEventType() {
        return showEventType;
    }

    public void setShowEventType(boolean showEventType) {
        this.showEventType = showEventType;
    }
    
}
