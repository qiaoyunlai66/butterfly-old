package com.joe.qiao.domain.datastructure;

import org.apache.commons.lang.StringUtils;

import java.util.*;

/**
 * Created by Joe Qiao on 05/01/2018.
 */
public class ListTest {
    public static void main(String[] args) {
       // new ListTest().test1();
      //  new ListTest().test2();
       // new ListTest().test3();
        new ListTest().test4();
        String[] s = {};
        System.out.println(s.length);
        System.out.println(1<<4);
    }

    private void test4() {

        List<String> orderList = new ArrayList<>();
        orderList.add("a");
        orderList.add("b");
        orderList.add("c");
        orderList.add("E");
        orderList.add("D");
        orderList.add("-1");
        Map<String,String> map = new LinkedHashMap<>();
        for(String s : orderList){
            map.put(s,s);
        }
        for(String k:map.keySet()){

            System.out.println(map.get(k));

        }

    }

    private void test3() {

        Boolean ex=null;

        System.out.println(Boolean.TRUE.equals(ex));
    }

    private void test2() {
        Set<Long> tSet = new HashSet<>();
        tSet.add(1l);
        tSet.add(0l);
        tSet.add(3l);
        tSet.remove(1l);
        for(Long l:tSet){
            System.out.println("set v:" + l);
        }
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
