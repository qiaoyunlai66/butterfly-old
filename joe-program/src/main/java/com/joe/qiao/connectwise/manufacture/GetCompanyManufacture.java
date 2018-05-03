package com.joe.qiao.connectwise.manufacture;

import com.joe.qiao.connectwise.bean.Method;
import com.joe.qiao.connectwise.bean.CWBean;
import com.joe.qiao.connectwise.core.CwRestManufacture;
import com.joe.qiao.connectwise.dataintegrate.RestDataIntegratorManagement;
import com.joe.qiao.connectwise.global.CWRestHelper;
import com.joe.qiao.connectwise.global.UrlParameter;
import com.joe.qiao.domain.json.JSONHelper;
import com.joe.qiao.domain.logging.ButterflyLogger;
import com.joe.qiao.domain.logging.LogMessage;

import java.io.IOException;
import java.net.URISyntaxException;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 03/05/2018.
 */
public class GetCompanyManufacture implements CwRestManufacture{
    ButterflyLogger logger = ButterflyLogger.getLogger(GetCompanyManufacture.class);

    public static void main(String[] args) {
        GetCompanyManufacture testGetCompanyManufacture = new GetCompanyManufacture();
        testGetCompanyManufacture.test();
    }

    void test() {
        try {
            CWBean cwBean = CWRestHelper.getCWBean("/company/companies");
            UrlParameter urlParameter = new UrlParameter();
            urlParameter.addParm("orderby","id desc");
            urlParameter.addParm("pagesize","1");
//            RestParmeter restParmeter = new RestParmeter();
//            restParmeter.addParamInConditions("board/name", "joe_test1", true, CWRestOperator.AND );
            cwBean.setRestParmeter(urlParameter);
            RestDataIntegratorManagement restDataIntegratorManagement = new RestDataIntegratorManagement(cwBean, Method.GET);
            restDataIntegratorManagement.sendRequest();
            logger.info("\n"+"status="+restDataIntegratorManagement.getStatus()+"\n"+"result: "+JSONHelper.toJsonJackSonWithPrettyPrint(restDataIntegratorManagement.getResult()));
        } catch (Exception e) {
            logger.error(LogMessage.PH_APPSERVER_JOE_PROGRAM_GENERIC_ERROR,e);
        }
    }
}
