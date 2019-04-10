package com.joe.qiao.domain.datastructure.reflect;

import com.joe.qiao.domain.helper.ReflectHelper;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * @author Joe Qiao
 * @Date 02/12/2019.
 */
public class Execute {
    public static void main(String[] args) {
       // new Execute().testReflect();
        new Execute().testReflect2();
    }

    private void testReflect2() {
        try {
            Method method = ReflectHelper.getGetMethod("accountId",Car.class);
            System.out.println("dd");
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }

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
