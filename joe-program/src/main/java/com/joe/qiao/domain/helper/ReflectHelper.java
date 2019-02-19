package com.joe.qiao.domain.helper;


import java.lang.reflect.Field;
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
    private List<Method> getGetMethods(Class clazz) throws NoSuchMethodException{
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
        return null;
    }

    /**
     * get all setMethod of clazz
     * @return List<Method>
     */
    private List<Method> getSetMethods(Class clazz) throws NoSuchMethodException{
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
        return null;
    }

    /**
     * get all filed names of clazz
     * @return List<String>
     */
    private List<String> getFiledNames(Class clazz) {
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
        return null;
    }
}
