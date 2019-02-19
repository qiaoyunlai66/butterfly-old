package com.joe.qiao.domain.datastructure.Rackspace;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @author Joe Qiao
 * @Date 02/11/2019.
 */
public class Auth {
    private PasswordCredentials passwordCredentials;

    @JsonProperty("RAX-AUTH:domain")
    private RaxDomain raxDomain;

    public PasswordCredentials getPasswordCredentials() {
        return passwordCredentials;
    }

    public void setPasswordCredentials(PasswordCredentials passwordCredentials) {
        this.passwordCredentials = passwordCredentials;
    }

    public RaxDomain getRaxDomain() {
        return raxDomain;
    }

    public void setRaxDomain(RaxDomain raxDomain) {
        this.raxDomain = raxDomain;
    }

}
