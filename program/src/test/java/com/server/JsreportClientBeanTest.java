package com.server;

import com.framework.logging.PhLogger;
import commons.LogMessage;
import junit.framework.TestCase;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;


public class JsreportClientBeanTest extends TestCase {

    private static final PhLogger logger = PhLogger.getLogger(JsreportClientBeanTest.class);

    public void testSubscribe() {
        Executor executor = Executors.newWorkStealingPool();
        for(int i=0;i<1;i++){

            executor.execute(new Runnable() {
                int count = 0;
                @Override
                public void run() {

                    JsreportClientBean.getJsCommunicate().subscribe();

                }

                public Runnable setCount(int count){
                   this.count=count;
                   return this;
                }

            }.setCount(i));

            executor.execute(()->{
                while (true){
                    logger.info("redis connection alive:"+ JsreportClientBean.getJsCommunicate().alive());
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
                    }
                }
            });

            try {

                Thread.sleep(10000);
//                JsreportClientBean.getJsCommunicate().disconnect();
//                Thread.sleep(600000);

            } catch (InterruptedException e) {
                logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
            }

        }

    }

}