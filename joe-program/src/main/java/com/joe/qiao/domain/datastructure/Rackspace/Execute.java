package com.joe.qiao.domain.datastructure.Rackspace;


import com.joe.qiao.domain.json.JSONHelper;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Joe Qiao
 * @Date 02/11/2019.
 */
public class Execute {
    public static void main(String[] args) {
        //new Execute().test();
        new Execute().map();
    }

    public void map(){
        Map map = new HashMap();
        map.put(null,null);
        map.put("qiao","qiao");
        map.put("yun","yun");
        try {
            String mapjson = JSONHelper.toJsonJackSonWithPrettyPrint(map);
            System.out.println(mapjson);
            Map<String,String> map1 = JSONHelper.fromJsonJackSon(mapjson,HashMap.class);
            System.out.println("ee");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void test(){
        Data data = new Data();
        Auth auth = new Auth();
        PasswordCredentials passwordCredentials = new PasswordCredentials();
        passwordCredentials.setUsername("account");
        passwordCredentials.setPassword("password");
        auth.setPasswordCredentials(passwordCredentials);
        RaxDomain raxDomain = new RaxDomain();
        raxDomain.setName("Rackspace");
        auth.setRaxDomain(raxDomain);
        data.setAuth(auth);
        try {
            String res = JSONHelper.toJsonJackSon(data);
            System.out.println(res);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
