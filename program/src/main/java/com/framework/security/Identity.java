package com.framework.security;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;
import java.security.Principal;
import java.util.*;

/**
 * @author mli
 */
public class Identity implements Principal, Serializable, Cloneable {
    private static final long serialVersionUID = -1339115850583584835L;

    private String fullName;
    private String custName;
    private String custFullName;
    private String subject;
    private String naturalId;
    private String description;
    private long id;
    private long custId;
    private IdentityScopeType mode = IdentityScopeType.Normal;
    private transient boolean sticky;
    private transient String custKey;
    private boolean svcIdent; // make it persistable
    private transient String clientAddr;
    // private Long primaryRoleId; 
    private Set<Long> orgIds;	// IDs of the orgs that the user can access, empty or null to access all orgs
    // private Map<Long, Long> orgIdToRoleIdMap;

    
    private Set<Long> primaryRoleIds;
    
    private Map<Long,Set<Long>> orgIdToRoleIdsMap;
    
    
    private Long collectorId;
    private String authenProfiles2;
    private String uDomain;
    private String duoHost;
    private String duoSign;
    private int platform;
    private boolean forAgent;
    private Boolean approver = false;
    
    private boolean externalLdapUser;
    
    //For LDAP users
    private List<String> ldapGroups;


    private boolean fromPublicAPI = false;

    private boolean instanceAdmin = false;

    public Boolean isApprover() {
        if(approver == null) return false;
        return approver;
    }

    public void setApprover(Boolean approver) {
        this.approver = approver;
    }

    public String getDuoHost() {
        return duoHost;
    }

    public void setDuoHost(String duoHost) {
        this.duoHost = duoHost;
    }

    public String getDuoSign() {
        return duoSign;
    }

    public void setDuoSign(String duoSign) {
        this.duoSign = duoSign;
    }

    public String getNaturalId() {
        return naturalId;
    }

    public void setNaturalId(String naturalId) {
        this.naturalId = naturalId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getCustId() {
        return custId;
    }

    public void setCustId(long custId) {
        this.custId = custId;
    }

    public String getCustName() {
        return custName;
    }

    public void setCustName(String custName) {
        this.custName = custName;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public IdentityScopeType getMode() {
        return mode;
    }

    public void setMode(IdentityScopeType mode) {
        this.mode = mode;
    }

    public boolean isSticky() {
        return sticky;
    }

    public void setSticky(boolean sticky) {
        this.sticky = sticky;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getName() {
        return StringUtils.isNotBlank(custName)?custName + "/" + subject:subject;
    }

    public boolean isSuperUser() {
        return custId == 1 || custId == 3;
    }
    
    public boolean isSuperGlobalUser() {
    	return isSuperUser() && IdentityScopeType.Super == mode;
    }
    
    public boolean isSystemUser() {
        return custId == 0;
    }

    public String getCustKey() {
        return custKey;
    }

    public void setCustKey(String param) {
        this.custKey = param;
    }

    public Set<Long> getOrgIds() {
	return orgIds;
    }
    
    public void setOrgIds(Set<Long> orgIds) {
	this.orgIds = orgIds;
    }
    /*
    public void addOrgToRoleMap(Long orgId, Long roleId) {
	if (orgIdToRoleIdMap == null) {
	    orgIdToRoleIdMap = new HashMap<Long, Long>();
	}
	orgIdToRoleIdMap.put(orgId, roleId);
    }
    
    public Long getRoleIdOfOrg(Long orgId) {
	return (orgIdToRoleIdMap == null ? null : orgIdToRoleIdMap.get(orgId));
    }
    
    public Map<Long, Long> getOrgIdToRoleIdMap() {
        return orgIdToRoleIdMap;
    }
    
    public void setOrgIdToRoleIdMap(Map<Long, Long> orgIdToRoleIdMap) {
	this.orgIdToRoleIdMap = orgIdToRoleIdMap;
    }*/
    
    
    public Set<Long> getPrimaryRoleIds() {
        return primaryRoleIds;
    }

    /*
    public void setPrimaryRoleIds(Set<Long> primaryRoleIds) {
        this.primaryRoleIds = primaryRoleIds;
    }*/

    public void addPrimaryRoleId(Long roleId) {
        if (primaryRoleIds == null) {
            primaryRoleIds = new HashSet<>();
        }
        primaryRoleIds.add(roleId);
    }
    
    public void addPrimaryRoleIds(Collection<Long> roleIds) {
        if (primaryRoleIds == null) {
            primaryRoleIds = new HashSet<>();
        }
        if (CollectionUtils.isNotEmpty(roleIds)) {
            primaryRoleIds.addAll(roleIds);    
        }
        
    }
    
    public Map<Long,Set<Long>> getOrgIdToRoleIdsMap() {
        return orgIdToRoleIdsMap;
    }

    public Set<Long> getRoleIdsOfOrg(Long custId) {
        if (this.orgIdToRoleIdsMap != null) {
            return orgIdToRoleIdsMap.get(custId);
        }
        return null;
    }
    
    /*
    public void setOrgIdToRoleIdsMap(Map<Long,Set<Long>> orgIdToRoleIdsMap) {
        this.orgIdToRoleIdsMap = orgIdToRoleIdsMap;
    }*/
    
    public void addRoleIdToOrg(Long orgId, Long roleId) {
        if (this.orgIdToRoleIdsMap == null) {
            orgIdToRoleIdsMap = new HashMap<>();
        }
        
        if (orgIdToRoleIdsMap.get(orgId)==null) {
            orgIdToRoleIdsMap.put(orgId, new HashSet<>());
        }
        orgIdToRoleIdsMap.get(orgId).add(roleId);
    }
    
    public void addRoleIdsToOrg(Long orgId, Collection<Long> roleIds) {
        if (this.orgIdToRoleIdsMap == null) {
            orgIdToRoleIdsMap = new HashMap<>();
        }
        
        if (orgIdToRoleIdsMap.get(orgId)==null) {
            orgIdToRoleIdsMap.put(orgId, new HashSet<>());
        }
        if (CollectionUtils.isNotEmpty(roleIds)) {
            orgIdToRoleIdsMap.get(orgId).addAll(roleIds);    
        }
        
    }
    

    public String getCustFullName() {
        return custFullName;
    }

    public void setCustFullName(String custFullName) {
        this.custFullName = custFullName;
    }

    public boolean isSvcIdent() {
        return svcIdent;
    }

    public void setSvcIdent(boolean svcIdent) {
        this.svcIdent = svcIdent;
    }

    public String getClientAddr() {
        return clientAddr;
    }

    public void setClientAddr(String clientAddr) {
        this.clientAddr = clientAddr;
    }

    public Long getCollectorId() {
        return collectorId;
    }

    public void setCollectorId(Long collectorId) {
        this.collectorId = collectorId;
    }

    public String getAuthenProfiles2() {
        return authenProfiles2;
    }

    public void setAuthenProfiles2(String authenProfiles2) {
        this.authenProfiles2 = authenProfiles2;
    }

    public String getuDomain() {
        return uDomain;
    }

    public void setuDomain(String uDomain) {
        this.uDomain = uDomain;
    }

    public int getPlatform() {
        return platform;
    }

    public void setPlatform(int platform) {
        this.platform = platform;
    }

    public boolean isForAgent() {
        return forAgent;
    }

    public void setForAgent(boolean forAgent) {
        this.forAgent = forAgent;
    }

    public List<String> getLdapGroups() {
        return ldapGroups;
    }

    public void setLdapGroups(List<String> pLdapGroups) {
        
        this.ldapGroups = new ArrayList<String>();
        if(pLdapGroups != null) {
            for (String ldapGroup : pLdapGroups) {
                if (ldapGroup != null) {
                    ldapGroups.add(ldapGroup.trim().toLowerCase());
                }
            }
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Identity other = (Identity) obj;
        if ((this.custName == null) ? (other.custName != null) : !this.custName.equals(other.custName)) {
            return false;
        }
        if ((this.collectorId == null) ? (other.collectorId != null) : !this.collectorId.equals(other.collectorId)) {
            return false;
        }
        if ((this.subject == null) ? (other.subject != null) : !this.subject.equals(other.subject)) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 53 * hash + (this.custName != null ? this.custName.hashCode() : 0);
        hash = 53 * hash + (this.subject != null ? this.subject.hashCode() : 0);
        return hash;
    }

    @Override
    protected Identity clone() {
        try {
            Identity si = (Identity) super.clone();
            si.setCustId(custId);
            si.setCustName(custName);
            si.setDescription(description);
            si.setFullName(fullName);
            si.setId(id);
            si.setMode(mode);
            si.setNaturalId(naturalId);
            si.setSticky(sticky);
            si.setSubject(subject);
            si.setCustKey(custKey);
            si.setSvcIdent(svcIdent);
            si.setClientAddr(clientAddr);
            si.setAuthenProfiles2(authenProfiles2);
            si.setuDomain(uDomain);
            si.setPlatform(platform);
            
            if (CollectionUtils.isNotEmpty(primaryRoleIds)) {
                si.addPrimaryRoleIds(primaryRoleIds);
            }
            
            if (orgIds != null) {
            	si.orgIds = new HashSet<Long>(orgIds.size());
            	si.orgIds.addAll(orgIds);
            }
            
            if (orgIdToRoleIdsMap!=null && !orgIdToRoleIdsMap.isEmpty()) {
                
                si.orgIdToRoleIdsMap = new HashMap<Long, Set<Long>>(orgIdToRoleIdsMap.size());
                si.orgIdToRoleIdsMap.putAll(orgIdToRoleIdsMap);
            }

            si.setForAgent(forAgent);
            
            if (ldapGroups != null) {
                si.ldapGroups = new ArrayList<String>(ldapGroups.size());
                si.ldapGroups.addAll(ldapGroups);
            }

            si.setInstanceAdmin(instanceAdmin);

            return si;
        } catch (CloneNotSupportedException ex) {
            throw new RuntimeException(ex);
        }
    }

    public boolean isAll() {
        return platform == 0;
    }
    
    public boolean isFlexOnly() {
        return platform == 1;
    }
    
    public boolean isHtmlOnly() {
        return platform == 2;
    }

    /**
     * It indicates the user stored in external LDAP, logged in via AD groups.
     * 
     * 
     * @return
     */
    public boolean isExternalLdapUser() {
        return externalLdapUser;
    }

    public void setExternalLdapUser(boolean externalLdapUser) {
        this.externalLdapUser = externalLdapUser;
    }

    public boolean isFromPublicAPI() {
        return fromPublicAPI;
    }

    public void setFromPublicAPI(boolean fromPublicAPI) {
        this.fromPublicAPI = fromPublicAPI;
    }

    public boolean isInstanceAdmin() {
        return instanceAdmin;
    }

    public void setInstanceAdmin(boolean instanceAdmin) {
        this.instanceAdmin = instanceAdmin;
    }
}
