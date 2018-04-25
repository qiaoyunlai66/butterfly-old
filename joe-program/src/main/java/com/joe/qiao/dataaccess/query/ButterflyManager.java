package com.joe.qiao.dataaccess.query;

import com.joe.qiao.dataaccess.EntityObjectManager;
import com.joe.qiao.model.entity.Butterfly;

import java.util.List;

/**
 * @author Joe Qiao
 * @Date 20/04/2018.
 */
public interface ButterflyManager extends EntityObjectManager{
    Butterfly saveOrUpdate(Butterfly butterfly);

    Butterfly remove(Long butterflyId);

    List<Butterfly> findByName(String name);
}
