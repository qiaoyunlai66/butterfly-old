package com.framework.logging;

import com.framework.logging.bean.LogMessage;
import com.framework.logging.bean.Pair;
import commons.SystemHelper;
import org.apache.commons.lang.StringUtils;
import org.slf4j.LoggerFactory;

import java.io.FileNotFoundException;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class PhLogger {
    public static enum Severity {
    	TRACE("PHL_TRACE"),
        DEBUG("PHL_DEBUG"),
        INFO("PHL_INFO"),
        WARN("PHL_WARNING"),
        ERROR("PHL_ERROR"),
        FATAL("PHL_CRITICAL");

        private String displayName;

        public String getDisplayName() {
            return displayName;
        }

        private Severity(String displayName) {
            this.displayName = displayName;
        }

        @Override
        public String toString() {
            return getDisplayName();
        }
    }
    public static final int AUDIT_LOG_EVENT = 2;
    public static final int SYSTEM_LOG_EVENT = 3;
    public static final int BEACONING_LOG_EVENT = 7;
    private static boolean INIT_SYSTEM_PROPERTIES = false;
    static final public String CONFIGURATOR_CLASS_KEY="log4j.configuratorClass";
    static final public String DEFAULT_CONFIGURATION_KEY="log4j.configuration";

    private final static PhLogger log = PhLogger.getLogger(PhLogger.class);

    private org.slf4j.Logger logger;

    private Logger sysLogger;

    private Class clazz;

    StackTraceElement[] traceElements;

    void init(){

        System.getProperties().setProperty(CONFIGURATOR_CLASS_KEY,"com.framework.logging.configurator.PropertyConfigurator");

        try {

//            PropertyConfigurator.configureAndWatch(SystemHelper.getLog4jPropertiesPath());

            System.getProperties().setProperty(DEFAULT_CONFIGURATION_KEY,"file:"+SystemHelper.getLog4jPropertiesPath());

        } catch (FileNotFoundException e) {

            log.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);

        }

    }

    @Deprecated
    private PhLogger(String name) {
        logger = LoggerFactory.getLogger(name);
        sysLogger = Logger.getLogger(name);
    }

    private PhLogger(Class clazz) {
        if(!INIT_SYSTEM_PROPERTIES){
            init();
            INIT_SYSTEM_PROPERTIES=true;
        }
        this.clazz=clazz;
        traceElements = new Throwable().getStackTrace();
        logger = LoggerFactory.getLogger(clazz);
       // logger = LoggerFactory.getLogger("quartzLogger");
        sysLogger = Logger.getLogger(clazz.getSimpleName());
    }

    public static PhLogger getLogger(Class clazz) {
        return new PhLogger(clazz);
    }


    /**
    public static PhLogger getLogger(String category) {
        return new PhLogger(category);
    }
     */
    
    public void trace(Object msg) {
        if (logger.isTraceEnabled()) {
            logger.trace(msg.toString());
        }
    }
    public boolean isTraceEnabled(){
    	return logger.isTraceEnabled();
    }
    
    public void debug(Object obj) {
        if (logger.isDebugEnabled()) {
            String msg = getMessage(LogMessage.PH_APPSERVER_GENERIC_DEBUG, obj==null?"":obj.toString(),getParameters());
            logger.debug(msg);
        }
    }

    public void debug(LogMessage id, String rawMsg, Pair<String, String>... params) {
        if (logger.isDebugEnabled()) {
            String msg = getMessage(id, rawMsg, params);

            logger.debug(msg);
        }
    }

    public boolean isDebugEnabled(){
    	return logger.isDebugEnabled();
    }
    
    public void logRaw(String msg) {
        if (logger.isInfoEnabled()) {
            logger.info(msg);
        }
    }

    public void info(String message) {
        if (logger.isInfoEnabled()) {
            String msg = getMessage(LogMessage.PH_APPSERVER_GENERIC_INFO, message,getParameters());
            logger.info(msg);
        }
    }

    public void info(LogMessage id, Pair<String, String> ... params) {
        if (logger.isInfoEnabled()) {
            String msg = getMessage(id, null, params);

            logger.info(msg);
        }
    }

    public void info(LogMessage id, String rawMsg, Pair<String, String> ... params) {
        if (logger.isInfoEnabled()) {
            String msg = getMessage(id, rawMsg, params);

            logger.info(msg);
        }
    }

    private Pair<String,String>[] getParameters(){

        int i = 0;
        StackTraceElement[] stackTraceElements = new Throwable().getStackTrace();
        Pair<String,String>[] logParams = new Pair[3];

        logParams[i++] =  new Pair<String, String>("className", stackTraceElements[2].getClassName());
        logParams[i++] =  new Pair<String, String>("methodName", stackTraceElements[2].getMethodName());
        logParams[i++] =  new Pair<String, String>("lineNumber", String.valueOf(stackTraceElements[2].getLineNumber()));
        return logParams;

    }

    public void warn(LogMessage id, Pair<String, String> ... params) {
            String msg = getMessage(id, null, params);

            logger.warn(msg);
    }
    
    public void warn(LogMessage id, String rawMsg, Pair<String, String> ... params) {
            String msg = getMessage(id, rawMsg, params);

            logger.warn(msg);
    }

    public void warn(String message) {
        String msg = getMessage(LogMessage.PH_APPSERVER_GENERIC_WARN,message);
        logger.warn(msg);
    }

    public void error(String message) {
        String msg = getMessage(LogMessage.PH_APPSERVER_GENERIC_ERROR, message, getParameters());
        logger.error(msg);
    }

    public void error(LogMessage id, Pair<String, String> ... params) {
        String msg = getMessage(id, null,null, params);

        logger.error(msg);
    }

    public void error(LogMessage id, String rawMsg, Object[] stackTraceElements, Pair<String, String> ... params) {
        String msg = getMessage(id, rawMsg, stackTraceElements , params);

        logger.error(msg);
    }

    public void error(LogMessage id, String rawMsg, Pair<String, String> ... params) {
        String msg = getMessage(id, rawMsg,null, params);

        logger.error(msg);
    }

    public void error(LogMessage id, Throwable throwable, Pair<String, String> ... params) {
        error(id, throwable,"", params);
    }

    public void error(LogMessage id, Throwable throwable,String rawMsg, Pair<String, String> ... params) {

        Object[] stackTrace = getStackTraceElement(throwable);

        String className = ((StackTraceElement)stackTrace[0]).getClassName();
        String methodName = ((StackTraceElement)stackTrace[0]).getMethodName();
        int lineNumber = ((StackTraceElement)stackTrace[0]).getLineNumber();

        Pair<String,String>[] logParams = new Pair[4 + (params!=null?params.length:0)];

        int i=0;

        if (params!=null && params.length > 0)
        {
            for(Pair<String,String> pair : params)
            {
                logParams[i++] = pair;
            }
        }

        logParams[i++] =  new Pair<String, String>("className", className);
        logParams[i++] =  new Pair<String, String>("methodName", methodName);
        logParams[i++] =  new Pair<String, String>("lineNumber", String.valueOf(lineNumber));
        logParams[i++] =  new Pair<String, String>("errReason", throwable.toString());

        error(id,rawMsg,stackTrace,logParams);

    }

    private Object[] getStackTraceElement(Throwable throwable){

        List<Object> stackTraceList = new ArrayList();

        for(StackTraceElement stackTraceElement:throwable.getStackTrace()){

            if(stackTraceElement.getClassName().equals(clazz.getName())){

                 stackTraceList.add(stackTraceElement);

            }

            if(stackTraceElement.getClassName().startsWith("com.")){

                 stackTraceList.add(stackTraceElement);

            }

        }
        if(traceElements !=null){
            stackTraceList.add("\n Driver stacktrace: \n");
            for (StackTraceElement stackTraceElement : traceElements) {

                if (stackTraceElement.getClassName().startsWith("com.")) {

                    stackTraceList.add(stackTraceElement);

                }

            }
        }

        return stackTraceList.toArray(new Object[stackTraceList.size()]);

    }

    public void fatal(LogMessage id, Pair<String, String> ... params) {
            String msg = getMessage(id, null,null, params);

            logger.error(msg);
    }

    public void fatal(LogMessage id, String rawMsg, Pair<String, String> ... params) {
            String msg = getMessage(id, rawMsg,null, params);

            logger.error(msg);
    }

    private String getMessage(LogMessage id,String rawMsg, Pair<String, String> ... params) {
        return formLogMessage(id,rawMsg , (Object[]) null, params);
    }

    private String getMessage(LogMessage id,String rawMsg,Object[] stackTraceElements , Pair<String, String> ... params) {
        return formLogMessage(id,rawMsg, stackTraceElements, params);
    }
    
    public static String formLogMessage(LogMessage id, String rawMsg, Object[] stackTraceElements ,Pair<String, String>[] params) {
        Map<String, String> map = new HashMap<String, String>();
        if (params != null) {
            for (Pair<String, String> pair : params) {
                map.put(pair.getLeft(), pair.getRight());
            }
        }
        return formLogMessage(id,rawMsg,map,stackTraceElements);
    }


    public static String formLogMessage(LogMessage id, String rawMsg, Map<String, String> paramMap,Object[] stackTraceElements) {

        StringBuilder paramStr = new StringBuilder();

        if (paramMap != null) {
            Iterator<String> it = paramMap.keySet().iterator();
            boolean first = true;
            while (it.hasNext()) {
                String key = it.next();
                if(!first){
                    paramStr.append(",");
                }
                paramStr.append("[").append(key).append("]=").append(paramMap.get(key));
                if(first){
                    first =false;
                }
            }
        }

        if (StringUtils.isBlank(rawMsg)) {
            rawMsg = id.getMessage();
        }
        paramStr.append(",[LogDetail]=" + rawMsg);


        if(stackTraceElements!=null&&stackTraceElements.length>1){
            for(int i=1;i<stackTraceElements.length;i++){
                paramStr.append(System.lineSeparator());
                paramStr.append("\t" + stackTraceElements[i].toString());
            }
        }


        return "[" + id + "]:" + paramStr.toString();

    }

    /**
     * Log debug message in server.log
     * 
     * @param rawMsg
     */
    public void sysDebug(String rawMsg)
    {
    	if (logger.isDebugEnabled())
    	{
    		sysLogger.log(Level.INFO, rawMsg);
    	}
    }
    
    /**
     * Log trace message in server.log
     * 
     * @param rawMsg
     */
    public void sysTrace(String rawMsg)
    {
    	if (logger.isTraceEnabled()) {
            sysLogger.log(Level.INFO, rawMsg);
        }    	
    }

	/**
	 * @param sysLogger the sysLogger to set
	 */
	public void setSysLogger(Logger sysLogger) {
		this.sysLogger = sysLogger;
	}

	/**
	 * @return the sysLogger
	 */
	public Logger getSysLogger() {
		return sysLogger;
	}

    
}
