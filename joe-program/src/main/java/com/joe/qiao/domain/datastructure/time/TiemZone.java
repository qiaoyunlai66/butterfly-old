package com.joe.qiao.domain.datastructure.time;

import com.joe.qiao.domain.logging.ButterflyLogger;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 26/06/2018.
 */
public class TiemZone {
    ButterflyLogger logger = ButterflyLogger.getLogger(TiemZone.class);
    static final SimpleDateFormat sdfDateTime = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ"); //2019-04-09T11:55:48.217-0700

    public static void main(String[] args) {
        TiemZone testTiemZone = new TiemZone();
       // testTiemZone.test();
        testTiemZone.test2();
    }

    private void test2() {
        System.out.println(sdfDateTime.format(new Date()));
    }

    void test() {
        TimeZone timeZone = TimeZone.getDefault();
        logger.info(timeZone.getID());
    }
}
