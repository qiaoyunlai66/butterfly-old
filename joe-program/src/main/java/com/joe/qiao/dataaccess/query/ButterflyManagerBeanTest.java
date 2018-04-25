package com.joe.qiao.dataaccess.query;

import com.joe.qiao.dataaccess.search.Orderby;
import com.joe.qiao.domain.json.JSONHelper;
import com.joe.qiao.model.entity.Butterfly;

import java.util.List;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 */
public class ButterflyManagerBeanTest {
    ButterflyManager butterflyManager = new ButterflyManagerBean();
    public static void main(String[] args) {
        ButterflyManagerBeanTest bt = new ButterflyManagerBeanTest();
         bt.testSave();
       // bt.testGetList();
       // bt.testRemove();
       // bt.testRetrieve();
    }
    private void testGetList(){
        List<Butterfly> butterflyList = butterflyManager.findByName("newButterfly3");
        if(butterflyList!=null){
            for(Butterfly butterfly:butterflyList){
                System.out.println("Butterfly: "+butterfly.getName());
            }
        }
    }
    
    private void testSave(){
        Butterfly butterfly =  new Butterfly();
        butterfly.setName("blackButterfly"+Math.random());
      //  butterfly.setId(152);
        butterflyManager.saveOrUpdate(butterfly);
    }

    private void testRemove(){
        butterflyManager.remove(9959l);
    }
    
    private void testRetrieve(){
        List<Butterfly> butterflyList = butterflyManager.retrieve(0,1,new Orderby[]{new Orderby("id",false)});
        try {
            System.out.println(JSONHelper.toJsonJackSonWithPrettyPrint(butterflyList));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
