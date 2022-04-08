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
        testDoubleTest.test2();
    }

    private void test2() {

        long low=30001;
        long high=90000;
        if((high-low)<TimeWindowUnit.Minute.toMilliSecond()){
            System.out.println(TimeWindowUnit.Minute.toMilliSecond() + "-true" + high+"-"+low);
        }

    }

    void test() {
        double d = Double.NaN;
        double c = 3/0.0;
        System.out.println(Double.isNaN(d));
        System.out.println(Double.isFinite(c));
        System.out.println(c);
    }
}
