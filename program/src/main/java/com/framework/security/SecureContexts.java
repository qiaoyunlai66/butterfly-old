package com.framework.security;

import com.framework.logging.PhLogger;
import org.springframework.cache.CacheManager;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.*;

/**
 * @author mli
 */

public class SecureContexts {

    public final static long BG_PROC_CUST_ID = 9L;
    public final static long SYSTEM_CUST_ID = 0L;
    public final static long SUPER_CUST_ID = 1L;
    public final static long SERVICE_CUST_ID = 2L;
    public final static long SUPER_GLOBAL_ID = 3L;

    public static final String SYSTEM_DOMAIN_NAME = "system";
    public static final String SERVICE_DOMAIN_NAME = "service";
    public static final String SUPER_DOMAIN_NAME = "Super";

    public static final String FSM_MANAGER_ACCOUNT_NAME = "FSManager";

    public static final String ACL = "__acl__";
    public static final String LOGIN_IDENTITY = "__login_identity__";
    public static final String TWOFA_IDENTITY = "__2FA_identity__";
    public static final String SU_IDENTITY = "__su_identity__";
    public static final String LOGGED_FLAG = "__LOGOUT__";
    public static final String SYS_INIT = "__phoenix_sys_init__";

    private static final PhLogger logger = PhLogger.getLogger(SecureContexts.class);

    static final ThreadLocal<Deque<Identity>> threadContext = new ThreadLocal<Deque<Identity>>();
    static final ThreadLocal<RequestContext> sessionContext = new ThreadLocal<RequestContext>();

   // public static final Identity BG_PROC_IDENTITY;
    private static CacheManager cacheManager = null;
//
//    static {
//        BG_PROC_IDENTITY = createIdentity(BG_PROC_CUST_ID, "SYSTEM", IdentityScopeType.Normal, false, null);
//    }

    //private static SecureDataAccess secureDataAccess;
    private static boolean initialized = false;

    static Collection<Long> getSystemDomains() {
        Set<Long> systemDomains = new HashSet<Long>();
        systemDomains.add(SecureContexts.SYSTEM_CUST_ID);
        systemDomains.add(SecureContexts.SERVICE_CUST_ID);
        systemDomains.add(SecureContexts.BG_PROC_CUST_ID);
        systemDomains.add(SecureContexts.SUPER_GLOBAL_ID);
        return systemDomains;
    }
/**
    public static Identity createSecuredIdentity(User u) {
        Identity si = new Identity();
        if (u.getCustId() == SecureContexts.SERVICE_CUST_ID) {
            si.setCustId(u.getEffectiveCustId());
            si.setSvcIdent(true);
            if (u.getCollectorId() != null && u.getCollectorId() > 1) {
                si.setCollectorId(u.getCollectorId());
            }
        } else {
            si.setSvcIdent(false);
            si.setCustId(u.getCustId());
            if (si.getCustId() != SecureContexts.SYSTEM_CUST_ID) {
                si.setCollectorId(getCollectorId(u.getCustId()));
            }
            si.setInstanceAdmin(u.getInstanceAdmin() != null && u.getInstanceAdmin());
        }
        si.setId(u.getId());
        si.setuDomain(u.getDomain());
        if (u.getCustId() == SecureContexts.SYSTEM_CUST_ID) {
            si.setSubject("SYS-" + u.getName().toUpperCase());
        } else {
            si.setSubject(u.getName());
        }

        if (si.getCustId() != SecureContexts.SYSTEM_CUST_ID && (AccessController.isSPMode() || AccessController.isVaWithCollectors())) {
            try {
                if (si.isSvcIdent() && si.getCollectorId() == null) {
                    try {
                        if (!StringUtils.isEmpty(u.getName())) {
                            long collectorId = Long.valueOf(u.getName());
                            if (collectorId > 1) {
                                si.setCollectorId(collectorId);
                            }
                        }
                    } catch (NumberFormatException exp) {

                    }
                }
                if (si.getCustId() == SecureContexts.SUPER_CUST_ID && AccessController.isSPMode() && si.getCollectorId() == null) {
                    si.setMode(IdentityScopeType.Super);
                }
            } catch (Exception exp) {

            }
        }

        si.setFullName(u.getFullName());
        si.setDescription(u.getDescription());
        si.setNaturalId(u.getDn());
        
        
        
        if (u.getPrimaryProfile() != null) {
        	
            si.setPrimaryRole(loadProfileWithDepdences(u.getPrimaryProfile()));
            si.addPrimaryRoleId(u.getPrimaryProfile().getId());
            // si.setPrimaryRoleId(u.getPrimaryProfile().getId());

            if (u.getPrimaryProfile().isFullAdmin()) {
                si.setPlatform(0);
            } else {
                si.setPlatform(u.getPrimaryProfile().getPlatform());
            }
        } else {
            si.setPlatform(0);
        }

        if (CollectionUtils.isNotEmpty(u.getOrgs())) {
            Set<Long> orgIds = new HashSet<Long>();
            for (Domain org : u.getOrgs()) {
                orgIds.add(org.getDomainId());
            }
            si.setOrgIds(orgIds);

            // There is only one org assigned to the user,meaning the user is created in Local 
            //
            if (u.getOrgs().size() == 1) {
                si.setMode(IdentityScopeType.Normal);
            }
        }
        
        si.setLdapGroups(u.getLdapGroups());
        si.setExternalLdapUser(u.isSystemAdmin());
        
        
        Map<Domain, RbacProfile> orgRoleMappings = u.getOrgRoleMap();
        if (orgRoleMappings != null && orgRoleMappings.size() > 0) {
            for (Domain org : orgRoleMappings.keySet()) {
                RbacProfile role = orgRoleMappings.get(org);
                if (role!=null) {
                    si.mapOrgToProfile(org.getDomainId(),loadProfileWithDepdences(role));
                    si.addRoleIdToOrg(org.getDomainId(), role.getId());
                }
                //si.addOrgToRoleMap(org.getDomainId(), role == null ? null : role.getId());
            }
        }
        si.setClientAddr(SecureContexts.getRemoteAddr());
        Boolean approver = false;
        if(Boolean.TRUE.equals(u.isApprover())){
            approver = true;
        }else if(u.getPrimaryProfile()!=null&&Boolean.TRUE.equals(u.getPrimaryProfile().getObfuscationApprover())){
            approver = true;
        }

        si.setApprover(approver);
        si.setForAgent(u.isForAgent());

        return si;
    }

    public static Identity createIdentity(Long custId, String subject, IdentityScopeType mode, boolean sticky, Identity template) {
        
        Identity ident = new Identity();
        ident.setCustId(custId);
        ident.setMode(mode);
        ident.setSticky(sticky);
        ident.setSubject(subject);
        ident.setCollectorId(getCollectorId(custId));
        
        if (template != null) {
            
            ident.setId(template.getId());
            ident.setPlatform(template.getPlatform());
            ident.setNaturalId(template.getNaturalId());
            ident.setLdapGroups(ident.getLdapGroups());
            ident.setExternalLdapUser(ident.isExternalLdapUser());
            
            ident.setForAgent(template.isForAgent());
            
            
            if (custId == null) {
                if (template.getPrimaryRole() != null) {
                    ident.setPrimaryRole(template.getPrimaryRole().clone());
                }
                //ident.setPrimaryRoleId(template.getPrimaryRoleId());
                ident.addPrimaryRoleIds(template.getPrimaryRoleIds());

                ident.setOrgIds(new HashSet<Long>());
                ident.getOrgIds().addAll(template.getOrgIds());
                
                Map<Long, RbacProfile> orgRoleMappings = template.getOrgIdToRoleMap();
                
                if (orgRoleMappings != null && orgRoleMappings.size() > 0) {
                    for (Long orgId : orgRoleMappings.keySet()) {
                        RbacProfile profile = orgRoleMappings.get(orgId);
                        if (profile!=null) {
                            ident.mapOrgToProfile(orgId,profile);
                            ident.addRoleIdToOrg(orgId, profile.getId());
                        }
                    }
                }
                //ident.setOrgIdToRoleIdMap(template.getOrgIdToRoleIdMap());

            } else {
                ident.setPrimaryRole(template.getRoleOfOrg(custId));
                if (ident.getPrimaryRole()==null && template.getPrimaryRole() != null) {
                    ident.setPrimaryRole(template.getPrimaryRole().clone());
                }
                
                ident.addPrimaryRoleIds( template.getRoleIdsOfOrg(custId));
                if (CollectionUtils.isEmpty(ident.getPrimaryRoleIds()) && CollectionUtils.isNotEmpty(template.getPrimaryRoleIds())) {
                    ident.addPrimaryRoleIds( template.getPrimaryRoleIds());
                }
                
                // Add more limitation on org list if the login identity has permission on orgs and try to swtich to super global. 
                //
                if ((custId == AccessController.SUPER_CUST_ID || custId == AccessController.SYSTEM_CUST_ID) && IdentityScopeType.Super.equals(mode) && CollectionUtils.isNotEmpty(template.getOrgIds())) {
                    ident.setOrgIds(new HashSet<Long>());
                    ident.getOrgIds().addAll(template.getOrgIds());
                }
                
            }
        }
        if (custId != BG_PROC_CUST_ID) {
            if (secureDataAccess != null) {
                Domain domain = secureDataAccess.findDomainByCustId(custId);
                if (domain != null) {
                    ident.setCustKey(domain.getCustKey());
                    ident.setCustName(domain.getName());
                }
            }
        }
        return ident;
    }

    private static Long getCollectorId(Long custId) {
        Long collectorId = null;
        if (custId != null && custId > BG_PROC_CUST_ID) {
            List<Object> results = getSecureQueryExecutor().executeRawQuery2(
                    "select agent_id from ph_sys_collector where cust_org_id=?", custId);
            if (results != null && results.size() == 1) {
                collectorId = ((Number) results.get(0)).longValue();
            }
        }
        return collectorId;
    }

    private static SecureQueryExecutor getSecureQueryExecutor() {
        return ServiceLocator.getInstance().getLocalSessionBean(SecureQueryExecutorBean.class);
    }
 **/
    public static void beginRequest(HttpServletRequest request) {
        RequestContext ctx = new RequestContext(request);
        if (!ctx.containsKey(ACL)) {
            ctx.put(ACL, new AccessController());
        }
        sessionContext.set(ctx);
    }

    public static void beginRequest(HttpSession session) {
        RequestContext ctx = new RequestContext(session);
        if (!ctx.containsKey(ACL)) {
            ctx.put(ACL, new AccessController());
        }
        sessionContext.set(ctx);
    }

    public static void endRequest() {
        threadContext.set(null);
        sessionContext.set(null);
    }

    public static boolean isContextActive() {
        return sessionContext.get() != null;
    }

    public static Identity getThreadIdentity() {
        Deque<Identity> deque = SecureContexts.threadContext.get();
        Identity user = null;
        if (deque != null && !deque.isEmpty()) {
            user = deque.peek().clone();
        }
        return user;
    }

    public static void setThreadIdentity(Identity ident) {
        Deque<Identity> deque = SecureContexts.threadContext.get();
        if (deque == null) {
            deque = new LinkedList<Identity>();
            SecureContexts.threadContext.set(deque);
        }
        deque.push(ident);
    }

    public static void invalidateThreadIdentity() {
        Deque<Identity> deque = SecureContexts.threadContext.get();
        if (deque != null && !deque.isEmpty()) {
            deque.pop();
        }
    }

    /**
    public static boolean beginSessionForFilter(String domain, String subject, String password, String userDomain, boolean publicAPI) throws NamingException, ApplicationException {
        return beginSession(domain, subject, password, userDomain, false, false, publicAPI);
    }

    public static boolean beginSession(String domain, String subject, String password, String userDomain, boolean setTwoFactor) throws NamingException, ApplicationException {
        return beginSession(domain, subject, password, userDomain, false, false, false);
    }

    public static boolean beginSession(String domain, String subject, String password, String userDomain, boolean setTwoFactor, boolean h5, boolean publicAPI) throws NamingException, ApplicationException {
        if (StringUtils.isEmpty(domain)) {
            domain = SERVICE_DOMAIN_NAME;
        }
        Authenticator auth = ServiceLocator.getInstance().getLocalSessionBean(AuthenticatorBean.class);
        Identity user = null;
        user = auth.authenticate(domain, subject, password, userDomain, setTwoFactor, h5);
        if (user != null) {
            user.setFromPublicAPI(publicAPI);
            setLoginIdentity(user);
            return true;
        } else {
            return false;
        }
    }

    public static void endSession() {
        RequestContext ctx = sessionContext.get();
        if (ctx != null) {
            Identity ident = (Identity) ctx.get(LOGIN_IDENTITY);
            if (ident != null) {
                if (ident.isSvcIdent()) {
                    PhAudit.audit(LogMessage.PH_AUDIT_SVC_LOGOFF);
                } else if(!ident.isInstanceAdmin()) {
                    PhAudit.audit(LogMessage.PH_AUDIT_USER_LOGOFF,
                            new Pair<String, String>("userFullName", ident.getFullName() == null ? "" : ident.getFullName()));
                    SystemConfigManager systemConfigMgr = ServiceLocator.getInstance().getLocalSessionBean(SystemConfigManagerBean.class);
                    boolean isPrimaryRole = systemConfigMgr.isPrimaryRole();
                    if (isPrimaryRole) {
                        SessionTrailManager stMgr = ServiceLocator.getInstance().getLocalSessionBean(SessionTrailManagerBean.class);
                        stMgr.changeState(ctx.getSessionId(), SessionState.Loggedout);
                    }
                }
            }

            ctx.put(LOGGED_FLAG, true);
            ctx.invalidate();
            sessionContext.set(null);
        }
    }
**/

    public static Identity getLoginIdentity() {
        Identity u = null;
        if (SecureContexts.isContextActive()) {
            u = (Identity) sessionContext.get().get(SecureContexts.LOGIN_IDENTITY);
        }
        if (u == null) {
           // u = BG_PROC_IDENTITY;
        }

        return u.clone();
    }

    public static Identity get2faIdentity() {
        Identity u = null;
        if (SecureContexts.isContextActive()) {
            u = (Identity) sessionContext.get().get(SecureContexts.TWOFA_IDENTITY);
        }
        if (u == null) {
            return null;
        }

        return u.clone();
    }

    public static Identity getSuIdentity() {
        Identity u = null;
        if (SecureContexts.isContextActive()) {
            u = (Identity) sessionContext.get().get(SecureContexts.SU_IDENTITY);
        }
        if (u == null) {
            return null;
        }

        return u.clone();
    }

    private static final int DEFAULT_SVC_TIME_OUT = 120;

    /**
    public static void setLoginIdentity(Identity user) {
        RequestContext webCtx = sessionContext.get();
        if (webCtx != null) {
            webCtx.createSession();
            if (StringUtils.isBlank(user.getAuthenProfiles2())) {
                webCtx.put(SecureContexts.LOGIN_IDENTITY, user);
                // audit log here
                if (user.isSvcIdent()) {
//                    auditSvcLoginSucceeded(user);
                    int timeout = DEFAULT_SVC_TIME_OUT;
                    try {
                        timeout = PhoenixConfiguration.getDefaultPhoenixConfiguration().getIntValue(PhoenixConfiguration.PHOENIX_CONF_GLOBAL_SEC,
                                PhoenixConfiguration.PHOENIX_CONF_APPSEVER_SVC_SESSION_TIMEOUT,
                                DEFAULT_SVC_TIME_OUT);
                    } catch (IOException ex) {
                        logger.error(LogMessage.PH_APPSERVER_FILE_READ_ERROR, ex);
                    }
                    webCtx.setSessionTimeout(timeout); // set svc session timeout to 1 minute
                } else if(!user.isFromPublicAPI()){
                    auditLoginSucceeded(user);
                    SystemConfigManager systemConfigMgr = ServiceLocator.getInstance().getLocalSessionBean(SystemConfigManagerBean.class);
                    boolean isPrimaryRole = systemConfigMgr.isPrimaryRole();
                    if (isPrimaryRole) {
                        SessionTrail st = new SessionTrail();
                        st.setSessionId(webCtx.getSessionId());
                        st.setLoginId(user.getName());
                        st.setClientAddr(webCtx.getRemoteAddr());
                        st.setOwnerId(user.getId());
                        try {
                            st.setServerAddr(InetAddress.getLocalHost().getHostName());
                        } catch (UnknownHostException ex) {
                            st.setServerAddr("localhost");
                        }

                        st.setLatestRequestTime(System.currentTimeMillis());
                        SessionTrailManager stMgr = ServiceLocator.getInstance().getLocalSessionBean(SessionTrailManagerBean.class);
                        stMgr.update(st);
                    }
                }
            } else {
                webCtx.put(SecureContexts.TWOFA_IDENTITY, user);
                //TODO - audit?
            }
        } else {
            throw new RuntimeException("Invalid state");
        }
    }

    public static String getRemoteAddr() {
        RequestContext webCtx = sessionContext.get();
        if (webCtx != null) {
            return webCtx.getRemoteAddr();
        } else {
            return null;
        }
    }

    public static boolean isSessionValid() {
        Identity ident = (Identity) sessionContext.get().get(LOGIN_IDENTITY);
        if (ident != null) {
            DomainManager domainMgr = ServiceLocator.getInstance().getLocalSessionBean(DomainManagerBean.class);
            if (ident.getCustId() == SecureContexts.SUPER_CUST_ID && AccessController.isSPMode()) {//may break SAAS
                try {
                    if (ident.isSvcIdent() && ident.getCollectorId() == null) {
                        ident.setMode(IdentityScopeType.Super);
                    }
                } catch (Exception exp) {
                }
            }
            if (domainMgr.exists(ident.getCustId())) {
                return true;
            } else {
                Domain dom = domainMgr.findByDomainId(ident.getCustId());
                if (dom != null && !dom.isDisabled()) {
                    return true;
                }
            }
        }
        return false;
    }
*/
    public static String getSessionId() {
        RequestContext webCtx = sessionContext.get();
        if (webCtx != null) {
            return webCtx.getSessionId();
        } else {
            return null;
        }
    }

    public static Identity getSessionEffectiveIdentity() {
        Identity u = null;
        if (SecureContexts.isContextActive()) {
            u = (Identity) sessionContext.get().get(SecureContexts.SU_IDENTITY);
        }
        if (u == null) {
            u = getLoginIdentity();
        } else {
            u = u.clone();
        }

        return u;
    }

    public static void setSessionIdentityScope(IdentityScopeType mode) {
        if (isContextActive()) {
            Identity u = (Identity) sessionContext.get().get(SecureContexts.SU_IDENTITY);
            if (u == null) {
                u = (Identity) sessionContext.get().get(SecureContexts.LOGIN_IDENTITY);
            }
            if (u != null) {
                u.setMode(mode);
            }
        }
    }
/**
    public static void setSessionIdentityView(Group view) {
        if (isContextActive()) {
            Identity u = (Identity) sessionContext.get().get(SecureContexts.SU_IDENTITY);
            if (u == null) {
                u = (Identity) sessionContext.get().get(SecureContexts.LOGIN_IDENTITY);
            }
            if (u != null) {
                u.setView(view);
            }
        }
    }
*/
    public static ThreadLocal<RequestContext> getSessionContext() {
        return sessionContext;
    }

    public static ThreadLocal<Deque<Identity>> getThreadContext() {
        return threadContext;
    }

    public static boolean isSued() {
        RequestContext context = sessionContext.get();
        if (context != null && context.get(SU_IDENTITY) != null) {
            return true;
        }
        return false;
    }
/**
    public static Map<String, String> getAllDomains() {
        DomainManager domMgr = ServiceLocator.getInstance().getLocalSessionBean(DomainManagerBean.class);
        return domMgr.getAllDomains();
    }

    private static RbacProfile loadProfileWithDepdences(RbacProfile profile) {
    	if (profile!=null && profile.getId() > 0) {
        	return new RunAsGuard<RbacProfile>() {
				@Override
				protected RbacProfile execute() throws ApplicationException {
					RbacProfileManager  rbackMgr = ServiceLocator.getInstance().getLocalSessionBean(RbacProfileManagerBean.class);
					return rbackMgr.findById(profile.getId(), true);
				}
        		
        	}.runAsUnsafe(profile.getCustId());
    	}
    	return profile;
    }
    
    public static Map<String, String> getAllDomains(String custId) {
        DomainManager domMgr = ServiceLocator.getInstance().getLocalSessionBean(DomainManagerBean.class);
        return domMgr.getAllDomains(custId);
    }

    public static void setSuIdentity(long custId) {
        Identity loginIdent = getLoginIdentity();
        
        if (loginIdent == null || loginIdent.getCustId() != SUPER_CUST_ID) {
            throw new ApplicationException("Insufficient Privilege");
        }
        Domain domain = secureDataAccess.findDomainByCustId(custId);
        if (domain == null) {
            throw new ApplicationException("Invalid customer ID: " + custId);
        }
        Identity ident = new Identity();
        ident.setCollectorId(getCollectorId(custId));
        ident.setCustFullName(domain.getCompanyName() == null ? domain.getName() : domain.getCompanyName());
        ident.setCustId(custId);
        ident.setCustKey(domain.getCustKey());
        ident.setCustName(domain.getName());
        //Disable this line since it causes problem when we use this userId in sued org since this userId doesn't exist in this org.
        //ident.setId(loginIdent.getId());
        ident.setMode(IdentityScopeType.Normal);
        ident.setNaturalId(loginIdent.getNaturalId());
        
        ident.setPrimaryRole(loginIdent.getRoleOfOrg(custId));
        
        // Use the primary role if there's no specified role assigned to the org
        if (ident.getPrimaryRole() == null) {
            ident.setPrimaryRole(loginIdent.getPrimaryRole());
        }
        if (ident.getPrimaryRole()!=null) {
            ident.setPlatform(ident.getPrimaryRole().getPlatform());
        }
        
        ident.addPrimaryRoleIds(loginIdent.getRoleIdsOfOrg(custId));
        
        // Use the primary role if there's no specified role assigned to the org
        if (CollectionUtils.isEmpty(ident.getPrimaryRoleIds())) {
            ident.addPrimaryRoleIds(loginIdent.getPrimaryRoleIds());
        }
        
        ident.setLdapGroups(new ArrayList<>());
        ident.getLdapGroups().addAll(loginIdent.getLdapGroups());
        ident.setExternalLdapUser(loginIdent.isExternalLdapUser());
        ident.setSticky(loginIdent.isSticky());
        ident.setSubject(loginIdent.getSubject() + "(su)");
        ident.setClientAddr(loginIdent.getClientAddr());
        ident.setSvcIdent(false);
        
        if (SecureContexts.isContextActive()) {
            sessionContext.get().put(SU_IDENTITY, ident);
        }
        
        // Only LDAP user being audit. 
        //
        if (ident.getPrimaryRole()!=null && !ident.isSvcIdent() && !ident.isSystemUser()) {
            auditSued(ident);
        }

    }

    public static void exitSu() {
        if (SecureContexts.isContextActive()) {
            sessionContext.get().remove(SU_IDENTITY);
        }
    }

    private static String keyValue = null;

    public static void init() {
        ServiceLocator.getInstance().getLocalSessionBean(ResourceManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(DbdCmdbMappingManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(CustConfigManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(DeviceManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(CustomDashboardManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(DeviceSummaryServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(UiBizServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(DeviceServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(PerfMonitoringBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(GroupServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(HelpdeskServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(ReportServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(ResultServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(RuleServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(RemediationServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(CustomizeReportServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(JsreportServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(JiraServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(PermissionServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(CmdbReportServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(SecurityServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(SummaryServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(TaskServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(QueryFormatServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(RbacProfileManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(ResourcePermissionsServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(NetworkInterfaceManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(ApplicationManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(PhoenixServerManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(CountryRestrictionManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(SystemConfigManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(PhoenixServerServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(RemediationManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(PermissionManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(SecureIdentManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(AgentServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(EventAttributeTypeManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(GdprServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(UserManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(OpenProxyManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(BizServiceManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(WorkerLoadBalancerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(CollectorLoadBalancerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(SecureQueryExecutorBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(EventServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(ContentUpdateServiceBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(IncidentManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(OAuthTokenManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(HealthStatusManagerBean.class);
        ServiceLocator.getInstance().getLocalSessionBean(FSManagerServiceBean.class);
        final String key = createKey();
        secureDataAccess = ServiceLocator.getInstance().getLocalSessionBean(SecureDataAccessBean.class);
        try {
            keyValue = secureDataAccess.fetchOrCreateKey(key);
        } catch (Exception ex) {
            keyValue = secureDataAccess.fetchOrCreateKey(key);
        }

        ServiceStarter.getInstance().start();
        logger.debug("Initializing Phoenix Caching system ...");
        long startTime = System.currentTimeMillis();
        try {
            // System.out.println("Done build device properties ...");
            cacheManager = CacheManager.create();
            cacheManager.getTransactionController().setDefaultTransactionTimeout(86400);

            SystemConfigManager systemConfigMgr = ServiceLocator.getInstance().getLocalSessionBean(SystemConfigManagerBean.class);

            systemConfigMgr.fillFSMInstanceConfigs(); //cache

            systemConfigMgr.cachingDRRole();
            boolean isPrimaryRole = systemConfigMgr.isPrimaryRole();
            if (isPrimaryRole) {
                //build ph_device_with_properties table since this table may not be updated if new properties are added but app server is shut down before this table is rebuilt.
                //System.out.println("Build device properties ...");
                DeviceService devSvc = ServiceLocator.getInstance().getLocalSessionBean(DeviceServiceBean.class);
                devSvc.buildDeviceWithPropertyTable(0);
            }

            DomainManager domMgr = ServiceLocator.getInstance().getLocalSessionBean(DomainManagerBean.class);
            domMgr.fillCacheWithDomain();
            GroupManager gMgr = ServiceLocator.getInstance().getLocalSessionBean(GroupManagerBean.class);
            System.out.println("Loading group tree into cache");
            long s = System.currentTimeMillis();
            gMgr.loadGroupTree();
            System.out.println("Loaded group tree into cache used " + (System.currentTimeMillis() - s) + "ms");
            systemConfigMgr.cachingClusterID();
            
            EventTypeManager etMgr = ServiceLocator.getInstance().getLocalSessionBean(EventTypeManagerBean.class);
            etMgr.loadEventTypeTopGroupPathToCache();
            TaskManager manager = ServiceLocator.getInstance().getLocalSessionBean(TaskManagerBean.class);
            if (isPrimaryRole) {
                manager.fillCacheWithNewTasks();
            }
            EventCollectorService ecMgr = ServiceLocator.getInstance().getLocalSessionBean(EventCollectorServiceBean.class);
            ecMgr.fillCollectorStatusCache();
            ChangeRecordManager crMgr = ServiceLocator.getInstance().getLocalSessionBean(ChangeRecordManagerBean.class);
            crMgr.fillCacheChangeSet();
            EventCodeManager ecodeMgr = ServiceLocator.getInstance().getLocalSessionBean(EventCodeManagerBean.class);
            ecodeMgr.fillCacheEventCode();
            VulnerabilityManager vulMgr = ServiceLocator.getInstance().getLocalSessionBean(VulnerabilityManagerBean.class);
            vulMgr.fillCacheVul();
            EventAttributeTypeManager eatMgr = ServiceLocator.getInstance().getLocalSessionBean(EventAttributeTypeManagerBean.class);
            eatMgr.fillCacheWithEventAttrType();
            EventParserManager epMgr = ServiceLocator.getInstance().getLocalSessionBean(EventParserManagerBean.class);
            epMgr.fillCacheParser();
            Utils.loadLocalHostAddresss();
            CmdbReportManager crm = ServiceLocator.getInstance().getLocalSessionBean(CmdbReportManagerBean.class);
            crm.fillCache();

            RbacProfileManager rbacProfileMgr = ServiceLocator.getInstance().getLocalSessionBean(RbacProfileManagerBean.class);
            rbacProfileMgr.fillCachedRoles();
            
            // Prepare custom scopes cache for caching rules and reports
            //
            DataRequestService drtSvc = ServiceLocator.getInstance().getLocalSessionBean(DataRequestServiceBean.class);
            try {
                drtSvc.fillCachedCustomScope();
                RuleManager ruleMgr = ServiceLocator.getInstance().getLocalSessionBean(RuleManagerBean.class);
                ruleMgr.fillCacheOfActiveRules();
            
                ReportManager rptMgr = ServiceLocator.getInstance().getLocalSessionBean(ReportManagerBean.class);
                rptMgr.fillCacheOfActiveInlineRpt();
            }finally {
                drtSvc.cleanCachedCustomScope();    
            }

            logger.debug("Initialized Phoenix Caching system successfully");
            System.out.println("Loaded Phoenix caching system used " + (System.currentTimeMillis() - startTime) + "ms");
            if (isPrimaryRole) {
                IOCServiceLocal icoservice = ServiceLocator.getInstance().getLocalSessionBean(IOCServiceBean.class);
                icoservice.creatIOCTask();

                PerfMonitoring perfMonitoring = ServiceLocator.getInstance().getLocalSessionBean(PerfMonitoringBean.class);
                perfMonitoring.initMonitoringTasks();
            }

            AgentServiceLocalIntf agentService = ServiceLocator.getInstance().getLocalSessionBean(AgentServiceBean.class);
            agentService.countingLicensedAgents();

            GeoIPDataService geoIPDataService = ServiceLocator.getInstance().getLocalSessionBean(GeoIPDataServiceBean.class);
            geoIPDataService.fillGeoDataToCache();

            //init super/worker/collector health status.
            // If node info doesn't exist in ph_health_status table, create it first before receiving the backend reports.
            HealthStatusManager healthStatusManager = ServiceLocator.getInstance().getLocalSessionBean(HealthStatusManagerBean.class);
            healthStatusManager.initHealthStatus();

            if(AccessController.isFSManager()) {
                FSManagerService fsManagerService = ServiceLocator.getInstance().getLocalSessionBean(FSManagerServiceBean.class);
                fsManagerService.initSysServerCache();
            }

            long usedTime = 0;
            if (CacheHelper.enabled()) {
                long start = System.currentTimeMillis();
                Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "Start to clean data from Redis during server startup");
                try {
                    JedisFactory.ins().flushall();
                    Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "End to clean data from Redis during server startup used: " + (System.currentTimeMillis() - start));
                } catch (Exception exp) {
                    logger.error(LogMessage.PH_APPSERVER_FRAMEWORK_SECURITY_INIT_SYSTEM_ERROR, exp, new Pair<String, String>("Detail", "Clean up old Redis data failed."));
                }
                try {
                    long start1 = System.currentTimeMillis();
                    Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "Start to load device properties to Redis during server startup");
                    CacheHelper.fillDeviceCache();
                    Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "End to load device properties to Redis during server startup used: " + (System.currentTimeMillis() - start1));
                } catch (Exception exp){
                    logger.error(LogMessage.PH_APPSERVER_FRAMEWORK_SECURITY_INIT_SYSTEM_ERROR, exp, new Pair<String, String>("Detail", "Load device properties to Redis faied"));
                }
                EntityAttributeFinder eaf = ServiceLocator.getInstance().getLocalSessionBean(EntityAttributeFinderBean.class);
                try {
                    long start2 = System.currentTimeMillis();
                    Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "Start to load Malware Feed groups to Redis during server startup");
                    MalWareUpdater.getInstance().fillInRedis();
                    Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "End to load Malware Feed groups to Redis during server startup used: " + (System.currentTimeMillis() - start2));
//                    MalWareUpdater.getInstance().fillMalwareLookupTables();
                } catch (Exception exp) {
                    logger.error(LogMessage.PH_APPSERVER_FRAMEWORK_SECURITY_INIT_SYSTEM_ERROR, exp, new Pair<String, String>("Detail", "Load malware feed groups to Redis faied"));
                }
                EventService eventService = ServiceLocator.getInstance().getLocalSessionBean(EventServiceBean.class);
                try{
                    long start3 = System.currentTimeMillis();
                    Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "Start to load event type to name mappings to Redis during server startup");
                    eventService.fillEventType2NameMapCache();
                    Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "End to load event type to name mappings during server startup used: " + (System.currentTimeMillis() - start3));
                } catch (Exception exp) {
                    logger.error(LogMessage.PH_APPSERVER_FRAMEWORK_SECURITY_INIT_SYSTEM_ERROR, exp, new Pair<String, String>("Detail", "Load event type to name mappings to Redis faied"));
                }
                try {
                    long start4 = System.currentTimeMillis();
                    Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "Start to load Playbook Feed groups to Redis during server startup");
                    PlaybookUpdater.getInstance().fillInRedis();
                    Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "End to load Playbook Feed groups to Redis during server startup used: " + (System.currentTimeMillis() - start4));
                } catch (Exception exp) {
                    logger.error(LogMessage.PH_APPSERVER_FRAMEWORK_SECURITY_INIT_SYSTEM_ERROR, exp, new Pair<String, String>("Detail", "Load Playbook feed groups to Redis faied"));
                }
                try {
                    long start5 = System.currentTimeMillis();
                    Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "Start to load Connector Feed groups to Redis during server startup");
                    ConnectorUpdater.getInstance().fillInRedis();
                    Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "End to load Connector Feed groups to Redis during server startup used: " + (System.currentTimeMillis() - start5));
                } catch (Exception exp) {
                    logger.error(LogMessage.PH_APPSERVER_FRAMEWORK_SECURITY_INIT_SYSTEM_ERROR, exp, new Pair<String, String>("Detail", "Load Connector feed groups to Redis faied"));
                }
                long endTime = 0;
                try {
                    long start3 = System.currentTimeMillis();
                    Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "Start to load namedValue to Redis during server startup");

                    eaf.initNamedvalues();

                    endTime = System.currentTimeMillis();
                    Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "End to load namedValue to Redis during server startup used: " + (endTime - start3));
                } catch (Exception exp) {
                    logger.error(LogMessage.PH_APPSERVER_FRAMEWORK_SECURITY_INIT_SYSTEM_ERROR, exp, new Pair<String, String>("Detail", "Load namedValue groups to Redis faied"));
                }
                if (endTime > 0) {
                    usedTime = endTime - start;
                    Logger.getLogger(ServiceStarter.class.getName()).log(Level.INFO, "Loaded data to Redis during server startup time totally used: " + usedTime);
                }
            }

            cacheManager.getEhcache(EhCacheManager.GUI_QUERY).getCacheEventNotificationService().registerListener(new GUIQueryExpiredLisenter());

            if (isPrimaryRole) {
                WorkerLoadBalancer wl = ServiceLocator.getInstance().getLocalSessionBean(WorkerLoadBalancerBean.class);
                //CollectorLoadBalancer collectorLB = ServiceLocator.getInstance().getLocalSessionBean(CollectorLoadBalancerBean.class);
                wl.run();
                timeoutSessionTrail();
                MalWareUpdater.cleanDownloadedFiles();
            }

            SecureContexts.setInitialized();

            logger.debug("Initialized Phoenix tasks successfully");
        } catch (Exception exp) {
            logger.error(LogMessage.PH_APPSERVER_FRAMEWORK_SECURITY_INIT_SYSTEM_ERROR, exp, new Pair<String, String>("Detail", "Initializing Phoenix Caching system failed"));
        }
        SecureContexts.setInitialized();
    }

    private static void timeoutSessionTrail() {
    	getSecureQueryExecutor().executeRawUpdate("update ph_sec_session_trail set session_state=2 where session_state!=2", null);
	}

	private static int notifyMonitor(String value) throws IOException, ApplicationException {
        PhoenixServerService pss = ServiceLocator.getInstance().getLocalSessionBean(PhoenixServerServiceBean.class);
        InetSocketAddress addr = pss.getActiveSuperMonitorAddr();
        int status = CommunicationHelper.sendCommand(addr, CommunicationType.CHANGE_SERVICE_PWD, value);
        return status;
    }

    public static boolean isInitialized() {
        return initialized;
    }

    public static void setInitialized() {
         initialized = true;
    }

    public static SecretKey getMasterKey() {
        if (keyValue != null) {
            String e = new Double(Math.E).toString();
            try {
                String value = CryptoUtils.encrypt(keyValue, e);
                byte[] bytes = mapbytes(value.getBytes(), 4, 16);
                return CryptoUtils.createSecretKey(bytes, CryptoALG.AES.getSpecName());
            } catch (Exception ex) {
            }
        }
        return null;
    }
 */
    private static byte[] mapbytes(byte[] data, int start, int size) {
        byte[] bytes = new byte[size];
        for (int i = 0; i < size; i++) {
            bytes[i] = data[(i + start) % data.length];
        }

        return bytes;
    }

    public static boolean isSysInitRequest() {
        RequestContext ctx = sessionContext.get();
        if (ctx != null) {
            String value = ctx.getRequestHeader(SYS_INIT);
            return value != null && value.equalsIgnoreCase("true");
        }

        return false;
    }
/**
    private static String createKey() {
        String keyData = null;
        try {
            SecretKey key = CryptoUtils.generateKey(CryptoALG.AES.getSpecName());
            keyData = CryptoUtils.secretKeyToString(key);
        } catch (NoSuchAlgorithmException ex) {
            Logger.getLogger(SecureDataAccessBean.class.getName()).log(Level.SEVERE, null, ex);
        }

        return keyData;
    }

    @SuppressWarnings("unchecked")
    private static void auditLoginSucceeded(Identity ident) {
        long custId = ident.getCustId();
        long reportCustId = custId;
        if (custId < 10 && custId != SUPER_CUST_ID) {
            reportCustId = SUPER_CUST_ID;
        }
        
        if (CollectionUtils.isEmpty(ident.getLdapGroups())) {
            PhAudit.audit(LogMessage.PH_AUDIT_USER_LOGIN_SUCCESS,
                    new Pair<String, String>(EventAttributeTypeName.user.name(), ident.getSubject()),
                    new Pair<String, String>(EventAttributeTypeName.phCustId.name(), String.valueOf(reportCustId)),
                    new Pair<String, String>("userFullName", ident.getFullName() == null ? "" : ident.getFullName()));
        }
        else if (CollectionUtils.isNotEmpty(ident.getLdapGroups()) && ident.getPrimaryRole() == null) {
            String ldapGroups = StringUtils.join(ident.getLdapGroups(), ",");
            PhAudit.audit(LogMessage.PH_AUDIT_USER_LOGIN_SUCCESS,
                    new Pair<String, String>(EventAttributeTypeName.user.name(), ident.getSubject()),
                    new Pair<String, String>(EventAttributeTypeName.phCustId.name(), String.valueOf(reportCustId)),
                    new Pair<String, String>("userFullName", ident.getFullName() == null ? "" : ident.getFullName()),
                    new Pair<String, String>("ldapGroups", ldapGroups));
        }
        else if (CollectionUtils.isNotEmpty(ident.getLdapGroups()) && ident.getPrimaryRole() != null) {
            String ldapGroups = StringUtils.join(ident.getLdapGroups(), ",");
            PhAudit.audit(LogMessage.PH_AUDIT_USER_LOGIN_SUCCESS,
                    new Pair<String, String>(EventAttributeTypeName.user.name(), ident.getSubject()),
                    new Pair<String, String>(EventAttributeTypeName.phCustId.name(), String.valueOf(reportCustId)),
                    new Pair<String, String>("userFullName", ident.getFullName() == null ? "" : ident.getFullName()),
                    new Pair<String, String>("ldapGroups", ldapGroups),
                    new Pair<String, String>("fsmRoles",ident.getPrimaryRole().getName()));
        }
    }

    @SuppressWarnings("unchecked")
    private static void auditSued(Identity ident) {
        long custId = ident.getCustId();
        long reportCustId = custId;
        if (custId < 10 && custId != SUPER_CUST_ID) {
            reportCustId = SUPER_CUST_ID;
        }
        
        
        if (CollectionUtils.isEmpty(ident.getLdapGroups())) {
            PhAudit.audit(LogMessage.PH_AUDIT_USER_SUED,
                    new Pair<String, String>(EventAttributeTypeName.user.name(), ident.getSubject()),
                    new Pair<String, String>(EventAttributeTypeName.phCustId.name(), String.valueOf(reportCustId)),
                    new Pair<String, String>("userFullName", ident.getFullName() == null ? "" : ident.getFullName()),
                    new Pair<String, String>("roleName",ident.getPrimaryRole()!=null ?ident.getPrimaryRole().getName():""));
        }
        else{
            String ldapGroups = StringUtils.join(ident.getLdapGroups(), ";");
            PhAudit.audit(LogMessage.PH_AUDIT_USER_SUED,
                    new Pair<String, String>(EventAttributeTypeName.user.name(), ident.getSubject()),
                    new Pair<String, String>(EventAttributeTypeName.phCustId.name(), String.valueOf(reportCustId)),
                    new Pair<String, String>("userFullName", ident.getFullName() == null ? "" : ident.getFullName()),
                    new Pair<String, String>("ldapGroups", ldapGroups),
                    new Pair<String, String>("roleName",ident.getPrimaryRole()!=null ?ident.getPrimaryRole().getName():""));
        }
    }
    */
    @SuppressWarnings("unchecked")
//    private static void auditSvcLoginSucceeded(Identity ident) {
//        PhAudit.audit(LogMessage.PH_AUDIT_SVC_LOGIN_SUCCESS,
//                new Pair<String, String>(EventAttributeTypeName.user.name(), ident.getSubject()),
//                new Pair<String, String>(EventAttributeTypeName.phCustId.name(), String.valueOf(SUPER_CUST_ID)));
//    }

    public static CacheManager getCacheManager() {
        return cacheManager;
    }
    /**
    public static boolean checkSalt(HttpServletRequest httpReq, HttpServletResponse response) throws IOException {
        // Get the salt sent with the request
        String salt = (String) httpReq.getParameter("s");

        // Validate that the salt is in the cache
        Cache<String, String> csrfPreventionSaltCache = (Cache<String, String>)
                httpReq.getSession().getAttribute("csrfPreventionSaltCache");

        if (csrfPreventionSaltCache != null &&
                salt != null){
            String mysalt = csrfPreventionSaltCache.getIfPresent("salt");
            if (mysalt != null) {
                byte[] s = mysalt.getBytes();
                String es = com.ph.phoenix.commons.Utils.toHexString(s);
                if (salt.equals(es)) {
                    return true;
                }
            }
        }
        // Otherwise we throw an exception aborting the request flow
       // System.err.println("Potential CSRF detected!! Inform a security admin ASAP.");

        return false;
    }

    public static void loadSalt(HttpServletRequest httpReq, HttpServletResponse response) {
        // Check the user session for the salt cache, if none is present we create one
        Cache<String, String> csrfPreventionSaltCache = (Cache<String, String>)
                httpReq.getSession().getAttribute("csrfPreventionSaltCache");
        String salt = null;
        if (csrfPreventionSaltCache == null){
            csrfPreventionSaltCache = CacheBuilder.newBuilder()
                    .maximumSize(5000)
                    // .expireAfterWrite(20, TimeUnit.MINUTES)
                    .build();

            httpReq.getSession().setAttribute("csrfPreventionSaltCache", csrfPreventionSaltCache);
        } else {
            if (csrfPreventionSaltCache.getIfPresent("salt") != null) {
                salt = csrfPreventionSaltCache.getIfPresent("salt");
            }
        }
        if (salt == null) {
            // Generate the salt and store it in the users cache
            salt = RandomStringUtils.random(40, 0, 0, true, true, null, new SecureRandom());
            csrfPreventionSaltCache.put("salt", salt);
        }

        // Add the salt to the current request so it can be used
        // by the page rendered in this request
        Cookie cookie = new Cookie("s", salt);
        cookie.setPath("/phoenix");
        //cookie.setPath(httpReq.getContextPath());
        response.addCookie(cookie);
        httpReq.setAttribute("s", salt);
    }

    private static void generateKeystore(){
        try {
            logger.debug("Start to generate keystore");
            String keystorePwd = com.ph.phoenix.commons.Utils.generatePassword(8);
            SafeSSLProtocolSocketFactory.APP_KEYSTORE_PASSWORD = keystorePwd;
            NativeCommandExecutor executor = new NativeCommandExecutor();
            String[] commands = {"/bin/sh", "-c", "/opt/phoenix/phscripts/bin/update-app-server-key-store.sh " + keystorePwd};
            int ret = 0;

            ret = executor.exec(commands, 30 * TimeWindowUnit.Minute.toMilliSecond());

            if (ret == -1) {
                logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR, "Failed to generate keystore : " + executor.getError());
            }
        }catch (Exception e){
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR, "Failed to generate keystore : " + e.getMessage());
        }
    }
*/

}
