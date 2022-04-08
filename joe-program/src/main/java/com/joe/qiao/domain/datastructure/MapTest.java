package com.joe.qiao.domain.datastructure;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Created by Joe Qiao on 06/01/2018.
 */
public class MapTest {
    public static void main(String[] args) {
        System.out.println(hash("qiao"));
        System.out.println();
        System.out.println(3^4);
        System.out.println(18>>>16);
        //new MapTest().testRegex();
        //new MapTest().testClass();
        new MapTest().test4();
    }

    private void test4() {
        ByteBuffer bb = ByteBuffer.allocate(3);
        byte[] attrIdBytes = new byte[2];
        int newCapacity = (int) (bb.capacity()*2);

        if(newCapacity==0){
            newCapacity = 2;
        }

        while (newCapacity<(bb.capacity()+attrIdBytes.length)){
            newCapacity = newCapacity*2;
        }
        System.out.println("c="+newCapacity);
    }


    private void testClass() {

        MapTest clazz = new MapTest();

        String[] valueList = "1".split(":");
        Pattern p = Pattern.compile("[/?\":|]");
        System.out.println(p.matcher("aasd/1243-+").find());

        // System.out.println("..dsd.j/son".contains("/"));

       // System.out.println("tt-"+"er".equals(null)+"-tt");

    }

    private void testRegex() {
        Pattern p1 = Pattern.compile("[ !\"#\\$%&'()*+,-./:;<=>?@\\[\\]^_`\\{|}~]",Pattern.CASE_INSENSITIVE);
        Pattern p2 = Pattern.compile("^[a-zA-Z_]{1}[a-zA-Z0-9_]{1,30}$",Pattern.CASE_INSENSITIVE);
        String qs = "ph_drq_rule.active = false-3356";
        String rep = Matcher.quoteReplacement("2324$j/oe");
        System.out.println(rep);
        System.out.println(qs.replaceAll("ph_drq_rule\\.active = false", rep));

        if(p2.matcher("_e").find()){
            System.out.println(true);
        }else{
            System.out.println(false);;
        }
    }


    private void testSameKey(){
        Map<Long,String> map = new HashMap();
        map.put(null,null);
        map.put(0l,"qiao");
        map.put(1l,"yun");
        map.put(2l,"yun");
        map.put(3l,"333");
        map.remove(6l);
        map.put(1l,"test1");
        for(Long l:map.keySet()){
            System.out.println(l+": "+map.get(l));
        }
        long i=1L;
        System.out.println(map.get(i));
    }
    static final int hash(Object key) {
        int h;
        h=key.hashCode();
        int h1= h>>>16;
        return (key == null) ? 0 : (h = key.hashCode()) ^ (h >>> 16);
    }
}
