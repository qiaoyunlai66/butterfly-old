package com.joe.qiao.domain.datastructure;

import com.joe.qiao.domain.json.JSONHelper;
import org.json.JSONObject;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2021/3/19
 */
public class JsonTest {
    public static void main(String[] args) {
        try {
            new JsonTest().test1();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void test1() throws Exception {
        String json = "{\n" +
                "        \"position\": 0,\n" +
                "        \"type\": \"png\",\n" +
                "        \"path\": \"/Users/qiaoyunlai/opt/test/image/fortinet.png\",\n" +
                "        \"width\": 160,\n" +
                "        \"height\": 32,\n" +
                "        \"fixed\": true,\n" +
                "        \"horizontalAlignment\": \"LEFT\"\n" +
                "      }";
        Status status = new Status();
        status.setId(7);
        JSONObject JsonObject= new JSONObject(json);
        JsonObject.put("status",new JSONObject(JSONHelper.toJsonJackSon(status)));
        System.out.printf(JsonObject.toString());

    }
}
class Status{
    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
