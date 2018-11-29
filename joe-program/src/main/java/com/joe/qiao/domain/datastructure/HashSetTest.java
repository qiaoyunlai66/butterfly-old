package com.joe.qiao.domain.datastructure;

import com.joe.qiao.domain.global.Butterfly;
import com.joe.qiao.domain.logging.ButterflyLogger;

import java.util.HashSet;
import java.util.Iterator;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 07/11/2018.
 */
public class HashSetTest {
    ButterflyLogger logger = ButterflyLogger.getLogger(HashSetTest.class);

    public static void main(String[] args) {
        HashSetTest testHashSetTest = new HashSetTest();
        testHashSetTest.test();
    }

    void test() {
        HashSet<Butterfly> set =  new HashSet();
        for(int i=0;i<10;i++){
            Butterfly butterfly = new Butterfly();
            butterfly.setName("butterfly"+i);
            set.add(butterfly);
        }
        Iterator it = set.iterator();
        while(it.hasNext()){
            Butterfly butterfly = (Butterfly) it.next();
            System.out.println(butterfly.getName());
        }
    }
}
