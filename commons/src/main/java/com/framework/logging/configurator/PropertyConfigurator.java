package com.framework.logging.configurator;

import com.framework.logging.Log4jContext;
import com.framework.logging.PhLogger;
import com.framework.logging.bean.Category;
import commons.ReflectionHelper;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Appender;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.apache.log4j.config.PropertySetter;
import org.apache.log4j.helpers.LogLog;
import org.apache.log4j.helpers.OptionConverter;
import org.apache.log4j.or.RendererMap;
import org.apache.log4j.spi.LoggerRepository;
import org.apache.log4j.spi.RendererSupport;
import org.apache.log4j.spi.ThrowableRenderer;
import org.apache.log4j.spi.ThrowableRendererSupport;

import java.util.*;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/6/2
 */
public class PropertyConfigurator extends PropertyConfiguratorCopy{

    private final static PhLogger logger = PhLogger.getLogger(PropertyConfigurator.class);

    @Override
    /**
     Parse non-root elements, such non-root categories and renderers.
     */
    protected
    void parseCatsAndRenderers(Properties props, LoggerRepository hierarchy) {
        Enumeration enumeration = props.propertyNames();
        while(enumeration.hasMoreElements()) {
            String key = (String) enumeration.nextElement();
            if(key.startsWith(CATEGORY_PREFIX) || key.startsWith(LOGGER_PREFIX)) {
                String[] loggerNames = null;
                if(key.startsWith(CATEGORY_PREFIX)) {

                    loggerNames = new String[]{key.substring(CATEGORY_PREFIX.length())};

                } else if(key.startsWith(LOGGER_PREFIX)) {

                    String suffix = key.substring(LOGGER_PREFIX.length());

                    if(!suffix.endsWith("*")){

                        loggerNames = new String[]{suffix};

                    }else{

//                        Set<Class> classSet = ReflectionHelper.findAllClassesUsingReflectionsLibrary(suffix.replace(".*",""));
//
//                        loggerNames = new String[classSet.size()];
//                        int i =0 ;
//                        for(Class clazz:classSet){
//
//                            loggerNames[i++]=clazz.getName();
//
//                        }

                        Log4jContext.getContext().addCategory(
                                parseCategory(props,OptionConverter.findAndSubst(key, props))
                                        .setKey(suffix.replace(".*",""))
                        );

                        continue;
                    }

                }
                for(String loggerName:loggerNames) {
                    String value = OptionConverter.findAndSubst(key, props);
                    Logger logger = hierarchy.getLogger(loggerName, loggerFactory);
                    synchronized (logger) {
                        parseCategory(props, logger, key, loggerName, value);
                        parseAdditivityForLogger(props, logger, loggerName);
                    }
                }
            } else if(key.startsWith(RENDERER_PREFIX)) {
                String renderedClass = key.substring(RENDERER_PREFIX.length());
                String renderingClass = OptionConverter.findAndSubst(key, props);
                if(hierarchy instanceof RendererSupport) {
                    RendererMap.addRenderer((RendererSupport) hierarchy, renderedClass,
                            renderingClass);
                }
            } else if (key.equals(THROWABLE_RENDERER_PREFIX)) {
                if (hierarchy instanceof ThrowableRendererSupport) {
                    ThrowableRenderer tr = (ThrowableRenderer)
                            OptionConverter.instantiateByKey(props,
                                    THROWABLE_RENDERER_PREFIX,
                                    org.apache.log4j.spi.ThrowableRenderer.class,
                                    null);
                    if(tr == null) {
                        LogLog.error(
                                "Could not instantiate throwableRenderer.");
                    } else {

                        PropertySetter setter = new PropertySetter(tr);
                        setter.setProperties(props, THROWABLE_RENDERER_PREFIX + ".");
                        ((ThrowableRendererSupport) hierarchy).setThrowableRenderer(tr);

                    }
                }
            }
        }
    }

    Category parseCategory(Properties props, String value) {

        Category category = new Category();

        StringTokenizer st = new StringTokenizer(value, ",");

        if(!(value.startsWith(",") || value.equals(""))) {

            if(!st.hasMoreTokens()) {
                return null;
            }

            String levelStr = st.nextToken();

            category.setLevel(OptionConverter.toLevel(levelStr, (Level) Level.DEBUG));

        }

        Appender appender;
        String appenderName;

        while(st.hasMoreTokens()) {

            appenderName = st.nextToken().trim();
            appender = parseAppender(props, appenderName);
            category.addAppender(appender);

        }

        return category;

    }



    @Override
    void parseAdditivityForLogger(Properties props, Logger cat, String loggerName) {
        Set<Map.Entry<Object,Object>> entrySet = props.entrySet();
        Set<Map.Entry<Object,Object>> additivityEntrySet = new HashSet<>();
        for(Map.Entry<Object,Object> entry:entrySet) {
            String key = (String) entry.getKey();
            if(key.startsWith(ADDITIVITY_PREFIX)){
                additivityEntrySet.add(entry);
            }
        }

        long efficaciousLength = 0;
        String value = null;

        for(Map.Entry<Object,Object> entry:additivityEntrySet){

            String key = StringUtils.remove((String)entry.getKey(),"*");

            if((ADDITIVITY_PREFIX + loggerName).indexOf(key)>=0){

                if(key.length()>efficaciousLength){

                    value = OptionConverter.findAndSubst((String)entry.getKey(),props);
                    efficaciousLength=key.length();
                }

            }

        }

        LogLog.debug("Handling "+ADDITIVITY_PREFIX + loggerName+"=["+value+"]");
        if((value != null) && (!value.equals(""))) {
            boolean additivity = OptionConverter.toBoolean(value, true);
            LogLog.debug("Setting additivity for \""+loggerName+"\" to "+
                    additivity);
            cat.setAdditivity(additivity);
        }
    }

}
