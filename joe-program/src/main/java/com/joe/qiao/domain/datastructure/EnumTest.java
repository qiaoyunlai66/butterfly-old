package com.joe.qiao.domain.datastructure;

import com.joe.qiao.domain.logging.ButterflyLogger;
import com.joe.qiao.domain.logging.LogMessage;


/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 09/05/2018.
 */
public class EnumTest {
    ButterflyLogger logger = ButterflyLogger.getLogger(EnumTest.class);

    public static void main(String[] args) {
        EnumTest testEnumTest = new EnumTest();
        //testEnumTest.test();
        testEnumTest.testUnexistValue();
    }

    private void testUnexistValue() {
        for(int i =0;i<5;i++) {
            try {
                ItemType itemType = ItemType.valueOf("test");
            } catch (IllegalArgumentException e) {
                System.out.println("eee");
            }
        }
    }

    void test() {
        ItemType itemType = ItemType.GROUP;
        logger.info(Boolean.toString(ItemType.GROUP.equals(itemType)));
        logger.info(ItemType.GROUP.toString());
        logger.info(ItemType.GROUP.name());
        logger.info(ItemType.GROUP.getName());
    }
}



enum ItemType{
    REPORT("rep"),GROUP("gro");
    private String name;

    public String getName() {
        return name;
    }

    ItemType(String name){
        this.name = name;
    }
}
