package com.joe.qiao.domain.datastructure;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Joe Qiao on 06/01/2018.
 */
public class MapTest {
    public static void main(String[] args) {
        System.out.println(hash("qiao"));
        System.out.println();
        System.out.println(3^4);
        System.out.println(18>>>16);
        new MapTest().testSameKey();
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
