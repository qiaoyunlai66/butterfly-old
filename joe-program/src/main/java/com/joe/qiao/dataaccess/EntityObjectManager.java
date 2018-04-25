package com.joe.qiao.dataaccess;

import com.joe.qiao.dataaccess.search.Orderby;
import com.joe.qiao.model.EntityObject;

import java.util.List;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 */
public interface EntityObjectManager<T extends EntityObject> {
    List<T> retrieve(Integer start, Integer size, Orderby[] orderbys);
}
