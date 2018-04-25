/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.joe.qiao.dataaccess.search;

import org.apache.commons.lang.StringUtils;

import java.io.Serializable;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 */
public class UnaryCondition extends Criteria implements Serializable {
    private static final long serialVersionUID = -7163275846973845116L;

    private String operator;
    private String field;

    public UnaryCondition() {
    }

    public UnaryCondition(String operator, String field) {
        this.operator = operator;
        this.field = field;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String toQueryString(String entityName) {
        return operator + " " + (StringUtils.isEmpty(entityName) ? "" : entityName + ".") + field;
    }

}
