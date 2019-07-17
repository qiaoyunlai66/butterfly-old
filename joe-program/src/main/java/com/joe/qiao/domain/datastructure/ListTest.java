package com.joe.qiao.domain.datastructure;

import org.apache.commons.lang.StringUtils;

import java.util.HashSet;
import java.util.Set;

/**
 * Created by Joe Qiao on 05/01/2018.
 */
public class ListTest {
    public static void main(String[] args) {
        new ListTest().test1();
        String[] s = {};
        System.out.println(s.length);
        System.out.println(1<<4);
    }

    private void test1() {
        Set<String> set1 = new HashSet<>();
        Set<String> set2 = new HashSet<>();
        Set<String> set3 = new HashSet<>();
        set1.add("a");
        set1.add("qiao");
        set1.add("yun");
        set2.add("b");
        set2.add("qiao");
        set2.add("c");
        set1.addAll(set2);
        for(String s:set1){
            System.out.println("sit1 : "+s);
        }
        for(String s2:set2){
            System.out.println("sit12 : "+s2);
        }
        System.out.println("con = " + StringUtils.join(set3,","));
    }
}
