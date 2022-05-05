package com.dataaccess;

import com.dataaccess.search.Orderby;
import com.model.EntityObject;

import java.util.List;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 */
public interface EntityObjectManager<T extends EntityObject> {
    List<T> retrieve(Integer start, Integer size, Orderby[] orderbys);
}
