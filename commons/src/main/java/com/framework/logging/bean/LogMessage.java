package com.framework.logging.bean;


public enum LogMessage {
    

    PH_COLLECTOR_UP("Collector up"),
    PH_WIN_AGENT_UP("Windows Agent up"),
    PH_SAAS_OP_COLLECTOR_UP("SaaS: collector up"),

    PH_COLLECTOR_DOWN("Collector down"),
    PH_WIN_AGENT_DOWN("Windows Agent down"),
    PH_SAAS_OP_COLLECTOR_DOWN("SaaS: collector down"),
    
    PH_COLLECTOR_EVENT_ARRIVAL_DELAYED("Collector event arrival delayed"),
    PH_COLLECTOR_EVENT_ARRIVAL_OK("Collector event arrival OK"),
    PH_COLLECTOR_EVENT_STORE_DELAYED("Collector event store delayed"),
    PH_COLLECTOR_EVENT_STORE_OK("Collector event store OK"),
    
    PH_COLLECTOR_CLOCK_SKEW("Collector clock skew"),

    PH_AUDIT_COLLECTOR_EVENT_BUFFER_HIGH("Collector event buffer size crossed high threshold"),
    PH_AUDIT_COLLECTOR_EVENT_BUFFER_LOW("Collector event buffer size fell below low threshold"),

    // Worker
    PH_WORKER_UP("Worker up"),
    PH_WORKER_DOWN("Worker down"),
    
    // Report Server
    PH_REPORT_SERVER_UP("Report Server up"),
    PH_REPORT_SERVER_DOWN("Report Server down"),
    
    /**
     * Audit Events
     * 
     */
    // audit code
    PH_AUDIT_USER_LOGIN_SUCCESS("User login successful"),
    PH_AUDIT_USER_LOGIN_FAILURE("User login failed"),
    PH_AUDIT_USER_SUED("User used su"),
    PH_AUDIT_USER_LOGOFF("User logged off"),
    PH_AUDIT_USER_SESSION_TIMEOUT("User logged off due to session timeout"),
    PH_AUDIT_ACCOUNT_LOCKED("Account locked"),
    PH_AUDIT_ACCOUNT_UNLOCKED("System user account unlocked"),
    PH_AUDIT_INACTIVE_USER_LOGIN("An inactive user tried to login"),
    PH_AUDIT_SVC_LOGIN_SUCCESS("Service login successful"),
    PH_AUDIT_SVC_LOGIN_FAILURE("Service login failed"),
    PH_AUDIT_SVC_LOGOFF("Service logged off"),
    PH_AUDIT_SVC_SESSION_TIMEOUT("Service logged off due to session timeout"),
    PH_AUDIT_OBJECT_CREATED("Object created"),
    PH_AUDIT_OBJECT_DELETED("Object deleted"),
    PH_AUDIT_OBJECT_UPDATED("Object updated"),
    PH_AUDIT_WS_COMM("Web service communication"),
    PH_AUDIT_DATA_PURGE("Data purge"),
    PH_AUDIT_CI_QUOTE_EXCEEDED("Config item quote exceeded"),
    PH_AUDIT_QUERY_START("Started a query"),
    PH_AUDIT_QUERY_STOP("Stopped a query"),
    PH_AUDIT_QUERY_SCHEDULED("Scheduled a query"),
    PH_AUDIT_REPORT_BUNDLE_SCHEDULE("Scheduled a report bundle"),
    PH_AUDIT_REPORT_SCHEDULED("Report Scheduled"),
    PH_AUDIT_MALWARE_DATA_UPDATED("Malware data updated"),
    PH_AUDIT_MALWARE_DATA_DELETED("Malware data deleted"),
    PH_AUDIT_PASSWORD_CHANGED("User changed password"),
    PH_AUDIT_USER_NAME_CHANGED("User %1$s in organization %2$s changed user %3$s in organization %4$s full name to %5$s"),
    PH_AUDIT_USER_ROLE_ADDED("User role added"),
    PH_AUDIT_USER_ROLE_DELETED("User role deleted"),
    PH_AUDIT_USER_DEFAULT_ROLE_CHANGED("User %1$s in organization %2$s changed user %3$s default role to %5$s in organization %4$s"),
    PH_AUDIT_USER_ORGANIZATION_ROLE_ENABLED("User %1$s in organization %2$s enabled user %3$s role to %5$s in organization %4$s"),
    PH_AUDIT_USER_ORGANIZATION_ROLE_CHANGED("User %1$s in organization %2$s changed user %3$s role to %5$s in organization %4$s"),
    PH_AUDIT_USER_ORGANIZATION_ROLE_REMOVED("User %1$s in organization %2$s removed user %3$s role %5$s in organization %4$s"),
    PH_AUDIT_USER_ADDED_TO_GROUP("User %1$s in organization %2$s added user %3$s in organization %4$s to the group %5$s"),
    PH_AUDIT_USER_DELETED_FROM_GROUP("User %1$s in organization %2$s deleted user %3$s in organization %4$s from the group %5$s"),
    PH_AUDIT_DEVICE_MERGED_BY_IP_WITH_DIFF_NAME("Device merged by IP with different device name"),
    PH_AUDIT_DEVICE_MAINTENANCE_STARTED("Device maintenance started"),
    PH_AUDIT_DEVICE_MAINTENANCE_ENDED("Device maintenance ended"),
    PH_AUDIT_DEVICE_DISCOVERY_ITEM_CHANGED("Device attribute changed after discovery"),
    PH_AUDIT_DEVICE_ADDED("New device created in CMDB"),
    PH_AUDIT_DEVICE_DELETED("Device deleted from CMDB"),
    
    PH_AUDIT_USER_ADDED("New user created in CMDB"),
    PH_AUDIT_USER_UPDATED("User updated in CMDB"),
    PH_AUDIT_USER_DELETED("User removed from CMDB"),
    PH_AUDIT_GROUP_DELETED("Group removed from CMDB"),
    PH_AUDIT_GROUP_CREATED("New group created in CMDB"),
    PH_AUDIT_TUNNEL_OPEN("Open tunnel request sent to backend."),
    PH_AUDIT_TUNNEL_CLOSE("Close tunnel request sent to backend."),
    
    PH_AUDIT_EXPORT_REPORT_START("Started report export"),
    PH_AUDIT_EXPORT_REPORT_END("Finished report export"),
    
    PH_AUDIT_INCIDENT_MISSED("An incident was missed"),
    
    PH_AUDIT_DEV_MON_JOB_STATUS_CHANGE("Job status of monitoring device changed"),
    
    PH_AUDIT_DEV_MON_JOB_NOT_STARTED("Job of monitoring device not start"),
    
    PH_AUDIT_DEVICE_STOP_MONITORING("No more event is sent on device"),
    
    PH_AUDIT_DOMAIN_NAME_CHANGED("User changed domain name"),

    PH_AUDIT_DEANON_REQUEST("De-anonymization Request"),
    PH_AUDIT_DEANON_APPROVE("De-anonymization Approved"),
    PH_AUDIT_DEANON_DENY("De-anonymization Denied"),


    PH_AUDIT_RULE_ACTIVATION_REQUEST("Rule Activation Request"),

    PH_AUDIT_RULE_DEACTIVATION_REQUEST("Rule Deactivation Request"),

    PH_AUDIT_REPORT_SCHEDULE_REQUEST("Report Schedule Request"),

    PH_AUDIT_REMEDIATION_REQUEST("Incident Remediation Request"),

    PH_AUDIT_RULE_ACTIVATION_APPROVE("Rule Activation Approved"),

    PH_AUDIT_RULE_DEACTIVATION_APPROVE("Rule Deactivation Approved"),

    PH_AUDIT_REPORT_SCHEDULE_APPROVE("Report Schedule Approved"),

    PH_AUDIT_REMEDIATION_APPROVE("Incident Remediation Approved"),

    PH_AUDIT_RULE_ACTIVATION_DENY("Rule Activation Denied"),

    PH_AUDIT_RULE_DEACTIVATION_DENY("Rule Deactivation Denied"),

    PH_AUDIT_REPORT_SCHEDULE_DENY("Report Schedule Denied"),

    PH_AUDIT_REMEDIATION_DENY("Incident Remediation Denied"),

    //Content update
    PH_AUDIT_CONTENT_UPGRADE_START("Content Update started"),
    PH_AUDIT_CONTENT_UPGRADE_COMPLETE("Content Update finished"),
    PH_AUDIT_CONTENT_DOWNLOAD_FAILED("Content Download failed"),
    PH_AUDIT_COLLECTOR_CONTENT_UPDATE_SUCCESS("Collector Content Update succeeded"),
    PH_AUDIT_COLLECTOR_CONTENT_UPDATE_FAILED("Collector Content Update failed"),
    PH_AUDIT_WORKER_CONTENT_UPDATE_SUCCESS("Worker Content Update succeeded"),
    PH_AUDIT_WORKER_CONTENT_UPDATE_FAILED("Worker Content Update failed"),

    // Incident
    PH_AUDIT_CASE_CREATED("Case Created"),
    PH_AUDIT_CASE_CLOSED("Case Closed"),
    PH_AUDIT_CASE_UPDATED("Case Updated"),

    PH_AUDIT_INCIDENT_USER_CLEAR("Incident User Cleared"),
    PH_AUDIT_INCIDENT_SYS_CLEAR("Incident System Auto-Cleared"),

    PH_AUDIT_INTEGRATION_POLICY_EXECUTED("Integration Policy Executed"),
    PH_AUDIT_NOTIF_POLICY_EXECUTED("Notification Policy Executed"),
    PH_AUDIT_ONDEMAND_REMEDIATION_EXECUTED("Ondemand Remediation Executed"),

    PH_AUDIT_DASHBOARD_SHARED("Dashboard folder shared"),
    PH_AUDIT_QUERY_COMPLETED("Query completed"),
    PH_AUDIT_QUERY_FAILED("Query failed"),
    PH_AUDIT_REPORT_BUNDLE_COMPLETED("Report bundle completed"),
    PH_AUDIT_REPORT_BUNDLE_FAILED("Report bundle failed"),

    PH_AUDIT_DASHBOARD_EDIT_OWNER("Edit Shared dashboard owner"),

    //Rule Status
    PH_AUDIT_RULE_ACTIVATED("Rule activated"),
    PH_AUDIT_RULE_DEACTIVATED("Rule de-activated"),
    // Audit Agent
    //
    PH_AUDIT_AGENT_INSTALLED("Agent is installed"),
    PH_AUDIT_AGENT_UNINSTALLED("Agent has been uninstalled"),
    PH_AUDIT_AGENT_STARTED("Agent is in initilization"),
    PH_AUDIT_AGENT_RUNNING("Agent is running"),
    PH_AUDIT_AGENT_STOPPED("Agent stopped"),
    PH_AUDIT_AGENT_NOTRESPONDING("Agent is disconnected"),
    PH_AUDIT_AGENT_DISABLED("Agent is disabled"),

    PH_AUDIT_UPLOAD_WINDOWS_AGENT_IMAGE("Upload windows agent installation image"),
    PH_AUDIT_DOWNLOAD_WINDOWS_AGENT_IMAGE("Download windows agent installation image"),
    PH_AUDIT_UPLOAD_LINUX_AGENT_IMAGE("Upload linux agent installation image"),
    PH_AUDIT_DOWNLOAD_LINUX_AGENT_IMAGE("Download linux agent installation image"),
    PH_AUDIT_UPLOAD_COLLECTOR_AGENT_IMAGE("Upload collector installation image"),
    PH_AUDIT_DOWNLOAD_COLLECTOR_AGENT_IMAGE("Download collector installation image"),

    PH_DEV_MON_CMDB_DISK_FULL_HIGH_THRESHOLD("CMDB Disk Usage reached high threshold."),
    PH_DEV_MON_CMDB_DISK_FULL_LOW_THRESHOLD("CMDB Disk Usage reached low threshold."), 
    PH_AUDIT_CMDB_DISK_PRUNE_SUCCESS("CMDB free Disk fell below the low threshold and prune was successful"),
    PH_AUDIT_CMDB_DISK_PRUNE_FAILED("CMDB free Disk fell below the low threshold and failed to prune disk"),

    // notification action result
    PH_INCIDENT_ACTION_STATUS("Record incident notification action result"),
    PH_REPORT_ACTION_STATUS("Record report notification action result"),
    
    //#devices exceed maximum defined in license
    PH_MAX_DEVICES_EXCEEDED("Maximum devices in CMDB exceeded system quota"),
    PH_MAX_DEVICES_LIMIT_REACHED("Maximum devices in CMDB reached the limit of system quota"),
    PH_DEVICE_NOT_ADDED("Unable to add new device since maximum devices in CMDB exceeded system quota"),

    PH_AUDIT_DEVICE_STATUS_CHANGED("Audit status of device in CMDB changed"),
    PH_AUDIT_DEVICE_UNMANAGED("Audit unmanaged devices in CMDB"),
    
    //LDAP delete user
    PH_LDAP_MERGE_DELETE_OBSOLETE_USER("Delete obsolete LDAP user from CMDB during LDAP merge"),
    PH_AUDIT_GENERIC("Audit"),

    PH_APP_SERVER_PERF_DATA("Method took longer than 500ms to finish."),
    
    PH_AUDIT_DEFAULT_PWD_MATCH("Default password matches for the same composite key (Vendor, Model, Access method, User Name, Password)  "),
 
    PH_AUDIT_DISCOVERY(" User starts discovery"),
    
    // 
    PH_AUDIT_REPORT_SERVER_LICENSE_EXPIRED("Report server license expired."),
    PH_AUDIT_REPORT_SERVER_LICENSE_TO_EXPIRE("Report server license is about to expire."),
    PH_AUDIT_REPORT_SERVER_LICENSE_REMOVED("Report server license removed."),

    PH_AUDIT_CMDB_EC2_DEVICE_DELETED("Terminated Ec2 device deleted from CMDB."),

    // Performance Events
    //
    PH_DEV_MON_LOG_ALL_DEVICE_DELAY_HIGH("Log receipt delay for all devices from a collection point crossed high water mark"), 
    PH_DEV_MON_LOG_ALL_DEVICE_DELAY_LOW("Log receipt delay for all devices from a collection point fell below low water mark"),
    PH_DEV_MON_LOG_DEVICE_DELAY_HIGH("Log receipt delay for a single device crossed high water mark"), 
    PH_DEV_MON_LOG_DEVICE_DELAY_LOW("Log receipt delay for a single device fell below water mark"), 
    PH_DEV_MON_PERFMON_ALL_DEVICE_DELAY_HIGH("Performance monitoring delay for all devices from a collection point crossed high water mark"), 
    PH_DEV_MON_PERFMON_ALL_DEVICE_DELAY_LOW("Performance monitoring delay for all devices from a collection point fell below low water mark"), 
    PH_DEV_MON_PERFMON_DEVICE_DELAY_HIGH("All performance metrics delay for a single device crossed high water mark"), 
    PH_DEV_MON_PERFMON_DEVICE_DELAY_LOW("Some performance metric delay for a single device fell below water mark"),
    PH_DEV_MON_PERFMON_JOB_DELAY_HIGH("A performance metric delay for a single device crossed high water mark"), 
    PH_DEV_MON_PERFMON_JOB_DELAY_LOW("A performance metric delay for a single device fell below water mark"), 

    /**
     * Risk Score 
     */
    PH_AUDIT_RISK_INCREASE_MED("Risk score increased to Medium"),
    PH_AUDIT_RISK_INCREASE_HIGH("Risk score increased to High"),
    PH_AUDIT_RISK_DECREASE_LOW("Risk score decreased to Low"),
    PH_AUDIT_RISK_DECREASE_MED("Risk score decreased to Medium"),

    
    
    /**
     * Warning Messages
     * 
     * 
     */
    // Data not found
    PH_APPSERVER_OBJECT_NOT_FOUND("Can't find the specified object"),
    
    // Notification Warning
    PH_APPSERVER_NOTIFIER_WARN("Notification warning"),
    
    // JMS size monitor
    PH_APPSERVER_JMS_QUEUE_SIZE_WARNING("Warning: JMS queue is too large "),
    
    PH_APPSERVER_LICENSE_TYPE_WARNING("Warning: license type is not support"),
    
    PH_APPSERVER_RESOURCE_BUNDLE_WARNING("Warning: could not be found in localization resource bundle"),
    
    PH_APPSERVER_LICENSE_LOADING_RETRY("Retry Loading license"),
    
    /**
     * Error Messages
     * 
     */
    // Database error
    //
    PH_APPSERVER_DB_QUERY_ERROR("Error occurred during database query"),
    PH_APPSERVER_DB_DATA_ERROR("Data error found in database"),
    PH_APPSERVER_DB_UPDATE_ERROR("Updating data error found in database"),
    PH_APPSERVER_DB_DELETE_ERROR("Deleting data error found in database"),
    PH_APPSERVER_DB_CONNECTION_CLOSE_ERROR("Error occurred during database connection close"),
    // Query submit / result read error
    PH_APPSERVER_REALTIME_QUERY_ERROR("Cannot start real time query"),
    
    PH_APPSERVER_QUERY_RUN_ERROR("Running Query error"),
    PH_APPSERVER_QUERY_STOP_ERROR("Cannot stop query"),
    PH_APPSERVER_QUERY_DELETE_ERROR("Cannot delete query"),
    PH_APPSERVER_QUERY_RESULT_PARSER_ERROR("Query result parsing error"),
    PH_APPSERVER_QUERY_RESULT_RETRIEVE_ERROR("Query result retrieval error"),

    PH_APPSERVER_QUERY_EXPORT_ERROR("Report exporting error"),

    // Collector Error
    //
    PH_APPSERVER_COLLECTOR_LICENSE_ERROR("Collector license error"),
    PH_APPSERVER_COLLECTOR_STATUS_ERROR("Collector status error"),
    PH_APPSERVER_COLLECTOR_INFO_ERROR("Collector information error"),
    
    // Communication error
    PH_APPSERVER_WS_COMM_ERROR("Web service communication error"),
    PH_APPSERVER_SOCKET_COMM_ERROR("Socket communication error"),
    PH_APPSERVER_NOTIFIER_ERROR("Notifier error"),
    PH_APPSERVER_SMIME_ENCRYPTED_ERROR("S/MIME encrypted email content error"),
    PH_APPSERVER_SMIME_NOT_FOUND_PUBLIC_KEY_ERROR("Cannot find the email certificate for S/MIME"),

    // File related error
    PH_APPSERVER_FILE_NOT_FOUND("Cannot find the specified file"),
    PH_APPSERVER_FILE_READ_ERROR("Cannot read from the specified file"),
    PH_APPSERVER_FILE_WRITE_ERROR("Cannot write to the specified file"),
    PH_APPSERVER_FILE_SYSTEM_ERROR("File system error"),

    // Rule Error
    PH_APPSERVER_RULE_ACTIVE_ERROR("Rule Activiation Error"),
    PH_APPSERVER_RULE_UPDATE_ERROR("Rule Update Error"),
    PH_APPSERVER_RULE_CLONE_ERROR("Rule Clone Error"),
    PH_APPSERVER_RULE_IMPORT_ERROR("Rule Import Error"),
    // Elastic Error
    PH_APPSERVER_ELASTIC_UPDATE_WARN("Elastic Update Warn"),
    PH_APPSERVER_ELASTIC_UPDATE_FAILED("Elastic Update Failed"),

    // XML parsing error
    PH_APPSERVER_XML_PARSE_ERROR("XML parsing error"),

    // import error
    PH_APPSERVER_DATA_IMPORT_ERROR("Data import error"),
    PH_FORTISOAR_DATA_IMPORT_ERROR("Can't import playbooks/connectors from FortiSOAR"),
    PH_FORTISOAR_PLAYBOOK_EXECUTION_ERROR("Can't execute playbook in FortiSOAR"),
    PH_FORTISOAR_CONNECTOR_EXECUTION_ERROR("Can't execute connector action in FortiSOAR"),

    // Misc error
    PH_APPSERVER_PDF_BUILDER_ERROR("PDF builder error"),
    
    // Discover Error
    PH_APPSERVER_DISCOVERY_RESULT_ERROR("Discovery result process error"),
    
    PH_APPSERVER_WORKER_PROVISION_FAILED("Phoenix worker provision failed"),
    
    // Notification Error
    PH_APPSERVER_NOTIFICATION_ERROR("Notification Error"),
    PH_APPSERVER_NOTIFICATION_UPDATE_ERROR("Notification Update Error"),
    
    
    // Schedule error
    PH_APPSERVER_SCHEDULE_ERROR("Schedule error"),
    PH_APPSERVER_SCHEDULE_UPDATE_ERROR("Schedule Update Error"),
    
    
    PH_APPSERVER_REMEDY_ERROR("Remedy error"),
    
    // Incident Error
    PH_APPSERVER_INCIDENT_UPDATE_WARN("Incident Update Warn"),
    PH_APPSERVER_INCIDENT_UPDATE_FAILED("Incident Update Failed"),
    PH_APPSERVER_INCIDENT_NOTIFY_ERROR("Incident Notify Error"),

    PH_APPSERVER_INCIDENT_TREND_QUERY_ERROR("Incident Trend Query Error"),

    // Log Integrity
    PH_APPSERVER_LOG_INTEGRITY_ERROR("Log integrity error"),
    PH_APPSERVER_LOG_UPDATE_AUDIT_ERROR("Update Audit Log error"),

    // Parser Error
    PH_APPSERVER_PARSER_IMPORT_ERROR("Import parser error"),
    PH_APPSERVER_PARSER_UPDATE_ERROR("Parser update error"),
    
    // Report Error
    PH_APPSERVER_REPORT_UPDATE_ERROR("Report update error"),
    PH_APPSERVER_REPORT_BUNDLE_PRINT_ERROR("Report run error"),

    // Watch List error
    PH_APPSERVER_WATCHLIST_UPDATE_ERROR("Watch List updating Error"),
    PH_APPSERVER_WATCHLIST_IMPORT_ERROR("Error importing watch List"),
    PH_APPSERVER_WATCHLIST_IMPORT_WARN("Importing watch List warn"),
    PH_APPSERVER_NO_WATCHLIST_SELECTED_WARN("No watch list selected for entry warn"),
    // Data Robust error
    PH_APPSERVER_DATA_ROBUST_INFO_ERROR("Data Robust Info Error"),

    // CMDB Report Error
    PH_APPSERVER_CMDB_REPORT_IMPORT_ERROR("Importing CMDB Report Error"),
    PH_APPSERVER_CMDB_REPORT_EXPORT_ERROR("Exporting CMDB Report Error"),
    PH_APPSERVER_CMDB_REPORT_EXPORT_WARN("Exporting CMDB Report Warn"),
    PH_APPSERVER_CMDB_REPORT_QUERY_ERROR("Querying CMDB Report Error"),
    PH_APPSERVER_CMDB_REPORT_DATA_ERROR("CMDB Report Data Error"),
    PH_APPSERVER_CMDB_REPORT_TYPE_ERROR("CMDB Report Type Error"),

    PH_APPSERVER_CMDB_QUERY_TREND_ERROR("CMDB Report Trend Query Error"),

    // Condition Parsing Error
    PH_APPSERVER_PARSING_CONSTRAINT_ERROR("Constraint Parsing Error"),

    // Dashboard Error
    PH_APPSERVER_DASHBOARD_DATA_ERROR("Dashboard Data Error"),

    PH_APPSERVER_DASHBOARD_WIDGET_ERROR("Dashboard Widget Error"),

    //Group Error
    PH_APPSERVER_GROUP_DATA_ERROR("Group Data Error"),

    // System Configuration Error
    PH_APPSERVER_SYSCONFIG_GET_ERROR("Error getting system configuration"),
    PH_APPSERVER_PERFMON_TASK_ERROR("Performance Monitoring Task Error"),
    PH_APPSERVER_GET_MAX_CONFIG_ITEM_COUNT_ERROR("Error occurred getting max system configuration item count"),
    PH_APPSERVER_GET_MAX_CONFIG_AGENT_COUNT_ERROR("Error occurred getting max system configuration agent count"),

    // RBAC Error
    //
    PH_APPSERVER_RBAC_ERROR("RBAC Error"),

    // Testing Rule Error
    PH_APPSERVER_RULE_TEST_ERROR("Error debugging rule"),

    // Sync update config for perf monitoring and event pulling
    PH_APPSERVER_SYNC_UPDATE_CONFIG_ERROR("Error syncing update config"),

    // Beaconing Service
    PH_APPSERVER_BEACON_WEB_SERVER_ERROR("Beaconing Web Server Error"),
    PH_APPSERVER_BEACON_REGISTER_ERROR("Beaconing Register Error"), 
    PH_APPSERVER_BEACON_SERVER_ERROR("Beaconing Server Error"),
    PH_APPSERVER_BEACON_LIB_ERROR("Beaconing library Error"),

    // Exporting data
    PH_APPSERVER_EXPORT_ERROR(""),
    PH_APPSERVER_NETSEGMENT_EXPORT_ERROR("Error exporting network segment report"),
    PH_APPSERVER_REPORT_EXPORT_ERROR("Error exporting report"),
    PH_APPSERVER_AUDIT_REPORT_EXPORT_ERROR("Error exporting audit data"),
    PH_APPSERVER_EVENTDB_EXPORT_ERROR("Error exporting event DB data"),
    PH_APPSERVER_TICKET_EXPORT_ERROR("Error exporting incident ticket"),
    PH_APPSERVER_OPENPROXY_EXPORT_ERROR("Error exporting open proxy data"),
    PH_APPSERVER_IDENTIYLOCATION_EXPORT_ERROR("Error exporting identity location"),
    PH_APPSERVER_USERAGENT_EXPORT_ERROR("Error exporting user agent"),    
    PH_APPSERVER_WATCHLIST_EXPORT_ERROR("Error exporting watch List"),
    PH_APPSERVER_COMMONPWD_EXPORT_ERROR("Error exporting common password data"),
    
    // IOC Integration Error
    //
    PH_APPSERVER_FORTIGUARD_CONNECT_ERROR("FortiGuard Connection Error"),
    PH_APPSERVER_FORTIGUARD_IOC_INTEGRATION_ERROR("FortiGuard IOC Integration Error"),

    PH_APPSERVER_IMAGE_UPLOAD_FAILED("Upload image file failed"),

    // Malware Update Error
    PH_APPSERVER_EXT_THREAT_INTEL_UPDATE_ERROR("Updating Malware Data Error"),
    PH_APPSERVER_EXT_THREAT_INTEL_DOWNLOAD_ERROR("Downloading Malware Data Error"),
    PH_APPSERVER_EXT_THREAT_INTEL_PARSE_ERROR("Error parsing Malware Data"),

    // Integration Error
    PH_APPSERVER_INTEGRATION_WARN("Integration Warning"),
    PH_APPSERVER_INTEGRATION_ERROR("Integration Error"),
    PH_APPSERVER_OUT_INTEGRATION_ERROR("Outbound Integration Error"),
    PH_APPSERVER_IN_INTEGRATION_ERROR("Inbound Integration Error"),

    // License Error
    PH_APPSERVER_LICENSE_EXPIRY_ERROR("License Expiration Error"),
    PH_APPSERVER_LICENSE_VALIDATION_ERROR("Error validating license expiration"),
    PH_APPSERVER_LICENSE_LOADING_ERROR("Error Loading license"),
    
    
    // Calculation of Risk Score
    //
    PH_APPSERVER_RISKSCORE_CALCULATE_ERROR("Error calculating risk score"),

    // Servlet Error
    PH_APPSERVER_SERVLET_ERROR("Servlet error"),
    PH_APPSERVER_REST_ERROR("REST error"),
    PH_APPSERVER_REST_H5_ERROR("HTML5 REST error"),

    // SVN Error
    //
    PH_APPSERVER_SVN_ERROR("SVN Repository Error"),

    // SVN Delete
    //
    PH_AUDIT_CMDB_FILE_DELETE("SVN Repository file deleted"),
    PH_AUDIT_CMDB_ALL_FILE_DELETE("SVN Repository all files deleted"),
    PH_AUDIT_CMDB_ALL_FILE_DELETE_VIA_DEVICE("A device delete caused all files delete in SVN"),
    PH_AUDIT_CMDB_ALL_FILE_DELETE_VIA_COLLECTOR("A collector delete caused all files delete in SVN"),
    PH_AUDIT_CMDB_ALL_FILE_DELETE_VIA_ORG("An org delete caused all files delete in SVN"),


    // System Error
    PH_APPSERVER_SYS_APPLICATION_ERROR("System Application Server Error"),
    PH_APPSERVER_SYS_DATA_UPDATE_ERROR("System Data Update Error"),


    // Security Error
    PH_APPSERVER_SECURITY_ERROR("System Security Data Error"),

    PH_APPSERVER_JOB_DISTRIBUTE_ERROR("Error distributing performance monitoring jobs to workers"),

    // Linux Agent Error
    PH_APPSERVER_LINUX_AGENT_UPDATE_ERROR("Linux Agent Updating Error"),
    PH_APPSERVER_LINUX_AGENT_PASSWORD_WARN("Cannot decrypt agent password"),

    PH_APPSERVER_AGENT_UPDATE_ERROR("Agent Status Updating Error"),
    
    PH_APPSERVER_AGENT_TEMPLATE_CONFILICT_ERROR("Agent template confilcts with others"),
    PH_APPSERVER_AGENT_TEMPLATE_MERGING_ERROR("Agent Templates Merging Error "),

    PH_MAX_FINS_AGENT_EXCEEDED("Maximum FINS exceeded the license quota"),

    // HDFS Setting error
    PH_APPSERVER_HDFS_SETTING_ERROR("HDFS setting error"),
    
    // Ldap role mapping error
    PH_APPSERVER_LDAP_ROLE_MAPPING_ERROR("LDAP groups Role Mapping Error"),

    // Storage deploy error
    PH_APPSERVER_STORAGE_SETTING_ERROR("Storage setting error"),

    // Generic error
    PH_APPSERVER_GENERIC_ERROR("Unknown Error"),
    PH_APPSERVER_GENERIC_WARN("Generic Warn"),
    PH_APPSERVER_GENERIC_INFO("Generic Info"),
    PH_APPSERVER_GENERIC_DEBUG("Generic Debug"),
    /**
     *  PDF customize error record
     *  @Author Joe Qiao
     */
    PH_APPSERVER_CUSTOMIZE_BUILD_CHART_ERROR("Customize Build Chart Error"),
    PH_APPSERVER_CUSTOMIZE_BUILD_TABLE_ERROR("Customize Build Table Error"),
    PH_APPSERVER_CUSTOMIZE_BUILD_SVG_ERROR("Customize Build SVG Error"),
    PH_APPSERVER_CUSTOMIZE_BUILD_REPORT_ERROR("Customize Build Report Error"),
    PH_APPSERVER_CUSTOMIZE_BUILD_SECTION_ERROR("Customize Build SECTION Error"),
    PH_APPSERVER_CUSTOMIZE_PARSE_ERROR("Customize Parse Error"),
    PH_APPSERVER_CUSTOMIZE_BUILD_ELEMENT_ERROR("Customize Build ELEMENT Error"),
    PH_APPSERVER_DRREPORT_READ_CONFIG_ERROR("DRReport read configuration Error"),
    PH_APPSERVER_CUSTOMIZE_CONTEXT_NONE_ERROR("Customize Report missing user configuration Error"),
    PH_APPSERVER_DEVICE_CONFIG_ERROR("Export Report Device Configuration error"),
    PH_SYS_CUSTOMIZE_TIMEOUT("Customize Build Timeout Error"),

    PH_APPSERVER_CUSTOMIZE_EXPORT_REPORT_SKIP_ERROR("Exporting Report Skipped"),
    
    //Jira
    PH_APPSERVER_JIRA_FIELD_ERROR("Jira Fields Getting Error"),

    /**
     * Next is what Xin does. 
     * 
     */
    //escape string Error
    PH_APPSERVER_QUERY_STRING_ESCAPE_ERROR("Can't find close escape string"),
    // report Error
    PH_APPSERVER_REPORT_DEVICE_COMPONENT_SN_ERROR("Device component serial number report Error"),
    PH_APPSERVER_REPORT_DEVICE_SN_ERROR("Device server serial number report Error"),
    PH_APPSERVER_REPORT_DEVICE_DETAIL_ERROR("Device detail report Error"),
    PH_APPSERVER_REPORT_DEVICE_SUMMARY_ERROR("Device summary report Error"),
    PH_APPSERVER_REPORT_IDENTITY_AND_LOCATION_ERROR("Identity and location report Error"),
    PH_APPSERVER_REPORT_COMPILE_ERROR("Compile report to file error"),
    PH_APPSERVER_REPORT_FAILED_BLOCK_SUMMARY_ERROR("Get failed blocks error"),
    PH_APPSERVER_REPORT_LOG_FILE_SUMMARY_ERROR("Get log files error"),
    PH_APPSERVER_REPORT_TICKET_SUMMARY_ERROR("Get tickets error"),
    PH_APPSERVER_REPORT_USER_SUMMARY_ERROR("Get users error"),
    PH_APPSERVER_REPORT_FIRE_TRIGGER_EVENT_ERROR("Fire trigger events error"),
    //task Error
    PH_APPSERVER_TASK_UPDATE_ERROR("Update task Error"),
    PH_APPSERVER_TASK_GET_ERROR("Get task Error"),
    PH_APPSERVER_TASK_CREATE_ERROR("Create task Error"),

    //report template
    PH_APPSERVER_REPORT_TEMPLATE_GENERATE_PDF_ERROR("Report template generate PDF Error"),
    PH_APPSERVER_REPORT_TEMPLATE_PDF_SUMMARY_ERROR("Report template create PDF summary Error"),
    PH_APPSERVER_REPORT_TEMPLATE_INIT_IMAGE_ERROR("Report template init image Error"),
    PH_APPSERVER_REPORT_TEMPLATE_INIT_PARM_ERROR("Report template init parameter Error"),
    //jms Error
    PH_APPSERVER_NOTIFICATION_JMS_CONNECTION_ERROR("Create JMS connection Error"),

    //bean helper Error
    PH_APPSERVER_BEAN_REF_CHECK_WARN("Check entity bean reference Warn"),
    PH_APPSERVER_BEAN_TO_VALUE_ERROR("Entity bean to property value map Error"),
    PH_APPSERVER_BEAN_TO_XML_ERROR("Generating XML from Entity Error"),
    PH_APPSERVER_BEAN_VALUE_TO_BEAN_ERROR("Set value for Entity bean Error"),
    PH_APPSERVER_BEAN_SYNC_PROPERTIES_ERROR("Entity bean sync properties Error"),
    PH_APPSERVER_BEAN_COMPARE_PROPERTIES_ERROR("Compare properties Error"),
    //service starter Error
    PH_APPSERVER_FRAMEWORK_SHUTDOWN_SERVICE_STARTER_WARN("Cannot shutdown service starter Warn"),
    PH_APPSERVER_FRAMEWORK_RUN_THREAD_ERROR("Run thread Error"),
    PH_APPSERVER_FRAMEWORK_SERVICE_MISSED_WARN("Cannot find service Warn"),
    PH_APPSERVER_FRAMEWORK_SECURITY_CHECK_LICENSE_WARN("Check license warn"),
    PH_APPSERVER_FRAMEWORK_SECURITY_INIT_SYSTEM_ERROR("Initializing Phoenix Caching system failed"),
    PH_APPSERVER_FRAMEWORK_REGISTER_ERROR("Register error"),
    PH_APPSERVER_FRAMEWORK_SECURITY_GET_RS_EXPIRATION_ERROR("Get RS expiration error"),
    PH_APPSERVER_FRAMEWORK_SECURITY_GET_ENTITY_MANAGER_ERROR("Cannot get EntityManager error"),
    PH_APPSERVER_FRAMEWORK_LOAD_GEO_DATA_ERROR("Load Geo Data error"),
    //find exist user
    PH_APPSERVER_UPDATER_FIND_EXIST_USER_BY_NOTHING_ERROR("Finding existing user by nothing"),

    //phoenix configuration
    PH_APPSERVER_REPORT_GET_PH_CONFIG_ERROR("Get phoenix configuration error"),

    //task
    PH_APPSERVER_ADMIN_AGENT_UNKOWN_TASK_ID_ERROR("Unkown task ID"),
    PH_APPSERVER_DISCOVERY_RESULT_UNKOWN_TASK_ID_ERROR("Unkown task ID"),

    PH_APPSERVER_DISCOVERY_RESULT_ENCRYPT_XML_ELEMENT_ERROR("Encrypt element in XML Error"),
    PH_APPSERVER_ADMIN_AGENT_GET_UPDATE_FAILED_ERROR("Failed to get update"),
    PH_APPSERVER_ADMIN_CUST_GENERATE_KEY_ERROR("Error happened during key generation"),
//    PH_APPSERVER_WEB_RUN_THREAD_ERROR("Run thread Error"),
    PH_APPSERVER_NOTIFICATION_EMAIL_GET_RESOURCE_FAILED("Get resource failed in email notification"),
    PH_APPSERVER_ADMIN_GET_RESOURCE_FAILED("Get resource failed"),
    PH_APPSERVER_ADMIN_LOCATE_KEY_FAILED("Could not locate key"),
    PH_APPSERVER_ADMIN_RESET_FIELD_FAILED_ERROR("Failed to reset field"),
    PH_APPSERVER_DISCOVERY_CREDENTIAL_DECRYPT_PASSWORD_WARN("Cannot decrypt password warn"),
    PH_APPSERVER_QUERY_CHECK_POLICY_ACTION_WARN("Checking policy actions warn"),
    PH_APPSERVER_EVENT_ATTRIBUTE_BUILD_XML_ERROR("Error building XML content"),
    PH_APPSERVER_DASHBOARD_HTML_BUILD_XML_ERROR("Error building XML content"),
    PH_APPSERVER_TASK_FLEX_RESULT_BUILD_XML_ERROR("Error building XML content"),
    PH_APPSERVER_IOC_TASK_CREATE_FAILED_ERROR("Error creating IOC task"),
    PH_APPSERVER_IOC_LICENSE_CHECK_FAILED_WARN("Warn checking IOC Serice license"),
    PH_APPSERVER_WATCHLIST_ADD_TO_DISTIRBUTED_QUEUE("Error adding watch list to distributed queue"),
    PH_APPSERVER_RULE_DEBUG_INVALID_EVENT_DB_ID_ERROR("Event DB ID missed"),
    PH_APPSERVER_RULE_DEBUG_WORKERS_SETTING_ERROR("Workers settings error for rule"),
    PH_APPSERVER_INTEGRATION_UPDATE_POLICY_WARN("Update policy warn"),
    PH_APPSERVER_INTEGRATION_UPDATE_POLICY_ERROR("Error updating policy"),
    PH_APPSERVER_EAMIL_GENERATE_EVENT_ERROR("Error generating raw event"),
    PH_APPSERVER_EMAIL_PREPARE_DATA_ERROR("Error preparing data"),
    PH_APPSERVER_MONITOR_HEALTH_CONFIG_SET_ERROR("Error setting event receive time of eventPulling config"),
    PH_APPSERVER_MONITOR_AUDIT_PERF_ERROR("Exception during audit performance monitor"),
    PH_APPSERVER_LOGIN_ERROR("Login error"),
    PH_APPSERVER_FLEX_INTERCEPTOR_NO_LOGIN_EXCEPTION_ERROR("No login exception error"),
    PH_APPSERVER_SYSTEM_WINAGENT_REGISTER_WARN("WinAgent not found or not registered warn"),
    PH_APPSERVER_SERVLET_NO_ACCESS_TO_URI_WARN("Has no access to URI warn"),
    PH_APPSERVER_VULNERABILITY_IGNORE_WARN("Vulnerability result was ignored warn"),
    PH_APPSERVER_RBAC_NO_PERMISSION_WARN("No permission warn"),
    PH_APPSERVER_WEBSERVICE_UPDATE_TASK_ERROR("Error updating task"),

    PH_APPSERVER_NOTIFY_COLLECTOR_PASSWORD_CHANGE_ERROR("Error occurred during notifying Super monitor regarding to collector password change."),

    // Integration 
    PH_APPSERVER_INTEGRATION_RAX("Rax Integration"),

    // PreCompute
    PH_APPSERVER_PRECOMPUTE_SCHEDULE_JOB("PreCompute schedule job error"),
    PH_APPSERVER_PRECOMPUTE_DELETE_AGED_RESULT("Deleted aged preCompute query result"),
    PH_APPSERVER_PRECOMPUTE_QUERY_START("PreCompute query start"),
    PH_APPSERVER_PRECOMPUTE_QUERY_RUN_ERROR("PreCompute query run error"),
    //java query server
    PH_JAVA_QUERYSERVER_ERROR("Error occurred in Java Query Server."),
    PH_JAVA_QUERYSERVER_ELASTIC_ERROR("Error occurred in Elasticsearch."),
    PH_JAVA_QUERYSERVER_REDIS_ERROR("Error occurred in Redis."),
    PH_JAVA_QUERYSERVER_QUERYID_ERROR("Unknown or expired Query ID."),
    PH_JAVA_QUERYSERVER_ACTION_UNSUPPORTED_ERROR("Unsupported action."),
    PH_JAVA_QUERYSERVER_QUERY_SYNTAX_ERROR("Query syntax error."),
    PH_JAVA_QUERYSERVER_WARN("Warning from Java Query Server."),
    PH_JAVA_QUERYSERVER_INFO("Generic Info"),

    
    //SSO SAML login
    PH_APPSERVER_SSO_SAML_LOGIN_ERROR("SSO login via SAML error"),

    //Look up table
    PH_APPSERVER_LOOKUP_TABLE_IMPORT_FROM_REPORT_ERROR("Import data from report error"),
    PH_APPSERVER_LOOKUP_TABLE_COPY_DATA_TO_DB_ERROR("Copy data to DB Error"),
    PH_APPSERVER_LOOKUP_TABLE_IMPORT_FROM_CMDB_REPORT_ERROR("Import data from cmdb report error"),
    PH_APPSERVER_LOOKUP_TABLE_IMPORT_FROM_FILE_ERROR("Import data from file error"),
    PH_APPSERVER_INTERNAL_TASK_JOB("AppServer internal task job error"),
    PH_APPSERVER_LOOKUP_TABLE_IMPORT_CONFIG_ERROR("Import lookup table config from script error"),
    PH_APPSERVER_LOOKUP_TABLE_RUN_NOW_IMPORT_FROM_REPORT_ERROR("Run now importing data from report error"),
    //OAuth token
    PH_APPSERVER_OAUTH_TOKEN_ERROR("Get SSLContext error"),
    PH_APPSERVER_OAUTH_REFRESH_TOKEN_ERROR("Refresh oAuth token error"),


    PH_APPSERVER_FSM_INCIDENT_PROCESSING_ERROR("FSM result process error"),


    //FSManager
    PH_APPSERVER_FSM_MANAGER_REGISTRATION_ERROR("Register to FSManager error"),
    PH_APPSERVER_FSM_MANAGER_ERROR("FSManager internal error"),
    PH_APPSERVER_FSM_MANAGER_JMS_ERROR("FSManager JMS Queue error"),
    PH_APPSERVER_MAX_FSM_INSTANCE_EXCEEDED("Maximum instances exceeded system quota"),
    PH_APPSERVER_MAX_FSM_INSTANCE_LIMIT_REACHED("Maximum instances reached the limit of system quota"),
    PH_APPSERVER_FSM_UPDATE_RULE("FSManager update rule."),
    PH_APPSERVER_FSM_INIT_SYS_SERVER_ERROR("FSManager saved ph_sys_server to cache error"),
    PH_APPSERVER_FSM_INCIDENT_PROCESS_QUEUE_ERROR("FSManager save incident into the queue error"),
    PH_APPSERVER_FSM_MANAGER_INCIDENT_JMS_ERROR("FSManagerIncidentQueue processes the incident error"),
    PH_APPSERVER_FSM_MANAGER_INCIDENT_UPDATE_ERROR("FSManager Incident Update Error"),
    //FSInstance
    PH_APPSERVER_FSM_INSTANCE_ERROR("FSInstance internal error"),
    PH_APPSERVER_FSM_INSTANCE_JMS_ERROR("FSInstance JMS Queue error"),
    PH_APPSERVER_FSM_REMOVE_HEALTH_STATUS_ERROR("Remove the health status error"),
    PH_APPSERVER_FSM_UPDATE_HEALTH_STATUS_ERROR("Update the health status error"),
    PH_APPSERVER_FSM_QUERY_HEALTH_STATUS_ERROR("Query the health status error"),
    PH_APPSERVER_FSM_INSTANCE_INIT_HEALTH_ERROR("FSInstance init health status error"),
    PH_APPSERVER_FSM_UPDATE_LICENSE_ERROR("Update the license error"),
    PH_APPSERVER_FSM_UPDATE_SYS_SERVER_ERROR("Update the system server info error"),

    //Security Filter
    PH_APPSERVER_FILTER_INVALID_DOMAIN_ERROR("Invalid domain name error");

    private String message;

    public String getMessage() {
        return message;
    }

    private LogMessage(String message) {
        this.message = message;
    }
}
