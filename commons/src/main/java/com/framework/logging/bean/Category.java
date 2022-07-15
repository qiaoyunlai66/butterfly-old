package com.framework.logging.bean;

import org.apache.log4j.Appender;
import org.apache.log4j.Level;
import org.apache.log4j.helpers.AppenderAttachableImpl;

import java.util.ArrayList;
import java.util.List;

public class Category {
    String key;
    List<Appender> appenderList;
    Level level;

    public Category(String key, List<Appender> appenderList, Level level) {

        this.key = key;
        this.appenderList = appenderList;
        this.level = level;
    }

    public Category() {

    }

    public void addAppender(Appender newAppender) {
        if(appenderList == null) {
            appenderList = new ArrayList<>();
        }
        appenderList.add(newAppender);
    }

    public String getKey() {
        return key;
    }

    public Category setKey(String key) {
        this.key = key;
        return this;
    }

    public List<Appender> getAppenderList() {
        return appenderList;
    }

    public void setAppenderList(List<Appender> appenderList) {
        this.appenderList = appenderList;
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }
}
