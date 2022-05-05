package com.joe.qiao.domain.bean;

import com.domain.bean.RawBean;
import commons.json.JSONHelper;
import junit.framework.TestCase;

public class RawBeanTest extends TestCase {

    public void testSerializeRawValue(){

        RawBean bean = new RawBean("My bean", "{\"attr\":false}");

        try {
            String result = JSONHelper.toJackjson(bean);
            System.out.println(result);
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    public void testDeserializeRawValue(){

        String rawBean = "{\"name\":\"My bean\",\"json\":{\"attr\":false}}";

        try {
            RawBean result = JSONHelper.fromJsonJackSon(rawBean,RawBean.class);
            System.out.println("ok");
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

}