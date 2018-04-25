/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.joe.qiao.dataaccess.search;

import java.util.Iterator;
import java.util.Map;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 */
public abstract class CriteriaHelper {

    public static final Criteria FALSE_Criteria = new NullCondition("id",true);

    private CriteriaHelper() {
    }

    public static Criteria simpleConditions(Map<String, Object> map, ComparisonOperator op, Conjunction con, Boolean caseSensitive) {
        if (map == null || map.size() == 0) {
            return null;
        }

        Criteria criteria = null;
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            String name = it.next();
            Object value = map.get(name);
            if (criteria == null) {
                criteria = new SimpleCondition(name, op, value, caseSensitive);
            } else {
                criteria = new ComboCriteria(criteria, con,
                        new SimpleCondition(name, op, value, caseSensitive));

            }
        }

        return criteria;
    }

    public static Criteria combine(Conjunction con, Criteria... args) {
        Criteria c = null;
        if (args.length > 0) {
            for (Criteria cc : args) {
                if (cc != null) {
                    if (c == null) {
                        c = cc;
                    } else {
                        c = new ComboCriteria(c, con, cc);
                    }
                }
            }
        }
        return c;
    }

    public static Criteria simpleAndConditions(Map<String, Object> map) {
        return simpleConditions(map, ComparisonOperator.EQ, Conjunction.AND, null);
    }
}
