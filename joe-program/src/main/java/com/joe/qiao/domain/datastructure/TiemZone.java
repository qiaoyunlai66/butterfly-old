package com.joe.qiao.domain.datastructure;

import com.joe.qiao.domain.logging.ButterflyLogger;

import java.util.TimeZone;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 26/06/2018.
 */
public class TiemZone {
    ButterflyLogger logger = ButterflyLogger.getLogger(TiemZone.class);

    public static void main(String[] args) {
        TiemZone testTiemZone = new TiemZone();
        testTiemZone.test();
    }

    void test() {
        TimeZone timeZone = TimeZone.getDefault();
        logger.info(timeZone.getID());
    }
}
