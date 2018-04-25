package com.joe.qiao.dataaccess.search;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 */
public class InQueryResultCondition extends Criteria {

	private String fieldName;
	
	private String queryString;
	
	public InQueryResultCondition() {
		
	}
	
	public InQueryResultCondition(String fieldName, String queryString) {
		this.fieldName = fieldName;
		this.queryString = queryString;
	}
	
	public String getFieldName() {
		return fieldName;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	public String getQueryString() {
		return queryString;
	}

	public void setQueryString(String queryString) {
		this.queryString = queryString;
	}

	@Override
	public String toQueryString(String entityName) {
		return (entityName == null ? "" : entityName + ".") + fieldName + " IN (" + queryString + ")";
	}

}
