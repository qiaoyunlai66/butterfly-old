package com.joe.qiao.domain.datastructure;

import com.joe.qiao.domain.fileparser.FileReaderHelper;
import com.joe.qiao.domain.json.JSONHelper;
import com.joe.qiao.drreports.printrequest.Test;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.util.*;

public class TestJJ {
    public static void main(String[] args) {
        try {
           // new TestJJ().test1();
            new TestJJ().test2();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void test2() {

        List<String> list = new ArrayList<String>();
        String a = "a";
        String b = "b";
        String c = "c";
        String d = "d";

        list.add(a);
        list.add(b);
        list.add(c);

        List<String> sublist = list.subList(0, 2);
        //list.add( d);
        System.out.println("2b: " + sublist.isEmpty());

    }

    private void test1() throws Exception {

        JSONObject jsonObject1 = new JSONObject(FileReaderHelper.parseFile("/Users/qiaoyunlai/Project/FSIEM/phoenix/data-definition/customizeReports/jsreport/jsreport_bundle_pci_design.json"));
        JSONArray jsonArray = new JSONArray();
        parse(jsonObject1,jsonArray);
        System.out.println(jsonArray.toString());
    }
    private void parse(JSONObject jsonObject1, JSONArray jsonArray) {

        for(String key:jsonObject1.keySet()){
            Object obj = jsonObject1.get(key);

            if(key.equals("reportId")){
                jsonArray.put(jsonObject1);
            }

            if(obj==null)continue;

            String o = obj.toString();
            if(o.trim().startsWith("{")){
                parse(new JSONObject(o),jsonArray);
            }else if(o.trim().startsWith("[")){
                Iterator it= (new JSONArray(o)).iterator();
                while (it.hasNext()){
                    parse((JSONObject) it.next(),jsonArray);
                }
            }

        }

    }

}
