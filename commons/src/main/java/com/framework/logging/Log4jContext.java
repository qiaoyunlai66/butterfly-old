package com.framework.logging;

import com.framework.logging.bean.Category;

import java.util.*;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/6/6
 */
public class Log4jContext {

    static private  Log4jContext CONTEXT = new Log4jContext();

    private Map<String, Category> categoryMap = new HashMap();

    private final static PhLogger logger = PhLogger.getLogger(Log4jContext.class);

    private Log4jContext(){
    }

    static public Log4jContext getContext(){
        return CONTEXT;
    }

    public void addCategory(Category category) {

        categoryMap.put(category.getKey(),category);

    }

    public Category getCategory(String name) {

       Comparator<String> comByLength = Comparator.comparingInt(String::length);
//               (aName,bName) -> aName.length()- bName.length();

        try {
            return categoryMap.get(
                    categoryMap.keySet()
                            .stream()
                            .filter((String key) -> name.indexOf(key) >= 0)
                            .max(comByLength)
                            .get()
            );
        }catch (NoSuchElementException e){
            return null;
        }

    }
}

