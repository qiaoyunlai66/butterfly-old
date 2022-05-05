package com.server;

import junit.framework.TestCase;

public class JsreportServerBeanTest extends TestCase {

    public void testPublish() {
        JsreportServerBean.getJsCommunicate().publish("request");
    }
}