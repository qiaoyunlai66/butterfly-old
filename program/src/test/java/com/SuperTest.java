package com;

import com.framework.logging.PhLogger;
import com.framework.system.SystemContext;
import junit.framework.TestCase;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/6/8
 */
public class SuperTest extends TestCase {

    @Override
    protected void setUp() throws Exception {

    }

     protected static PhLogger getLogger(Class clazz) {
        SystemContext.init();
        return PhLogger.getLogger(clazz);
    }

}
