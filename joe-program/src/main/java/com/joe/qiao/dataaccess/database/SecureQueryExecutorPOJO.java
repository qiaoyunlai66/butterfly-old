package com.joe.qiao.dataaccess.database;

import com.joe.qiao.domain.commons.Pair;
import com.joe.qiao.domain.logging.ButterflyLogger;
import com.joe.qiao.model.EntityObject;
import org.apache.commons.lang.StringUtils;
import org.hibernate.Query;
import org.hibernate.Session;

import javax.persistence.EntityNotFoundException;
import java.io.Serializable;
import java.util.List;

/**
 * @author Joe Qiao
 * @Date 19/04/2018.
 */
public class SecureQueryExecutorPOJO implements SecureQueryExecutor,Serializable{
    
    private Session session;
    private final static ButterflyLogger logger = ButterflyLogger.getLogger(SecureQueryExecutorPOJO.class);

    public SecureQueryExecutorPOJO(){
        session = HibernateUtils.getHibernateUtils().getSession();
    }
    
    @Override
    public <T extends EntityObject> T saveOrUpdate(T obj) {
        session.beginTransaction();
        if(obj.getId()<=0){
            saveNew(obj);
        } else {
            obj = (T) session.merge(obj);
        }
        session.getTransaction().commit();
        return obj;
    }

    private  <T extends EntityObject> void saveNew(T obj) {
        if (obj.getId() < 0) {
            obj.setId(0);
        }
        session.persist(obj);
    }

    @Override
    public <T extends EntityObject> T remove(Class<T> clazz, long id) {
        session.beginTransaction();
        try {
            T eo = session.get(clazz, id);
            remove(eo);
            session.getTransaction().commit();
            return eo;
        } catch (EntityNotFoundException ex) {
            session.getTransaction().rollback();
            return null;
        }
    }

    @Override
    public <T extends EntityObject> List<T> retrieveDataList(Class<T> primaryClass, QueryCriteria criteria) {
        return retrieveDataList(primaryClass, criteria, false);
    }

    @Override
    public <T extends EntityObject> List<T> retrieveDataList(Class<T> primaryClass, QueryCriteria criteria, boolean readOnly) {
        String constraintClause = createConstraintClause(primaryClass, true, criteria);
        String select = "";
        String fromSql = "from "+primaryClass.getSimpleName();
        if (criteria != null) {
            if (!StringUtils.isEmpty(criteria.getSelect())) {
                select = "SELECT " + criteria.getSelect() + " ";
            } else if (!StringUtils.isEmpty(criteria.getPrimaryEntityName())) {
                select = "SELECT " + criteria.getPrimaryEntityName() + " ";
            }
            if (!StringUtils.isEmpty(criteria.getPrimaryEntityName())) {
                fromSql += " " + criteria.getPrimaryEntityName();
            }

            if (criteria.getFetchJoinEntities() != null) {
                for (Pair<String, String> entity : criteria.getFetchJoinEntities()) {
                    if (isValidFetchJoin(entity)) {
                        fromSql += " " + entity.getLeft() + " fetch " + entity.getRight();
                    }
                }
            }

            if (criteria.getJoinEntities() != null) {
                for (Pair<Class, String> entity : criteria.getJoinEntities()) {
                    fromSql += ", " + entity.getLeft().getSimpleName() + " " + entity.getRight();
                }
            } else {
                if (criteria.getGenericJoinEntities() != null) {
                    for (Pair<String, String> entity : criteria.getGenericJoinEntities()) {
                        if (entity.getLeft() != null && entity.getRight() != null) {
                            fromSql += ", " + entity.getLeft() + " " + entity.getRight();
                        }
                    }
                }
            }
        }
        fromSql += " " + constraintClause;

        logger.sysTrace("Retrieve Data List :\n " + select + fromSql);

        Query query = session.createQuery(select + fromSql);
        if (criteria != null && criteria.getFirstResult() != null) {
            query.setFirstResult(criteria.getFirstResult());
        }
        if (criteria != null && criteria.getMaxResults() != null && criteria.getMaxResults() > 0) {
            query.setMaxResults(criteria.getMaxResults());
        }
        /**
         * hibernate start from 0
         */
        if (criteria != null && criteria.getFilterParams() != null) {
            for (int i = 0; i < criteria.getFilterParams().length; i++) {
                query.setParameter(i, criteria.getFilterParams()[i]);
            }
        }
        return query.list();
    }

    private <T extends EntityObject> String createConstraintClause(Class<T> primaryClass, boolean readOnly, QueryCriteria criteria) {
        String sqlClause = createWhereClause(primaryClass, readOnly, criteria);
        if(sqlClause==null)sqlClause="";
        if (criteria != null && !StringUtils.isEmpty(criteria.getGroupBy())) {
            sqlClause += " GROUP BY " + criteria.getGroupBy();
        }
        if (criteria != null && !StringUtils.isEmpty(criteria.getSortFields())) {
            sqlClause += " ORDER BY " + criteria.getSortFields();
        }
        return sqlClause;
    }

    private boolean isValidFetchJoin(Pair<String, String> entity) {
        if (entity == null || entity.getLeft() == null || entity.getRight() == null) {
            return false;
        } else {
            String joinStr = entity.getLeft().trim();
            if (joinStr.equalsIgnoreCase(QueryCriteria.INNER_JOIN)
                    || joinStr.equalsIgnoreCase(QueryCriteria.LEFT_JOIN)) {
                return true;
            }
        }
        return false;
    }
    
    private <T extends EntityObject> String createWhereClause(Class<T> clazz, boolean readOnly, QueryCriteria criteria) {
        String sqlClause = criteria.getFilterClause();
        if (!StringUtils.isEmpty(sqlClause)) {
            sqlClause = " WHERE " + sqlClause;
        }
        return sqlClause;
    }

        @Override
    public <T extends EntityObject> void remove(T eo) {
        if (eo != null) {
            session.delete(eo);
        }
    }
    
}
