package com.joe.qiao.domain.datastructure;

import org.apache.commons.lang.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class SplitString {
    public static void main(String[] args) {
        new SplitString().test1();
    }

    private void test1() {
        String s = "report-adhoc-report-1-1618633472356 (1).pdf;report-adhoc-report-1-1621380041741.pdf;report-adhoc-report-1-1621379894510.pdf;report-adhoc-report-1-1621379139688.pdf;report-adhoc-report-1-1621379019834.pdf;report-adhoc-report-1-1621378864732.pdf;report-NameIncident-1619226391382.pdf;report-TicketID1079350baninip-10-0-0-34ip-10-0-0-59100034-1619226012530.pdf;report-tosimple-1-1618633887168.pdf;report-adhoc-report-1-1618633472356.pdf;report-NameIncident-1618013865016.pdf;report-NameIncident-1617844049836.pdf;Bug_0685952_01.png;Bug_0685952_02.png;Bug_0685952_6.3.0 (1433).png;Bug_0690227_6.3.0 (1412).png;Bug_0690227_Login Banner.png;Bug_0705829.png;Bug_0710111_case.png;Bug_0710845.png;Bug_0711551_explorer.png;Bug_0711551_list.png";
        String ss="a;b;c;d;e;f;g;h;i;j;k;l;m;n;o;p;q;r;s;t;u;v;w";
        List<String> l = getSplitValue(ss,";",15);
        for(String s1:l){
            System.out.println(s1);
        }
    }
    private List<String> getSplitValue(String value, String rex, int size){
        List<String> ret = null;
        if(value.split(rex).length<=size){
            ret = new ArrayList();
            ret.add(value);
            return ret;
        }
        String[] values = value.split(rex,size);
        ret = getSplitValue(values[size-1],rex,size);
        ret.add(0,StringUtils.join(values,rex,0,size-1));
        return ret;
    }

}

