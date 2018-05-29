package com.joe.qiao.domain.datastructure.operator;

import com.joe.qiao.domain.logging.ButterflyLogger;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 28/05/2018.
 */
public class BasicData {
    private double d = Double.NaN;
    ButterflyLogger logger = ButterflyLogger.getLogger(BasicData.class);

    public static void main(String[] args) {
        BasicData testBasicData = new BasicData();
        testBasicData.test();
    }

    void test() {
        Double dr = null;
        this.setD(dr);
        if(Double.isNaN(d))logger.info(d+"");
    }

    public double getD() {
        return d;
    }

    public void setD(double d) {
        this.d = d;
    }

    public ButterflyLogger getLogger() {
        return logger;
    }

    public void setLogger(ButterflyLogger logger) {
        this.logger = logger;
    }
}
