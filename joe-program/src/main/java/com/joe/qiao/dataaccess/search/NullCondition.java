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
public class NullCondition extends Criteria implements java.io.Serializable {
    private static final long serialVersionUID = -6006063129629164802L;
    private String fieldName;
    private boolean isNull;

    public NullCondition(String fieldName, boolean isNull) {
        this.fieldName = fieldName;
        this.isNull = isNull;
    }
    
    public String toQueryString(String entityName) {
        if (isNull) {
            return (StringUtils.isEmpty(entityName) ? "" : entityName + ".") + fieldName + " IS NULL";
        } else {
            return (StringUtils.isEmpty(entityName) ? "" : entityName + ".") + fieldName + " IS NOT NULL";
        }
    }

    public String getFieldName() {
        return fieldName;
    }
}
