/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.joe.qiao.dataaccess.search;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 */
public enum ComparisonOperator {
    LT("<"), LE("<="), GT(">"), GE(">="), EQ("="), LIKE("like"), IN("in"), NE("<>"), NOTLIKE("NOT LIKE");
    
    private ComparisonOperator(String value) {
        this.value = value;
    }

    private String value;

    public String getValue() {
        return value;
    }
    
    @Override
    public String toString() {
        return value;
    }
}
