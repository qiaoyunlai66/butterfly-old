package com.dataaccess.query;

import com.dataaccess.DataAccessHelper;
import com.dataaccess.EntityObjectManagerBean;
import com.dataaccess.database.QueryCriteria;
import com.dataaccess.database.SecureQueryExecutor;
import com.dataaccess.database.SecureQueryExecutorPOJO;
import com.dataaccess.search.ComparisonOperator;
import com.dataaccess.search.Criteria;
import com.dataaccess.search.SimpleCondition;
import com.model.entity.Butterfly;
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
