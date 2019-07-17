package com.joe.qiao.domain.datastructure.String;

import org.apache.commons.lang.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author Joe Qiao
 * @Date 02/13/2019.
 */
public class StringSplit {
    public static void main(String[] args) {
        StringSplit stringSplit = new StringSplit();
        new StringSplit().testSplit();
        //stringSplit.testSplit2();
    }

    private void testSplit2() {
        String s = "Issue Type,_,Σ Original Estimate";
        String[] list = s.split(",_,");
        List<String> stringList = new ArrayList<>(Arrays.asList(list));
        stringList.add("test");
        for(String s1:stringList){
            System.out.println();
        }
    }

    private void testSplit() {
        List<String> lists = new ArrayList<>();
        lists.add("qiao");
//        lists.add("yun");
//        lists.add("Σ lai");
        System.out.println(StringUtils.join(lists,","));
    }
}
