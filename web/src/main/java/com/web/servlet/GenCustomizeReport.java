package com.web.servlet;


import com.domain.fileparser.FileReaderHelper;
import com.drreports.core.Manufacture;
import com.drreports.core.Parser;
import com.drreports.core.Sectional;
import com.drreports.impl.ServletManufacture;
import com.drreports.parser.JsonAnnotationParser;
import com.framework.logging.PhLogger;
import com.framework.logging.bean.LogMessage;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 *
 * @author Joe Qiao
 */
@WebServlet(name="generateReport",
        urlPatterns={"/generateReport"})
public class GenCustomizeReport extends HttpServlet {

    private static PhLogger logger = PhLogger.getLogger(GenCustomizeReport.class);
    public static final String TEMPLATE_PATH = "/opt/phoenix/config/dynamicreports/template";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //GenCustomizeReport?file=123
        ServletOutputStream out = response.getOutputStream();
        
        String fileName = request.getParameter("file");
        logger.debug("GenCustomizeReport file=" + fileName);

        if (fileName == null) {
            logger.info("No configuration file is provided to view the report.");
            return;
        }

        Parser<List<Sectional>> parser = null;
        try {
            parser = new JsonAnnotationParser(FileReaderHelper.getResource(TEMPLATE_PATH+File.separator+fileName));
            response.setContentType("application/pdf");
            Manufacture c = new ServletManufacture(parser, out);
            c.manufacture();
        } catch (Exception e) {
            out.print(e.getMessage());
            logger.error(LogMessage.PH_APPSERVER_CUSTOMIZE_PARSE_ERROR,e);
        } finally {
            if (out != null) {
                out.close();
            }
        }
    }
}
