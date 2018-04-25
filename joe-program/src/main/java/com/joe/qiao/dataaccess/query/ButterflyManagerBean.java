package com.joe.qiao.dataaccess.query;

import com.joe.qiao.dataaccess.DataAccessHelper;
import com.joe.qiao.dataaccess.EntityObjectManagerBean;
import com.joe.qiao.dataaccess.database.QueryCriteria;
import com.joe.qiao.dataaccess.database.SecureQueryExecutor;
import com.joe.qiao.dataaccess.database.SecureQueryExecutorPOJO;
import com.joe.qiao.dataaccess.search.ComparisonOperator;
import com.joe.qiao.dataaccess.search.Criteria;
import com.joe.qiao.dataaccess.search.SimpleCondition;
import com.joe.qiao.model.entity.Butterfly;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

/**
 * @author Joe Qiao
 * @Date 20/04/2018.
 */
public class ButterflyManagerBean extends EntityObjectManagerBean implements ButterflyManager{
    @Override
    public Butterfly saveOrUpdate(Butterfly butterfly) {
        return getQueryExecutor().saveOrUpdate(butterfly);
    }
    
    @Override
    public Butterfly remove(Long butterflyId) {
        return getQueryExecutor().remove(Butterfly.class,butterflyId);
    }

    @Override
    public List<Butterfly> findByName(String name) {
        if(StringUtils.isNotEmpty(name)){
            Criteria criteria = new SimpleCondition("name", ComparisonOperator.EQ,name);
            QueryCriteria qCriteria= DataAccessHelper.toQueryCriteria(criteria, null);
            List<Butterfly> result = getQueryExecutor().retrieveDataList(Butterfly.class,qCriteria);
            return result;
        }
        return null;
    }


    @Override
    protected Class getEntityClass() {
        return Butterfly.class;
    }

    protected SecureQueryExecutor getQueryExecutor() {
        return new SecureQueryExecutorPOJO();
    }
    
}
