package com.framework.security;

import com.framework.logging.PhLogger;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;

import java.io.IOException;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Identity implementation that supports permission checking against db
 * configuration
 *
 * @author Michael Li <Michael.Li@prospecthills.net>
 */
public class AccessController {

    private static final long serialVersionUID = 8499179434718202443L;
    public final static long ANONYMOUS_CUST_ID = SecureContexts.BG_PROC_CUST_ID;
    public final static long SYSTEM_CUST_ID = SecureContexts.SYSTEM_CUST_ID;
    public final static long FORCED_SYSTEM_CUST_ID = -1;
    public final static long SUPER_CUST_ID = SecureContexts.SUPER_CUST_ID;
    public final static long SUPER_GLOBAL_ID = SecureContexts.SUPER_GLOBAL_ID;
    public final static String ORIGIN_AO = "System";
    public final static String ORIGIN_USER = "User";
    private static final PhLogger logger = PhLogger.getLogger(AccessController.class);
   // private Map<String, PermissionBits> permissionMap = new HashMap<String, PermissionBits>();

    private String domain;

    private boolean registered;

   // private static PhoenixServerMode serverMode;

    private Set<String> roles;

    public static boolean isSysDomain(long domainId) {
        return domainId == SecureContexts.SYSTEM_CUST_ID
                || domainId == SecureContexts.SERVICE_CUST_ID
                || domainId == SecureContexts.BG_PROC_CUST_ID;
    }

    public static boolean isValidCustomerId(long domainId) {
        return domainId != SecureContexts.SYSTEM_CUST_ID
                && domainId != SecureContexts.SERVICE_CUST_ID
                && domainId != SecureContexts.BG_PROC_CUST_ID
                && domainId != SecureContexts.SUPER_CUST_ID
                && domainId != SecureContexts.SUPER_GLOBAL_ID;
    }

    public static boolean isPhysicalCustomerId(long domainId) {
        return domainId > SecureContexts.BG_PROC_CUST_ID || domainId == SecureContexts.SUPER_CUST_ID;
    }

    /**
    public static Collection<Long> getSystemDomains() {
        return SecureContexts.getSystemDomains();
    }

    public static boolean isLoggedIn() {
        if (SecureContexts.isContextActive()) {
            RequestContext ctx = SecureContexts.getSessionContext().get();
            //Fixed bug#1806, if it is backend processes (worker, collector),
            // check whether custKey is there or not since custKey is not persist with session to session store
            if (ctx != null && ctx.containsKey(SecureContexts.LOGIN_IDENTITY)) {
                Identity ident = (Identity) ctx.get(SecureContexts.LOGIN_IDENTITY);
                if (ident.isSvcIdent() && ident.getCustKey() == null) {
                    if (ident.getCollectorId() != null && ident.getCollectorId() >= WinAgent.MIN_AGENT_ID) {
                        //win agent user, accept even without cust key set.
                    } else {
                        return false;
                    }
                }
            }
            return ctx != null && ctx.containsKey(SecureContexts.LOGIN_IDENTITY);
        }

        return false;
    }

    public static boolean isTwoFactor() {

        if (isLoggedIn()) {
            return false;
        }
        if (SecureContexts.isContextActive()) {
            RequestContext ctx = SecureContexts.getSessionContext().get();
            return ctx != null && ctx.containsKey(SecureContexts.TWOFA_IDENTITY);
        }

        return false;
    }

    public static boolean isDuo() {

        Identity user = get2faIdentity();
        return user != null && StringUtils.isNotEmpty(user.getDuoHost());
    }
*/
    public static AccessController instance() {
        if (SecureContexts.isContextActive()) {
            return (AccessController) SecureContexts.getSessionContext().get().get(SecureContexts.ACL);
        } else {
            throw new RuntimeException("Invalid state");
        }
    }

    /**
     * Get effective identity
     *
     * @return An identity in thread context, otherwise, return the one in
     * session context
     */
    public static Identity getIdentity() {
        Identity user = SecureContexts.getThreadIdentity();
        if (user == null) {
            user = getSessionEffectiveIdentity();
        }

        return user;
    }

    public static Long getAgentId() {
        Identity user = getIdentity();
        return user.getCollectorId();
    }

    public static Identity getLoginIdentity() {
        return SecureContexts.getLoginIdentity();
    }

    public static Identity get2faIdentity() {
        return SecureContexts.get2faIdentity();
    }

    public static Identity getSessionEffectiveIdentity() {
        return SecureContexts.getSessionEffectiveIdentity();
    }



}
