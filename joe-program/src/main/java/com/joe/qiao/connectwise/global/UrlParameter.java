package com.joe.qiao.connectwise.global;

import com.joe.qiao.connectwise.bean.CWRestOperator;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Joe Qiao on 03/01/2018.
 */
public class UrlParameter {
    private List<NameValuePair> parms;
    private String condition;
    public final static String CONDITIONS = "conditions";
    public final static String ORDER_BY = "orderBy";

    public void addParm(String key, String value){
        BasicNameValuePair basicNameValuePair = new BasicNameValuePair(key,value);
        if(parms == null){
            parms = new ArrayList<>();
        }
        parms.add(basicNameValuePair);
    }

    public void setOrderBy(String key){
        addParm(ORDER_BY,key);
    }

    /**
     * 
     * @param key
     * @param value
     * @param isTextValue
     * @param operator
     * Sample: conditions=iPAddress='10.30.30.143'+and+company/identifier='YourCompany'
     */
    public void addParamInConditions(String key, String value, boolean isTextValue, CWRestOperator operator){
        if(parms == null){
            parms = new ArrayList<>();
        }
        if(isTextValue){
            value = "'"+value+"'";
        }
        if(operator ==null){
            operator = CWRestOperator.AND;
        }
        if(condition == null){
            condition = key + "=" +value;
        }else{
            condition = condition + operator.getValue()+key +"="+value;
        }
    }
    
    public List<NameValuePair> buildParams(){
        BasicNameValuePair basicNameValuePair = null;
        if(condition!=null){
            basicNameValuePair =new BasicNameValuePair(CONDITIONS,condition);
        }
        if(parms == null){
            parms = new ArrayList<>();
        }
        if(basicNameValuePair!=null) {
            parms.add(basicNameValuePair);
        }
        return parms;
    }
}
