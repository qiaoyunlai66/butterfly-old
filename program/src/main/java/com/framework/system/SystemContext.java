package com.framework.system;


import com.framework.logging.PhLogger;
import com.framework.logging.repository.Hierarchy;
import org.apache.log4j.Level;
import org.apache.log4j.LogManager;
import org.apache.log4j.helpers.Loader;
import org.apache.log4j.helpers.LogLog;
import org.apache.log4j.helpers.OptionConverter;
import org.apache.log4j.spi.DefaultRepositorySelector;
import org.apache.log4j.spi.RepositorySelector;
import org.apache.log4j.spi.RootLogger;

import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.logging.Logger;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/6/9
 */
public class SystemContext {

    public static Logger logger = Logger.getLogger(SystemContext.class.getName());

    static public final String DEFAULT_CONFIGURATION_FILE = "log4j.properties";

    static final String DEFAULT_XML_CONFIGURATION_FILE = "log4j.xml";

    static final public String DEFAULT_CONFIGURATION_KEY="log4j.configuration";

    static final public String CONFIGURATOR_CLASS_KEY="log4j.configuratorClass";

    public static final String DEFAULT_INIT_OVERRIDE_KEY = "log4j.defaultInitOverride";

    private static String DEFAULT_LOG4J_CONFIG = "/Users/joeqiao/projects/butterfly/resources/log4j.properties";


    public static void init(){

        initLog();

    }

    private static void initLog(){

        //  System.getProperties().setProperty(CONFIGURATOR_CLASS_KEY,"com.framework.logging.configurator.PropertyConfiguratorCopy");

        //PropertyConfigurator.configureAndWatch(SystemHelper.getLog4jPropertiesPath());
        System.getProperties().setProperty(DEFAULT_CONFIGURATION_KEY,"file:"+ DEFAULT_LOG4J_CONFIG);

        System.getProperties().setProperty(DEFAULT_INIT_OVERRIDE_KEY,"true");


        org.apache.log4j.Hierarchy h = new Hierarchy(new RootLogger((Level) Level.DEBUG));

        RepositorySelector repositorySelector = new DefaultRepositorySelector(h);

        String configurationOptionStr = OptionConverter.getSystemProperty(DEFAULT_CONFIGURATION_KEY, null);

        String configuratorClassName = OptionConverter.getSystemProperty(CONFIGURATOR_CLASS_KEY, null);

        URL url = null;

        if(configurationOptionStr == null) {

            url = Loader.getResource(DEFAULT_XML_CONFIGURATION_FILE);
            if(url == null) {
                url = Loader.getResource(DEFAULT_CONFIGURATION_FILE);
            }

        } else {

            try {

                url = new URL(configurationOptionStr);

            } catch (MalformedURLException ex) {

                url = Loader.getResource(configurationOptionStr);
            }
        }

        LogManager.setRepositorySelector(repositorySelector,null);

        if(url != null) {
            LogLog.debug("Using URL ["+url+"] for automatic log4j configuration.");
            try {

                OptionConverter.selectAndConfigure(url, configuratorClassName, LogManager.getLoggerRepository());

            } catch (NoClassDefFoundError e) {
                LogLog.warn("Error during default initialization", e);
            }

        } else {
            LogLog.debug("Could not find resource: ["+configurationOptionStr+"].");
        }

        PhLogger.setInitializationStatus(true);

    }
}
