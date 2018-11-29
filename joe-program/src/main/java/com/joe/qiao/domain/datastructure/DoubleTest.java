package com.joe.qiao.domain.datastructure;

import com.joe.qiao.domain.logging.ButterflyLogger;
import org.apache.bcel.verifier.statics.DOUBLE_Upper;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 02/09/2018.
 */
public class DoubleTest {
    ButterflyLogger logger = ButterflyLogger.getLogger(DoubleTest.class);

    public static void main(String[] args) {
        DoubleTest testDoubleTest = new DoubleTest();
        testDoubleTest.test();
    }

    void test() {
        double d = Double.NaN;
        double c = 3/0.0;
        System.out.println(Double.isNaN(d));
        System.out.println(Double.isFinite(c));
        System.out.println(c);
    }
}
