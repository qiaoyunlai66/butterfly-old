package com.joe.qiao.connectwise.dataintegrate;

import com.joe.qiao.connectwise.bean.Method;
import com.joe.qiao.connectwise.bean.CWBean;
import com.joe.qiao.connectwise.core.CWRestClient;
import com.joe.qiao.connectwise.core.DataIntegratorManagement;
import org.apache.http.auth.AuthenticationException;

import java.io.IOException;
import java.net.URISyntaxException;

/**
 * @author Joe Qiao
 * @Date 15/01/2018.
 */
public class RestDataIntegratorManagement implements DataIntegratorManagement {
    protected CWBean cwBean;
    protected Method method;
    private int status;
    CWRestClient client;

    public RestDataIntegratorManagement(CWBean cwBean, Method method) {
        this.cwBean = cwBean;
        this.method = method;
    }

    @Override
    public void sendRequest(){
        if(method==null){
            System.out.println("Error : please set Http method..");
        }else if(method==Method.GET){
            if(client==null){
                client = new CWRestClient(cwBean);
            }
            try {
                status = client.executeGetMethod();
            } catch (IOException e) {
                e.printStackTrace();
            } catch (URISyntaxException e) {
                e.printStackTrace();
            } catch (AuthenticationException e) {
                e.printStackTrace();
            }
        }else if(method==Method.DELETE){
            if(client==null){
                client = new CWRestClient(cwBean);
            }
            try {
               status = client.executeDeleteMethod();
            } catch (IOException e) {
                e.printStackTrace();
            } catch (URISyntaxException e) {
                e.printStackTrace();
            } catch (AuthenticationException e) {
                e.printStackTrace();
            }
        }
    }

    public int getStatus() {
        return status;
    }

    public String getResult() {
        return client==null?"":client.getRestResultMessage();
    }
}
