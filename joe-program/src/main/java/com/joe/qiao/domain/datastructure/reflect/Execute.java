package com.joe.qiao.domain.datastructure.reflect;

import java.lang.reflect.Field;

/**
 * @author Joe Qiao
 * @Date 02/12/2019.
 */
public class Execute {
    public static void main(String[] args) {
        new Execute().testReflect();
    }

    private void testReflect() {
        Car car = new Car();
        car.setAccountId("acc");
        car.setTicketQueueId("eee");
        Field[] fields = car.getClass().getDeclaredFields();
        for(Field field:fields){
            try {
                Object o = field.get(car);
                System.out.println("rr");
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        System.out.println("tt");
    }
}
