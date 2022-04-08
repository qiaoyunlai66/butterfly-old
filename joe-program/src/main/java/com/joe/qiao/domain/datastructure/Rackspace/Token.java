package com.joe.qiao.domain.datastructure.Rackspace;

import com.joe.qiao.domain.fileparser.FileReaderHelper;
//import com.sun.javafx.tk.TKClipboard;
import org.json.JSONObject;

import java.io.IOException;

/**
 * @author Joe Qiao
 * @Date 02/25/2019.
 */
public class Token {
    public static final String SERVICE_CLOULD = "cloud";
    public static final String SERVICE_INTERNAL = "internal";
    public static final String SERVICE_CTKAPI = "ctkapi";

    private String getToken(String json, String service) {
        JSONObject jsonObject = new JSONObject(json);
        if (jsonObject != null) {
            if (SERVICE_CLOULD.equals(service) || SERVICE_INTERNAL.equals(service)) {
                JSONObject access = jsonObject.getJSONObject("access");
                if (access != null) {
                    JSONObject tn = access.getJSONObject("token");
                    if (tn != null) {
                        Object o = tn.get("id");
                        if (o != null) {
                            return o.toString();
                        }
                    }
                }
            } else if (SERVICE_CTKAPI.equals(service)) {
                return jsonObject.getString("authtoken");
            }
        }
        return null;
    }

    public static void main(String[] args) {
        String token = null;
        try {
            token = new Token().getToken(FileReaderHelper.parseFile("/Users/joeqiao/stackoverflow/projects/butterfly/resources/material/Rackspace/token2.json"),SERVICE_CTKAPI);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println(token);
    }
}