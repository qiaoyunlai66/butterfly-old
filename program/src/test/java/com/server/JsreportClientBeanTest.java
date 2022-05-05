package com.server;

import junit.framework.TestCase;

public class JsreportClientBeanTest extends TestCase {

    public void testSubscribe() {
        JsreportClientBean.getJsCommunicate().subscribe();
    }

}