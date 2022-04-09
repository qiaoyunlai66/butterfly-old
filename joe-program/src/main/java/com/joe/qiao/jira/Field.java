package com.joe.qiao.jira;

import javax.xml.validation.Schema;

/**
 * @author Joe Qiao
 * @Date 04/04/2019.
 */
public class Field {
    String key;
    String name;
    //Schema schema;
    boolean custom;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

//    public Schema getSchema() {
//        return schema;
//    }
//
//    public void setSchema(Schema schema) {
//        this.schema = schema;
//    }

    public boolean isCustom() {
        return custom;
    }

    public void setCustom(boolean custom) {
        this.custom = custom;
    }

}
