package com.domain.datastructure;

import com.domain.logging.ButterflyLogger;

import java.io.File;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 20/08/2018.
 */
public class FileTest {
    ButterflyLogger logger = ButterflyLogger.getLogger(FileTest.class);

    public static void main(String[] args) {
        FileTest testFileTest = new FileTest();
        testFileTest.test();
    }

    void test() {
        File file = new File("/rer/erer/ere/ere.json");
        if(!file.exists()){
            System.out.println("null");
        }
    }
}
