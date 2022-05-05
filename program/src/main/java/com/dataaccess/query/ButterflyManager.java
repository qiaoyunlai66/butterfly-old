package com.dataaccess.query;

import com.dataaccess.EntityObjectManager;
import com.model.entity.Butterfly;

import java.util.List;

/**
 * @author Joe Qiao
 * @Date 20/04/2018.
 */
public interface ButterflyManager extends EntityObjectManager {
    Butterfly saveOrUpdate(Butterfly butterfly);

    Butterfly remove(Long butterflyId);

    List<Butterfly> findByName(String name);
}
