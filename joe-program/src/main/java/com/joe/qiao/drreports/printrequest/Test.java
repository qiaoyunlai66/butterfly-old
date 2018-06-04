package com.joe.qiao.drreports.printrequest;

import com.joe.qiao.domain.fileparser.FileReaderHelper;
import com.joe.qiao.domain.json.JSONHelper;
import com.joe.qiao.domain.logging.ButterflyLogger;

import java.io.IOException;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 29/05/2018.
 */
public class Test {
    ButterflyLogger logger = ButterflyLogger.getLogger(Test.class);

    public static void main(String[] args) {
        Test testTest = new Test();
        testTest.test();
    }

    void test() {
        try {
//            PrintRequest printRequest = JSONHelper.fromJsonForBoj(FileReaderHelper.parseFile("/Users/qiaoyunlai/stackoverflow/project/butterfly/resources/material/customize-report/printrequest/allincidents/request.json"),PrintRequest.class);
            PrintRequest printRequest = JSONHelper.fromJsonJackSon(FileReaderHelper.parseFile("/Users/qiaoyunlai/stackoverflow/project/butterfly/resources/material/customize-report/printrequest/allincidents/request.json"),PrintRequest.class);
            System.out.println("success");
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
