package com.joe.qiao.domain.datastructure.String;


import com.joe.qiao.domain.fileparser.FileWriterHelper;
import com.joe.qiao.domain.json.JSONHelper;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang.StringUtils;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 21/04/2018.
 */
public class StringTest {
    public static void main(String[] args) {
        System.out.println("test".indexOf("tet"));
        String s = "test\ntest2\n test3";
        String[] t = s.split("\n");
        for(String t1:t){
            System.out.println(t1);
        }
        //testS();
       // test3();
       // test4();
        //test5();
        //test6();
        test7();
       // String s = "<svg version=\"1.1\" xmlns=\"http://www.w3.org/2000/svg\" xmlns:xlink=\"http://www.w3.org/1999/xlink\"  width=\"500\" height=\"200\" class=\"bar-chart\"><g transform=\"translate(149, 5 )\" class=\"axis\" fill=\"none\" font-size=\"10\" font-family=\"sans-serif\" text-anchor=\"end\"><path class=\"domain\" stroke=\"#333\" d=\"M-6,0.5H0.5V175.5H-6\"></path><g class=\"tick\" opacity=\"1\" transform=\"translate(0,0.5)\"><line stroke=\"#333\" x2=\"-6\"></line><text fill=\"#333\" x=\"-9\" dy=\"0.32em\" font-size=\"9px\"></text></g><g class=\"tick\" opacity=\"1\" transform=\"translate(0,175.5)\"><line stroke=\"#333\" x2=\"-6\"></line><text fill=\"#333\" x=\"-9\" dy=\"0.32em\" font-size=\"9px\"></text></g></g><g transform=\"translate(149,180)\" class=\"axis\" fill=\"none\" font-size=\"10\" font-family=\"sans-serif\" text-anchor=\"middle\"><path class=\"domain\" stroke=\"#333\" d=\"M0.5,6V0.5H331.5V6\"></path><g class=\"tick\" opacity=\"1\" transform=\"translate(0.5,0)\"><line stroke=\"#333\" y2=\"6\"></line><text fill=\"#333\" y=\"9\" dy=\"0.71em\" font-size=\"9px\">0%</text></g><g class=\"tick\" opacity=\"1\" transform=\"translate(66.7,0)\"><line stroke=\"#333\" y2=\"6\"></line><text fill=\"#333\" y=\"9\" dy=\"0.71em\" font-size=\"9px\">20%</text></g><g class=\"tick\" opacity=\"1\" transform=\"translate(132.9,0)\"><line stroke=\"#333\" y2=\"6\"></line><text fill=\"#333\" y=\"9\" dy=\"0.71em\" font-size=\"9px\">40%</text></g><g class=\"tick\" opacity=\"1\" transform=\"translate(199.1,0)\"><line stroke=\"#333\" y2=\"6\"></line><text fill=\"#333\" y=\"9\" dy=\"0.71em\" font-size=\"9px\">60%</text></g><g class=\"tick\" opacity=\"1\" transform=\"translate(265.3,0)\"><line stroke=\"#333\" y2=\"6\"></line><text fill=\"#333\" y=\"9\" dy=\"0.71em\" font-size=\"9px\">80%</text></g><g class=\"tick\" opacity=\"1\" transform=\"translate(331.5,0)\"><line stroke=\"#333\" y2=\"6\"></line><text fill=\"#333\" y=\"9\" dy=\"0.71em\" font-size=\"9px\">100%</text></g></g><g class=\"bar-container category_0\"><rect x=\"150\" height=\"40.75\" y=\"5\" width=\"95\" fill=\"#6eafd4\"></rect><text class=\"bar-chart-label\" x=\"160\" y=\"30.375\">29%</text></g><g class=\"bar-container category_1\"><rect x=\"150\" height=\"40.75\" y=\"49\" width=\"46\" fill=\"#fb8d46\"></rect><text class=\"bar-chart-label\" x=\"160\" y=\"74.375\">14%</text></g><g class=\"bar-container category_2\"><rect x=\"150\" height=\"40.75\" y=\"93\" width=\"5\" fill=\"#77c379\"></rect><text class=\"bar-chart-label\" x=\"160\" y=\"118.375\">1%</text></g><g class=\"bar-container category_3\"><rect x=\"150\" height=\"40.75\" y=\"136\" width=\"4\" fill=\"#bc9d42\"></rect><text class=\"bar-chart-label\" x=\"160\" y=\"161.375\">1%</text></g><g class=\"name-container\"><text class=\"name-label ao-noselect\" x=\"126\" y=\"30.375\">NFS</text></g><g class=\"name-container\"><text class=\"name-label ao-noselect\" x=\"0\" y=\"74.125\">sjc-r1-fw01.accelops.net</text></g><g class=\"name-container\"><text class=\"name-label ao-noselect\" x=\"42\" y=\"117.875\">HOST-172.30.56.77</text></g><g class=\"name-container\"><text class=\"name-label ao-noselect\" x=\"54\" y=\"161.625\">FAP320C-default</text></g></svg>";
//        try {
//            FileWriterHelper.writeToPath("/Users/qiaoyunlai/stackoverflow/project/butterfly/resources/material/customize-report/svgjson/template-file/svg.xml",s);
//        } catch (URISyntaxException e) {
//            e.printStackTrace();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
    }

    private static void test7() {

        String[] newS = new String[]{"qiao","yun",null};
        for(String s : newS){
            if(s==null)
            System.out.println(s);
        }
    }

    private static void test6() {

        String queryXml = "<SingleEvtConstr>abcdefg</SingleEvtConstr>";

        int conStart = queryXml.indexOf("<SingleEvtConstr>");

        int conEnd = queryXml.indexOf("</SingleEvtConstr>");
        if(conStart>=0 && conEnd>0) {

            String conStr = queryXml.substring(conStart + 17, conEnd);

            System.out.println(conStr);
        }

    }

    private static void test5() {

        String name = "testpngrrPNGr.PNG";

        System.out.println(FilenameUtils.removeExtension(name));

        name = FilenameUtils.removeExtension(name)+ "." + FilenameUtils.getExtension(name).toLowerCase();

        System.out.println(name);

    }

    private static void test4() {
        try {
            System.out.println(JSONHelper.toJsonJackSon(Boolean.TRUE));
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private static void test3() {
        String ch = "abc|_|efg";
        String a[]=ch.split("\\|_\\|");
        for(String s : a){
            System.out.println(s);
        }
        System.out.println(StringUtils.join(a,"|||"));
        //System.out.println(Long.valueOf("1560907937478"));
    }

    private static void testS() {
        String s ="qiAo yun lai";
        String s1 = s.toLowerCase();
        String s2 = s.toLowerCase().replace("qiao","").trim();
        System.out.println(s + s1+" -"+s2);
    }

}
