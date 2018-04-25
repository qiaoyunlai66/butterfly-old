/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.joe.qiao.dataaccess.search;

import com.joe.qiao.domain.commons.Pair;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 */
public abstract class Criteria {
    private Pair<String, String> fetchJoin;

    public Pair<String, String> getFetchJoin() {
        return fetchJoin;
    }

    public void setFetchJoin(Pair<String, String> fetchJoin) {
        this.fetchJoin = fetchJoin;
    }

    
    abstract public String toQueryString(String entityName);
}
