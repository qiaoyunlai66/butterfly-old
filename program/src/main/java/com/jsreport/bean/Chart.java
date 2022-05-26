package com.jsreport.bean;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 21/05/2018.
 * H5 new chart
 */
public enum Chart {
    TREND_AREA("Trend Area"),TREND_LINE("Trend Line"),TREND_BAR("Trend Bar"),DONUT("Donut"),
    AGGREGATION_BAR("Aggregation Bar"),LEGEND("Legend"),TABLE("Table");
    private String name;

    public String getName() {
        return name;
    }

    Chart(String name){
        this.name = name;
    }
}
