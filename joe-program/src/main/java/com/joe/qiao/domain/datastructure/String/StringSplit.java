package com.joe.qiao.domain.datastructure.String;

import org.apache.commons.lang.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Joe Qiao
 * @Date 02/13/2019.
 */
public class StringSplit {
    public static void main(String[] args) {
        new StringSplit().testSplit();
    }

    private void testSplit() {
        List<String> lists = new ArrayList<>();
        lists.add("qiao");
        lists.add("yun");
        lists.add("lai");
        System.out.println(StringUtils.join(lists,","));
    }
}
