package com.domain.http;

import com.domain.http.core.HttpBean;
import com.domain.http.core.HttpResult;
import com.framework.logging.PhLogger;
import com.framework.logging.bean.LogMessage;
import org.apache.http.*;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.methods.*;
import org.apache.http.impl.auth.BasicScheme;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/**
 * Created by Joe Qiao on 2017/4/24.
 */
public class CommonHttpClient implements HttpResult{
    private static final PhLogger logger = PhLogger.getLogger(CommonHttpClient.class);
    private HttpBean httpBean;
    private CloseableHttpClient httpClient;
    protected String resultMessage;

    public HttpBean getHttpBean() {
        return httpBean;
    }

    public String getResultMessage() {
        return resultMessage;
    }

    public void setHttpBean(HttpBean httpBean) {
        this.httpBean = httpBean;
    }

    public CommonHttpClient(HttpBean httpBean){
        this.httpBean = httpBean;
    }

    @Override
    public String get() throws AuthenticationException, IOException {
        if(!initHttpClient()){
            throw new RuntimeException("Http Bad Request: " + HttpStatus.SC_BAD_REQUEST);
        }
        try {
            HttpGet httpGet = new HttpGet(httpBean.getUri());
            execute(httpGet);
            return resultMessage;
        } catch(Exception e){
            resultMessage = e.toString();
            throw e;
        }finally {
            if (httpClient != null) {
                httpClient.close();
            }
        }
    }

    public int executeDeleteMethod() throws IOException, AuthenticationException {
        if(!initHttpClient()){
            return HttpStatus.SC_BAD_REQUEST;
        }
        try {
            HttpDelete httpDelete = new HttpDelete(httpBean.getUri());
            return execute(httpDelete);
        } catch(Exception e){
            resultMessage = e.toString();
            throw e;
        }finally {
            if (httpClient != null) {
                httpClient.close();
            }
        }
    }

    public int executePostMethod(HttpEntity httpEntity) throws Exception {
        if(!initHttpClient()){
            return HttpStatus.SC_BAD_REQUEST;
        }        
        try {
            HttpPost httpPost = new HttpPost(httpBean.getUri());
            if(httpEntity!=null)httpPost.setEntity(httpEntity);
            return execute(httpPost);
        } catch(Exception e){
            resultMessage = e.toString();
            throw e;
        }finally {
            if (httpClient != null) {
                httpClient.close();
            }
        }
    }

    public int executePutMethod(HttpEntity httpEntity) throws Exception{
        if(!initHttpClient()){
            return HttpStatus.SC_BAD_REQUEST;
        }
        try {
            HttpPut httpPut = new HttpPut(httpBean.getUri());
            if(httpEntity!=null)httpPut.setEntity(httpEntity);
            return execute(httpPut);
        } catch(Exception e){
            resultMessage = e.toString();
            throw e;
        }finally {
            if (httpClient != null) {
                httpClient.close();
            }
        }
    }
    
    public Header getAuthenticate(HttpRequestBase httpRequestBase) throws AuthenticationException {
        BasicScheme basicScheme = new BasicScheme(StandardCharsets.UTF_8);
        UsernamePasswordCredentials creds=new UsernamePasswordCredentials(httpBean.getUser(),httpBean.getPassword());
        return basicScheme.authenticate(creds,httpRequestBase,null);
//        return BasicScheme.authenticate(new UsernamePasswordCredentials("fortinet_f+8osRhQPXt6dI1ykl", "esjEnde9VTanEeo2"), "UTF-8", false);
    }

    private int execute(HttpRequestBase httpRequestBase) throws IOException, AuthenticationException {
        httpRequestBase.addHeader(getAuthenticate(httpRequestBase));
        HttpResponse httpResponse = httpClient.execute(httpRequestBase);
        HttpEntity httpEntity = httpResponse.getEntity();
        if(httpEntity!=null)resultMessage = EntityUtils.toString(httpEntity);
        return httpResponse.getStatusLine().getStatusCode();
    }
    
    private boolean initHttpClient(){
        if(httpBean==null||httpBean.getUri()==null){
            return false;
        }
        try {
            logger.info("Reading URL : "+ URLDecoder.decode(httpBean.getUri().toString(),"UTF-8"));
        } catch (UnsupportedEncodingException e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
        }
       // if(httpClient==null)httpClient = HttpClientUtil.getHttpClient(httpBean.getUser(),httpBean.getPassword());
        if(httpClient==null)httpClient = HttpClientUtil.getHttpClient();
        return true;
    }
}
