package com.joe.qiao.dataaccess.database;

import com.joe.qiao.model.EntityObject;

import java.util.List;

/**
 * @author Joe Qiao
 * @Date 19/04/2018.
 */
public interface SecureQueryExecutor {
    <T extends EntityObject> T saveOrUpdate(T obj);
    
    <T extends EntityObject> T remove(Class<T> clazz, long id);

    <T extends EntityObject> List<T> retrieveDataList(Class<T> primaryClass, QueryCriteria criteria);

    <T extends EntityObject> List<T> retrieveDataList(Class<T> primaryClass, QueryCriteria criteria, boolean b);

    <T extends EntityObject> void remove(T eo);
}
