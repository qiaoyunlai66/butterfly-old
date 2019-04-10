package com.joe.qiao.domain.helper;


import org.apache.commons.lang.StringUtils;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Joe Qiao
 * @Date 02/13/2019.
 */
public class ReflectHelper {
    /**
     * get all getMethod of clazz
     * @return List<Method>
     */
    public static List<Method> getGetMethods(Class clazz) throws NoSuchMethodException{
        List<Method> methods = new ArrayList<>();
        if(clazz!=null) {
            Field[] fields = clazz.getDeclaredFields();
            if(fields!=null&&fields.length>0){
                for(int i = 0;i<fields.length;i++) {
                    String name = fields[i].getName();
                    name = name.substring(0, 1).toUpperCase() + name.substring(1);
                    Method method = clazz.getMethod("get" + name);
                    methods.add(method);
                }
            }
        }
        return methods;
    }

    /**
     * get getMethod of fieldName
     * @return Method
     */
    public static Method getGetMethod(String fieldName,Class clazz) throws NoSuchMethodException{
        if(clazz!=null) {
            String name = fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);;
            Method method = clazz.getMethod("get" + name);
            return method;
        }
        return null;
    }

    /**
     * set value to Object o
     * @return Method
     */
    public static Method setMethodValue(String fieldName,Object o,String value,Class... typeClazz) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        if(o!=null) {
            if(StringUtils.isNotEmpty(fieldName)) {
                String name = fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
                Method method = o.getClass().getMethod("set" + name,typeClazz);
                method.invoke(o, value);
                return method;
            }
        }
        return null;
    }

    /**
     * get all setMethod of clazz
     * @return List<Method>
     */
    public static List<Method> getSetMethods(Class clazz) throws NoSuchMethodException{
        List<Method> methods = new ArrayList<>();
        if(clazz!=null) {
            Field[] fields = clazz.getDeclaredFields();
            if(fields!=null&&fields.length>0){
                for(int i = 0;i<fields.length;i++) {
                    String name = fields[i].getName();
                    name = name.substring(0, 1).toUpperCase() + name.substring(1);
                    Method method = clazz.getMethod("set" + name);
                    methods.add(method);
                }
            }
        }
        return methods;
    }

    /**
     * get all filed names of clazz
     * @return List<String>
     */
    public static List<String> getFiledNames(Class clazz) {
        List<String> fieldList = new ArrayList<>();
        if(clazz!=null) {
            Field[] fields = clazz.getDeclaredFields();
            if(fields!=null&&fields.length>0){
                for(int i = 0;i<fields.length;i++) {
                    String name = fields[i].getName();
                    fieldList.add(name);
                }
            }
        }
        return fieldList;
    }
}
