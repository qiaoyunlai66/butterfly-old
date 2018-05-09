package com.joe.qiao.domain.json.serialized;

import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;

import java.util.Map;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 08/05/2018.
 */
public class ReplaceNamingStrategy extends PropertyNamingStrategy{
    private static final long serialVersionUID = 1L;

    private Map<String, String> replaceMap;

    public ReplaceNamingStrategy(Map<String, String> replaceMap) {
        this.replaceMap = replaceMap;
    }

    @Override
    public String nameForGetterMethod(MapperConfig<?> config, AnnotatedMethod method, String defaultName) {
        if (replaceMap!=null && replaceMap.containsKey(defaultName)) {
            return replaceMap.get(defaultName);
        }
        return super.nameForGetterMethod(config, method, defaultName);
    }
}
