package com.connectwise.execute;

import com.connectwise.bean.CWBean;
import com.connectwise.bean.CWRestOperator;
import com.connectwise.bean.Method;
import com.connectwise.dataintegrate.RestDataIntegratorManagement;
import com.connectwise.global.CWRestHelper;
import com.connectwise.global.UrlParameter;

import java.net.URISyntaxException;

/**
 * @author Joe Qiao
 * @Date 15/01/2018.
 */
public class HttpGen {
    
    public static void main(String[] args) {
        new HttpGen().get();
    }
    public void get(){
        try {
            CWBean cwBean = CWRestHelper.getCWBean("/company/configurations");
            UrlParameter restParmeter = new UrlParameter();
            restParmeter.addParamInConditions("board/name", "joe_test1", true, CWRestOperator.AND );
            cwBean.setRestParmeter(restParmeter);
            RestDataIntegratorManagement restHttpExecute = new RestDataIntegratorManagement(cwBean, Method.GET);
            restHttpExecute.sendRequest();
            System.out.println("status="+restHttpExecute.getStatus()+"\n"+"result: "+restHttpExecute.getResult());
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
    }
    public void delete(){
        try {
            CWBean cwBean = CWRestHelper.getCWBean("/service/tickets/552");
           
            RestDataIntegratorManagement restHttpExecute = new RestDataIntegratorManagement(cwBean, Method.GET);
            restHttpExecute.sendRequest();
            System.out.println("status="+restHttpExecute.getStatus()+"\n"+"result: "+restHttpExecute.getResult());
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }  
    }
}
