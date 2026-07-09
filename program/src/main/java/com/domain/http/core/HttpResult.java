package com.domain.http.core;

import org.apache.http.auth.AuthenticationException;

import java.io.IOException;

public interface HttpResult {
    String get() throws AuthenticationException, IOException;
}
