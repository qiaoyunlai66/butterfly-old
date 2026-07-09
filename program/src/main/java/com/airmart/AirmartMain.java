package com.airmart;

import com.domain.fileparser.FileWriterHelper;
import com.domain.http.HttpClientUtil;
import com.helper.JSONHelper;

public class AirmartMain {

    public static void main(String[] args) {
        try {
           // new AirmartMain().run();
           // new AirmartMain().getContactInfo(1387646l);
            String[] sp = new String[0];
            String[] s = " ".split(" ");
            System.out.println(s[0]);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void getContactInfo(long orderId) throws Exception{
        String result = HttpClientUtil.newCommonHttp("https://ts-api.goairmart.com/v1/seller/transaction/"+orderId,"523858358@qq.com","tuancan123").get();

        System.out.println(result);
    }

    private void run() throws Exception {

        String result = HttpClientUtil.newCommonHttp("https://shop.goairmart.com/en/s/group/48687/info/order","523858358@qq.com","tuancan123").get();

        System.out.println(result.indexOf("{\"content\":[{\"id"));
        String json = result.substring(result.indexOf("{\"content\":[{\"id"),result.indexOf("\"section_type\":\"order\"")+23);

        Order order = JSONHelper.fromJackJson(json,Order.class);

        for(int i =0;i<5;i++) {
            String fileter = Week.values()[i].getChinese();
            String fileName =  Week.values()[i].name();
            FileWriterHelper.writeToPath("/Users/joeqiao/Downloads/"+fileName+"_order1.csv", order.getorders(fileter));
        }
        System.out.println(json);
    }

}

enum Week{

    Monday("周一"),Tuesday("周二"),Wednesday("周三"),Thursday("周四"),Friday("周五");

    String chinese;

    Week(String lable) {
        this.chinese = lable;
    }

    public String getChinese() {
        return chinese;
    }

    public void setChinese(String chinese) {
        this.chinese = chinese;
    }
}
