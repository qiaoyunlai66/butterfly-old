package com.joe.qiao.domain.logging;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 25/04/2018.
 */
public enum LogMessage {
    
    PH_APPSERVER_CUSTOMIZE_BUILD_CHART_ERROR("Customize Build Chart Error"),
    PH_APPSERVER_CUSTOMIZE_BUILD_TABLE_ERROR("Customize Build Table Error"),
    PH_APPSERVER_CUSTOMIZE_BUILD_SVG_ERROR("Customize Build SVG Error"),
    PH_APPSERVER_CUSTOMIZE_BUILD_ELEMENT_ERROR("Customize Build ELEMENT Error"),
    PH_APPSERVER_CUSTOMIZE_PARSE_ERROR("Customize Parse Error"),


    PH_APPSERVER_JOE_PROGRAM_GENERIC_ERROR("Joe Program Generic Error"),
    PH_APPSERVER_JOE_PROGRAM_GENERIC_WARN("Joe Program Generic Warn"),
    PH_APPSERVER_JOE_PROGRAM_GENERIC_INFO("Joe Program Generic Info");

    private String message;

    public String getMessage() {
        return message;
    }

    private LogMessage(String message) {
        this.message = message;
    }
}
