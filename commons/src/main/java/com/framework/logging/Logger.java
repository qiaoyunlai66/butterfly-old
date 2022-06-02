package com.framework.logging;


import org.apache.log4j.LogManager;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/30
 */
public class Logger extends org.apache.log4j.Logger {


    protected Logger(String name) {
        super(name);
    }

//    static public Logger getLogger(String name) {
//        return  LogManager.getLogger(name);
//    }
//
//    static
//    public Logger getLogger(Class clazz) {
//        return  LogManager.getLogger(clazz.getName());
//    }

}
