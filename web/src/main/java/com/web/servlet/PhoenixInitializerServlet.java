
package com.web.servlet;

import java.io.File;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

import com.framework.system.SystemContext;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.PropertyConfigurator;

/**
 *
 * @author Joe Qiao
 */
public class PhoenixInitializerServlet extends HttpServlet {
    private static final long serialVersionUID = -8986501958498001931L;

    @Override
    public void init(ServletConfig config) throws ServletException {

        super.init(config);

        config.getServletContext().log("Initializing Phoenix System ...");

        SystemContext.init();

        config.getServletContext().log("Phoenix System ready");

    }

    private void initLog4j(ServletConfig config,String configFile) {
        String log4jConfigFile = config.getInitParameter("log4j-config-file");
        if (StringUtils.isBlank(log4jConfigFile)) {
           // log4jConfigFile = DEFAULT_LOG4J_CONFIG;
        }
        if (new File(configFile).exists()) {
            PropertyConfigurator.configureAndWatch(configFile, 30000L); // 30 sec
        }
    }

    @Override
    public void destroy() {
        super.destroy();
    }
}
