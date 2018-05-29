package com.joe.qiao.domain.datastructure;

import org.apache.commons.lang3.StringUtils;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 21/04/2018.
 */
public class StringTest {
    public static void main(String[] args) {
        int i = 0; 
        String colName = "test";
        String name = "test";
        if (1 == i || ((StringUtils.isNotEmpty(colName) && StringUtils.isNotEmpty(name)) ? colName.indexOf(name) >= 0 : false)) {
            System.out.println("true");
        }
    }
}
