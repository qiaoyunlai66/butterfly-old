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
public class SimpleCondition extends Criteria implements java.io.Serializable {
    private static final long serialVersionUID = 5654943308336877023L;
    private String fieldName;
    private ComparisonOperator operator;
    private Object value;
    private Boolean caseSensitive;
    private Boolean isTextValue = false;
    
    public SimpleCondition() {
        this(null, null, null);
    }

    public SimpleCondition(String fieldName, ComparisonOperator operator, Object value) {
        this(fieldName, operator, value, null);
    }

    public SimpleCondition(String fieldName, ComparisonOperator operator, Object value, Boolean caseSensitive) {
        this.fieldName = fieldName;
        this.operator = operator;
        this.value = value;
        this.caseSensitive = caseSensitive;
        isTextValue = false;
    }
    
    public SimpleCondition(String fieldName, ComparisonOperator operator, Object value,Boolean isTextValue, Boolean caseSensitive) {
        this.fieldName = fieldName;
        this.operator = operator;
        this.value = value;
        this.caseSensitive = caseSensitive;
        this.isTextValue = isTextValue;
    }

    /**
     * 
     * @return true if case sensitive; false if insensitive; null if not applicable
     */
    public Boolean isCaseSensitive() {
        return caseSensitive;
    }

    /**
     * set if the field case sensitive
     * @param caseSensitive true if case sensitive; false if insensitive; null if not applicable
     */
    public void setCaseSensitive(Boolean caseSensitive) {
        this.caseSensitive = caseSensitive;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public ComparisonOperator getOperator() {
        return operator;
    }

    public void setOperator(ComparisonOperator operator) {
        this.operator = operator;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final SimpleCondition other = (SimpleCondition) obj;
        if (this.fieldName != other.fieldName && (this.fieldName == null || !this.fieldName.equals(other.fieldName))) {
            return false;
        }
        if (this.operator != other.operator) {
            return false;
        }
        if (this.value != other.value && (this.value == null || !this.value.equals(other.value))) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 67 * hash + (this.fieldName != null ? this.fieldName.hashCode() : 0);
        hash = 67 * hash + (this.operator != null ? this.operator.hashCode() : 0);
        hash = 67 * hash + (this.value != null ? this.value.hashCode() : 0);
        return hash;
    }

    public String toQueryString(String entityName) {
        if (caseSensitive == null || caseSensitive) {
        	if (operator == ComparisonOperator.LIKE || operator == ComparisonOperator.NOTLIKE)
        	{
        		return (StringUtils.isEmpty(entityName) ? "" : entityName + ".") + fieldName + " " +  operator.getValue() + " '" + String.valueOf(value) + "'";
        	}
        	if (isTextValue)
        	{
        	    return (StringUtils.isEmpty(entityName) ? "" : entityName + ".") + fieldName + " " +  operator.getValue() + " '" + value + "'";
        	}
            return (StringUtils.isEmpty(entityName) ? "" : entityName + ".") + fieldName + " " +  operator.getValue() + " " + value;
        } else {
            return "lower(" + (StringUtils.isEmpty(entityName) ? "" : entityName + ".") + fieldName + ") " +  operator.getValue() + " '" + String.valueOf(value).toLowerCase()+"'";
        }
    }
    
    
}
