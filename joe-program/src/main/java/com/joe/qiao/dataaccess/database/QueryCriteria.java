/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.joe.qiao.dataaccess.database;

import com.joe.qiao.domain.commons.Pair;

import java.util.List;

/**
 *
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 */
public class QueryCriteria implements java.io.Serializable {
    private static final long serialVersionUID = 1057188231302182435L;

    public static final String INNER_JOIN = "inner join";
    public static final String LEFT_JOIN = "left outer join";

    /**
     * sql after where
     */
    private String filterString;
    private Object[] filterParams;
    private Integer start;
    /**
     * will not set if size==null or size<=0
     */
    private Integer size;
    /**
     *  sql 语句数据表的名字后面跟的名字 
     */
    private String primaryEntityName;
    private Pair<Class, String>[] joinEntities;
    private Pair<String, String>[] fetchJoinEntities;
    private Pair<String, String>[] genericJoinEntities;
    private String select;
    private Long custId;
    /**
     * group by groupBy
     */
    private String groupBy;
    /**
     * order by sortString
     */
    private String sortString;
    private boolean ownObjectOnly;

    public QueryCriteria() {
    }

    public QueryCriteria(String filterString, Object[] filterParams, String sortString, Integer start, Integer size) {
        this.filterString = filterString;
        this.filterParams = filterParams;
        this.sortString = sortString;
        this.start = start;
        this.size = size;
    }

    public QueryCriteria(Integer start, Integer size) {
        this.start = start;
        this.size = size;
    }

    public QueryCriteria(String filterString, Object ... filterParams) {
        this.filterString = filterString;
        this.filterParams = filterParams;
    }

    public Pair<Class, String>[] getJoinEntities() {
        return joinEntities;
    }

    public QueryCriteria setJoinEntities(Pair<Class, String> ... joinEntities) {
        this.joinEntities = joinEntities;
        return this;
    }

    public String getPrimaryEntityName() {
        return primaryEntityName;
    }

    public QueryCriteria setPrimaryEntityName(String primaryEntityName) {
        this.primaryEntityName = primaryEntityName;
        return this;
    }

    public String getSelect() {
        return select;
    }

    public QueryCriteria setSelect(String select) {
        this.select = select;
        return this;
    }

    public QueryCriteria setFilterClause(String filterStr) {
        this.filterString = filterStr;
        return this;
    }
    
    public QueryCriteria setSortFields(String sortStr) {
        this.sortString = sortStr;
        return this;
    }
    
    public QueryCriteria setFilterParams(Object ... params) {
        this.filterParams = params;
        return this;
    }

    public QueryCriteria setFilterParamList(List params) {
        if (params == null) this.filterParams = null;
        else this.filterParams = params.toArray();
        return this;
    }

    public QueryCriteria setFirstResult(Integer start) {
        this.start = start;
        return this;
    }
    
    public QueryCriteria setMaxResults(Integer size) {
        this.size = size;
        return this;
    }

    public Object[] getFilterParams() {
        return filterParams;
    }

    public String getFilterClause() {
        return filterString;
    }

    public Integer getMaxResults() {
        return size;
    }

    public String getSortFields() {
        return sortString;
    }

    public Integer getFirstResult() {
        return start;
    }

    public Long getCustId() {
        return custId;
    }

    public QueryCriteria setCustId(Long custId) {
        this.custId = custId;
        return this;
    }

    public String getGroupBy() {
        return groupBy;
    }

    public QueryCriteria setGroupBy(String groupBy) {
        this.groupBy = groupBy;
        return this;
    }

    public boolean isOwnObjectOnly() {
        return ownObjectOnly;
    }

    public QueryCriteria setOwnObjectOnly(boolean ownedOnly) {
        this.ownObjectOnly = ownedOnly;
        return this;
    }

    public Pair<String, String>[] getFetchJoinEntities() {
        return fetchJoinEntities;
    }

    public QueryCriteria setFetchJoinEntities(Pair<String, String> ... fetchJoinEntities) {
        this.fetchJoinEntities = fetchJoinEntities;
        return this;
    }

     public Pair<String, String>[] getGenericJoinEntities() {
        return genericJoinEntities;
    }

    public QueryCriteria setGenericJoinEntities(Pair<String, String> ... genericJoinEntities) {
        this.genericJoinEntities = genericJoinEntities;
        return this;
    }
}
