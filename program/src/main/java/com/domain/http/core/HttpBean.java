package com.domain.http.core;

import com.connectwise.global.UrlParameter;
import org.apache.http.client.utils.URIBuilder;

import java.net.URI;
import java.net.URISyntaxException;

/**
 * @author Joe Qiao
 * @Date 14/01/2018.
 */
public class HttpBean {
    protected String user;
    protected String password;
    protected URI uri;

    public HttpBean(String user, String password, String url) throws URISyntaxException {
        this.user = user;
        this.password = password;
        uri = new URI(url);
    }

    public HttpBean() {

    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public URI getUri() {
        return uri;
    }

    public void setUri(URI uri) {
        this.uri = uri;
    }
}
