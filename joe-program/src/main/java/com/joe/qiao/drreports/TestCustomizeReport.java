package com.joe.qiao.drreports;

import com.joe.qiao.domain.json.JSONHelper;
import com.joe.qiao.domain.logging.ButterflyLogger;
import com.joe.qiao.drreports.bean.CustomizeReport;
import com.joe.qiao.drreports.bean.CustomizeReportRequest;
import com.joe.qiao.drreports.bean.ItemType;
import com.joe.qiao.drreports.core.PlaceHolder;
import com.joe.qiao.drreports.placeholder.ReportPlaceHolder;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 21/05/2018.
 */
public class TestCustomizeReport {
    ButterflyLogger logger = ButterflyLogger.getLogger(TestCustomizeReport.class);

    public static void main(String[] args) {
        TestCustomizeReport testTestCustomizeReport = new TestCustomizeReport();
        testTestCustomizeReport.test();
    }

    void test() {
        CustomizeReport customizeReport = new CustomizeReport();
        customizeReport.setItemId(222l);
        customizeReport.setItemType(ItemType.GROUP);
        customizeReport.setGroupId(4678l);
        List<PlaceHolder> placeHolderList = new ArrayList<>();
        placeHolderList.add(new ReportPlaceHolder("12344"));
        CustomizeReportRequest customizeReportRequest = new CustomizeReportRequest(customizeReport,placeHolderList);
        String json = "";
        try {
            json = JSONHelper.toJsonJackSon(customizeReportRequest);
            CustomizeReportRequest cr = JSONHelper.fromJsonJackSon(json,CustomizeReportRequest.class);
            logger.info(JSONHelper.toJsonJackSonWithPrettyPrint(cr));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
