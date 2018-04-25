/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.joe.qiao.dataaccess.search;

import org.apache.commons.lang.StringUtils;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 */
public class BetweenCondition extends Criteria implements java.io.Serializable {
    private static final long serialVersionUID = 8594016412709289146L;
    private String fieldName;
    private Object value1;
    private Object value2;

    public BetweenCondition(String fieldName, Object value1, Object value2) {
        this.fieldName = fieldName;
        this.value1 = value1;
        this.value2 = value2;
    }

    public String getFieldName() {
        return fieldName;
    }

    public Object getValue1() {
        return value1;
    }

    public Object getValue2() {
        return value2;
    }

    public String toQueryString(String entityName) {
        return (StringUtils.isEmpty(entityName) ? "" : entityName + ".") + fieldName + " BETWEEN " + value1 + " AND " + value2;
    }
}
