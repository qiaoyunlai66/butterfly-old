/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.joe.qiao.dataaccess.search;

import org.apache.commons.lang.StringUtils;

import java.util.Collection;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 */
public class InCondition extends Criteria {
    private String fieldName;
    private Collection values;
    private boolean in;
    private boolean textValue;

    private boolean falseIfEmptyCollection;
    
    public InCondition() {
    	falseIfEmptyCollection = false;
    }

    /**
     * If the collection is empty, the returned value is empty.<br> 
     * In some conditions, it might cause the wrong result.<br>
     * 
     * @param field
     * @param values 
     * @param textValue if true, it indicates  the value of Collection is based on String, <br>
     */
    public InCondition(String field, Collection values, boolean textValue) {
        this.fieldName = field;
        this.values = values;
        this.textValue = textValue;
        this.in = true;
    }

    /**
     * 
     * If the collection is empty, the returned value is empty.<br> 
     * In some conditions, it might cause the wrong result.<br>
     * 
     * @param field
     * @param values
     * @param textValue if true, it indicates  the value of Collection is based on String, <br>
     * @param in if false, it indicates the field is not in the list
     */
    public InCondition(String field, Collection values, boolean textValue, boolean in) {
        this.fieldName = field;
        this.values = values;
        this.textValue = textValue;
        this.in = in;
    }

    /**
     * Return "false" if the collection is empty if falseIfEmptyCollection is set to TRUE
     * 
     * @param field
     * @param values
     * @param textValue
     * @param in
     * @param falseIfEmptyCollection
     */
    public InCondition(String field, Collection values, boolean textValue, boolean in,boolean falseIfEmptyCollection) {
        this.fieldName = field;
        this.values = values;
        this.textValue = textValue;
        this.in = in;
        this.falseIfEmptyCollection = falseIfEmptyCollection;
    }
    
    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public Collection getValues() {
        return values;
    }

    public void setValues(Collection values) {
        this.values = values;
    }

    public boolean isTextValue() {
        return textValue;
    }

    public void setTextValue(boolean textValue) {
        this.textValue = textValue;
    }

    public boolean isIn() {
        return in;
    }

    public void setIn(boolean in) {
        this.in = in;
    }

    public String toQueryString(String entityName) {
    	StringBuilder strList = new StringBuilder();
    	String singQuote="'";
    	String comma=",";
    	
    	
        if (textValue) {

            for (Object s : values) {
                if (strList.length() == 0) {
                    strList.append(singQuote).append(s).append(singQuote);
                } else {
                	strList.append(comma).append(singQuote).append(s).append(singQuote);
                }
            }
        } else {
            strList.append(StringUtils.join(values, comma));
        }

        //
        //
        if(strList.length() == 0 ){
        	
        	if (falseIfEmptyCollection)
        	{
        		return "false";
        	}
        	else
        	{
        		return "";
        	}
        }
        
        	

        if(in){


            return (StringUtils.isBlank(entityName)? "" : entityName.trim() + ".") + fieldName + " IN (" + strList.toString() + ")";
        } else{
            return (StringUtils.isBlank(entityName)? "" : entityName.trim() + ".") + fieldName + " NOT IN (" + strList.toString() + ")";
        }
    }

    public static void main(String[] args){
        Collection c = null;
        System.out.println(StringUtils.join(c, ','));
    }
}
