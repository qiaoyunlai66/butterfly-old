package com.joe.qiao.domain.datastructure.collection;

import java.util.HashSet;
import java.util.Set;

/**
 * @author Joe Qiao
 * @Date 03/25/2019.
 */
public class SetTest {
    public static void main(String[] args) {
        new SetTest().test();
    }

    private void test() {
        Set<Long> custIdset = new HashSet<>();
        custIdset.add(null);
        custIdset.add(0l);
        custIdset.add(1l);
        custIdset.add(0l);
        custIdset.add(1l);
        for(Long id:custIdset){
            System.out.println("cust id: " + id);
        }
        System.out.println("dd");
    }
}
