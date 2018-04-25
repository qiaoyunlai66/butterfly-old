package com.joe.qiao.dataaccess.database;

import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.hibernate.event.spi.PreUpdateEvent;
import org.hibernate.event.spi.PreUpdateEventListener;
import org.hibernate.tuple.NonIdentifierAttribute;

import java.util.Date;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 * using HIbernate SaveOrUpdateEventListener to init createDate and modifiedDate value
 */
public class SaveorUpdateDateListener implements PreUpdateEventListener, PreInsertEventListener {

    @Override
    public boolean onPreInsert(PreInsertEvent event) {
        NonIdentifierAttribute[] properties = event.getPersister().getEntityMetamodel().getProperties();
        Object[] state = event.getState();

        for (int i = 0; i < properties.length; i++) {
            if (properties[i].getName().equals("createDate")) {
                state[i] = new Date();
            }
            if (properties[i].getName().equals("modifiedDate")) {
                state[i] = new Date();
            }
            if (properties[i].getName().equals("deleted")) {
                state[i] = false;
            }
        }
        return false;
    }

    @Override
    public boolean onPreUpdate(PreUpdateEvent event) {
        NonIdentifierAttribute[] properties = event.getPersister().getEntityMetamodel().getProperties();
        Object[] state = event.getState();

        for (int i = 0; i < properties.length; i++) {
            if (properties[i].getName().equals("modifiedDate")) {
                state[i] = new Date();
            }
        }
        return false;
    }
}
