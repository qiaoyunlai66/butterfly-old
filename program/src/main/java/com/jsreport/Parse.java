package com.jsreport;

import com.framework.logging.PhLogger;
import com.jsreport.bean.*;
import com.framework.logging.bean.LogMessage;
import commons.json.JSONHelper;
import org.apache.commons.collections.CollectionUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/18
 */
public class Parse {
    private final static PhLogger logger = PhLogger.getLogger(Parse.class);

    public String doParse(String reportDefinition){

        try {
            List<RequestBean> requestBeanList = new ArrayList<>();

            List<ReportDefinition> definList = new ArrayList<>();

            Map<Long, List<ReportDefinition>> definitionMap = new HashMap<>();
            definList = JSONHelper.fromJsonForObjList(reportDefinition, ReportDefinition.class);
            if (CollectionUtils.isNotEmpty(definList)) {
                for (ReportDefinition rptDefine : definList) {
                    List<ReportDefinition> rptDefList = definitionMap.get(rptDefine.getReportId());
                    if (rptDefList == null) {
                        rptDefList = new ArrayList<>();
                        definitionMap.put(rptDefine.getReportId(), rptDefList);
                    }
                    rptDefList.add(rptDefine);
                }
            }

            if (definitionMap != null && CollectionUtils.isNotEmpty(definitionMap.keySet())) {
                for (Long reportId : definitionMap.keySet()) {
                    List<ReportDefinition> definitionList = definitionMap.get(reportId);
                    RequestBean requestBean = new RequestBean();
                    List<ChartRequest> chartRequestList = new ArrayList<>();
                    requestBean.setChartRequestList(chartRequestList);
                    requestBean.setReportId(reportId);
                    requestBeanList.add(requestBean);

                    for (ReportDefinition definition : definitionList) {
                        requestBean.setMaxRows(definition.getMaxRows());
                        requestBean.setCustomerName(definition.getCustomerName());
                        requestBean.setCustomerId(definition.getCustomerId());
                        requestBean.setShowEventType(definition.isShowEventType());
                        List<JSTable> jsTableList = new ArrayList<>();
                        requestBean.setJsTableList(jsTableList);
                        if (ReportDefinition.Type.TABLE.equals(definition.getType())) {
                            JSTable jsTable = new JSTable();
                            String tableUUid = definition.getUid();
                            jsTable.setTableUuid(tableUUid);
                            jsTable.setSize(definition.getReportLines());
                            jsTableList.add(jsTable);
                        } else if (ReportDefinition.Type.CHART.equals(definition.getType())) {
                            ChartRequest chartRequest = new ChartRequest();
                            chartRequest.setFontSize(9);
                            chartRequest.setSize(new Size(500, 240));
                            chartRequest.setType(definition.getReportFormat());
                            chartRequest.setChartId(definition.getUid());
                            requestBean.getChartRequestList().add(chartRequest);
                        }
                    }
                }
            }

            return JSONHelper.toJsonJackSonWithPrettyPrint(requestBeanList);

        }catch (Exception e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }
        return null;

    }

}
