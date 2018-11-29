package com.joe.qiao.domain.datastructure;

import com.joe.qiao.domain.logging.ButterflyLogger;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 17/08/2018.
 */
public class IntegerTest {
    ButterflyLogger logger = ButterflyLogger.getLogger(IntegerTest.class);

    public static void main(String[] args) {
        IntegerTest testIntegerTest = new IntegerTest();
        testIntegerTest.test();
    }

    void test() {
        Integer interval = 70000;
        Integer attempt = 1;
        Integer tt=null;
        Integer totTime = interval*attempt;
        String inte = interval.toString();
        long totTimeMiSec = interval*attempt;
        String totalTime = "";
        sentInt(tt);
        if(1==tt){
            System.out.println("ee");
        }else{
            System.out.println("dd");
        }
        if(totTimeMiSec<60000){
            totalTime = (totTimeMiSec/1000) + " seconds";
        }else{
            totalTime = (totTimeMiSec/60000)+" minutes";
        }
        
        System.out.println(totTimeMiSec + " - " +totalTime);
    }
    void sentInt(int i){
        System.out.println(i);
    }
}
