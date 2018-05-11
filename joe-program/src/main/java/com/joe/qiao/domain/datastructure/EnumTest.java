package com.joe.qiao.domain.datastructure;

import com.joe.qiao.domain.logging.ButterflyLogger;


/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 09/05/2018.
 */
public class EnumTest {
    ButterflyLogger logger = ButterflyLogger.getLogger(EnumTest.class);

    public static void main(String[] args) {
        EnumTest testEnumTest = new EnumTest();
        testEnumTest.test();
    }

    void test() {
        ItemType itemType = ItemType.GROUP;
        logger.info(Boolean.toString(ItemType.GROUP.equals(itemType)));
    }
}
enum ItemType{
    REPORT,GROUP
}
