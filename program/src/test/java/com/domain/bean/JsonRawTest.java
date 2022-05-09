package com.domain.bean;

import commons.json.JSONHelper;
import junit.framework.TestCase;

public class JsonRawTest extends TestCase {

    public void testSerializeRawValue(){

        JsonRaw bean = new JsonRaw("My bean", "{\"attr\":false}");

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
            JsonRaw result = JSONHelper.fromJsonJackSon(rawBean, JsonRaw.class);
            System.out.println("ok");
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

}