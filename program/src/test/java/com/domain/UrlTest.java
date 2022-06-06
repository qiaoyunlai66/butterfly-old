package com.domain;

import com.framework.logging.PhLogger;
import junit.framework.TestCase;

import java.net.URL;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/6/3
 */
public class UrlTest extends TestCase {

    public void testUrl(){
        try {
            URL url = new URL("file:/Users/joeqiao/projects/butterfly/resources/log4j.properties");
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
