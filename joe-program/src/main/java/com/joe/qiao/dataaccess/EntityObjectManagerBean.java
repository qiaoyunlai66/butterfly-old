package com.joe.qiao.dataaccess;

import com.joe.qiao.dataaccess.database.QueryCriteria;
import com.joe.qiao.dataaccess.database.SecureQueryExecutor;
import com.joe.qiao.dataaccess.database.SecureQueryExecutorPOJO;
import com.joe.qiao.dataaccess.search.Orderby;
import com.joe.qiao.model.EntityObject;

import javax.persistence.criteria.CriteriaBuilder;
import java.util.List;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 */
public abstract class EntityObjectManagerBean<T extends EntityObject> implements EntityObjectManager<T>{
    
    @Override
    public List<T> retrieve(Integer start, Integer size, Orderby[] orderbys) {
        SecureQueryExecutor sqe = getQueryExecutor();
        QueryCriteria qc = DataAccessHelper.createQueryCriteria(null, orderbys, start, size, null);
        List<T> list = sqe.retrieveDataList(getEntityClass(), qc);
        postRetrieveProcess(list);
        return list;
    }

    protected void postRetrieveProcess(List<T> list) {
    }
    
    protected abstract Class getEntityClass();

    protected SecureQueryExecutor getQueryExecutor() {
        return new SecureQueryExecutorPOJO();
    }

}
