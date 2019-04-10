package com.joe.qiao.domain.datastructure.dataformat;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author Joe Qiao
 * @Date 02/20/2019.
 */
public class Execute {
    public static void main(String[] args) {
        new Execute().testDate();
    }

    private void testDate() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        System.out.println(dateFormat.format(new Date()));

    }
}
