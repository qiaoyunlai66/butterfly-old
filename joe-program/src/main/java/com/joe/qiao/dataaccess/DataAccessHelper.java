package com.joe.qiao.dataaccess;

import com.joe.qiao.dataaccess.database.QueryCriteria;
import com.joe.qiao.dataaccess.search.*;
import org.apache.commons.lang.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 22/04/2018.
 */
public class DataAccessHelper {
    public final static String PLACE_HOLDER="?";

    public static QueryCriteria toQueryCriteria(Criteria condition, String primaryEntityName) {
        List<Object> paramList = new ArrayList<Object>();
        QueryCriteria qc = new QueryCriteria();
        qc.setPrimaryEntityName(primaryEntityName);
        String s = toParameterizedString(condition, primaryEntityName, paramList);
        qc.setFilterClause(s);
        qc.setFilterParamList(paramList);
        return qc;
    }

    /**
     * @param condition
     * @param primaryEntityName
     * @param params
     * @return
     * we use placeholder like ? ? ? instead of ?1 ?2 ?params.size() because hibernate requires
     */
    private static String toParameterizedString(Criteria condition, String primaryEntityName, List<Object> params) {
        if (condition == null)
            return "";

        if (condition instanceof SimpleCondition) {
            SimpleCondition criterion = (SimpleCondition) condition;
            if (criterion.isCaseSensitive() == null || criterion.isCaseSensitive()) {
                params.add(criterion.getValue());
                return "(" + (StringUtils.isEmpty(primaryEntityName) ? "" : primaryEntityName + ".") + criterion.getFieldName() + " " + criterion.getOperator() + " "+PLACE_HOLDER +")"; //params.size() +
            } else {
                params.add(criterion.getValue().toString().toLowerCase());
                return "(" + "lower(" +
                        (StringUtils.isEmpty(primaryEntityName) ? "" : primaryEntityName + ".") + criterion.getFieldName() + ") " +
                        criterion.getOperator() + " "+PLACE_HOLDER + ")"; //params.size() + 
            }
        } else if (condition instanceof NullCondition) {
            return condition.toQueryString(primaryEntityName);
        } else if (condition instanceof UnaryCondition) {
            return condition.toQueryString(primaryEntityName);
        } else if (condition instanceof InCondition) {
            InCondition inc = (InCondition) condition;
            String incStr = inc.toQueryString(primaryEntityName);
            if (incStr!=null && incStr.length()>0)
            {
                return "(" + inc.toQueryString(primaryEntityName) + ")";
            }
        } else if (condition instanceof BetweenCondition) {
            BetweenCondition bc = (BetweenCondition) condition;
            params.add(bc.getValue1());
            params.add(bc.getValue2());
            return "(" + (StringUtils.isEmpty(primaryEntityName) ? "" : primaryEntityName + ".") +  bc.getFieldName() + " BETWEEN ?" + (params.size() - 1) + " AND ?" + params.size() + ")";
        } else if (condition instanceof ComboCriteria) {
            ComboCriteria cc = (ComboCriteria) condition;
            String leftCondi = toParameterizedString(cc.getLeft(), primaryEntityName, params);
            String rightCondi = toParameterizedString(cc.getRight(), primaryEntityName, params);
            if (leftCondi!=null && leftCondi.length()>0 && rightCondi!=null && rightCondi.length()>0)
            {

                return "((" + leftCondi + ") " + cc.getConjunction() + " (" + rightCondi + "))";
            }
            else if (leftCondi!=null && leftCondi.length()>0)
            {
                return "(" + leftCondi + ")";
            }
            else if (rightCondi!=null && rightCondi.length()>0)
            {
                return "(" + rightCondi + ")";
            }
        } else if (condition instanceof InQueryResultCondition) {
            String condi = condition.toQueryString(primaryEntityName);
            if (condi!=null && condi.length()>0)
            {
                return "(" + condi + ")";
            }
        }
        return ""; // ignore unknown condition;

    }

    public static QueryCriteria createQueryCriteria(Criteria condition, Orderby[] orderbys,
                                                    Integer start, Integer size, String groupCondition) {
        QueryCriteria qc = new QueryCriteria(start, size);
        String primaryEntityName = "eo";
        qc.setPrimaryEntityName(primaryEntityName);
        List<Object> paramList = new ArrayList<Object>();
        String query = groupCondition;
        if (condition != null) {
            if (StringUtils.isBlank(query)) {
                query = toParameterizedString(condition, primaryEntityName, paramList);
            } else {
                query = "(" + query + ") AND " + toParameterizedString(condition, primaryEntityName, paramList);
            }
        }
        if (StringUtils.isNotBlank(query)) {
            qc.setFilterClause("("+query+")");
            qc.setFilterParamList(paramList);
        }
        String orderbyStr = toSortFields(orderbys, primaryEntityName);
        if (orderbyStr != null) {
            qc.setSortFields(orderbyStr);
        }
        if (condition!= null && condition.getFetchJoin() != null){
            qc.setFetchJoinEntities(condition.getFetchJoin());
        }
        return qc;
    }

    public static String toSortFields(Orderby[] orderbys, String primaryEntityName) {
        String orderbyStr = null;
        if (orderbys != null && orderbys.length > 0) {
            orderbyStr = "";
            for (Orderby orderby : orderbys) {
                String fieldName = StringUtils.isBlank(primaryEntityName) ? orderby.getName() :
                        primaryEntityName + "." + orderby.getName();
                if (StringUtils.isNotEmpty(orderbyStr)) {
                    orderbyStr += ", ";
                }
                orderbyStr += fieldName + (orderby.isAscending() ? " ASC" : " DESC");
            }
        }
        return orderbyStr;
    }
}
