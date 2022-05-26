package com.jsreport.bean;


/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 21/05/2018.
 */
public class ChartRequest {
    private int columnIndex;
    private String columnName;
    private Chart type;
    private Integer fontSize;
    private Size size;
    private String chartId;

    public Chart getType() {
        return type;
    }

    public void setType(Chart type) {
        this.type = type;
    }

    public Integer getFontSize() {
        return fontSize;
    }

    public void setFontSize(Integer fontSize) {
        this.fontSize = fontSize;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public int getColumnIndex() {
        return columnIndex;
    }

    public void setColumnIndex(int columnIndex) {
        this.columnIndex = columnIndex;
    }

    public String getColumnName() {
        return columnName;
    }

    public void setColumnName(String columnName) {
        this.columnName = columnName;
    }

    public String getChartId() {
        return chartId;
    }

    public void setChartId(String chartId) {
        this.chartId = chartId;
    }
}
