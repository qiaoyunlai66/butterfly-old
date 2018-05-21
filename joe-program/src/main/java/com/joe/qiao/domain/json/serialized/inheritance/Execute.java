package com.joe.qiao.domain.json.serialized.inheritance;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.joe.qiao.domain.fileparser.FileWriterHelper;
import com.joe.qiao.domain.json.JSONHelper;
import com.joe.qiao.domain.json.serialized.ReplaceNamingStrategy;
import com.joe.qiao.domain.logging.ButterflyLogger;
import com.joe.qiao.domain.logging.LogMessage;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.*;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 08/05/2018.
 */
public class Execute {
    ButterflyLogger logger = ButterflyLogger.getLogger(Execute.class);

    public static void main(String[] args) {
        Execute testExecute = new Execute();
        //testExecute.PropertyNamingStrategy();
        testExecute.testNull();
    }

    private void testNull() {
        String s =null;
        try {
            String ff= JSONHelper.toJsonJackSon(s);
            System.out.println(ff);
            logger.info(JSONHelper.toJsonJackSon(s));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 将 to json 之后的属性动态的转换成其他属性.
     * sample: {"vehicles":[  -->  {"test":[
     */
    void PropertyNamingStrategy() {

        Car car = new Car("Mercedes-Benz", "S500", 5, 250.0);
        Truck truck = new Truck("Isuzu", "NQR", 7500.0);

        List<Top> tops =  new ArrayList<>();
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(car);
        vehicles.add(truck);
        tops.add(car);
        tops.add(truck);

        Fleet serializedFleet = new Fleet();
        serializedFleet.setVehicles(vehicles);
        serializedFleet.setTop(tops);

        Map<String,String> map = new HashMap<>();
        map.put("vehicles", "test");
        map.put("model","make1");
        
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.setPropertyNamingStrategy(new ReplaceNamingStrategy(map));
            String jsonDataString = mapper.writeValueAsString(serializedFleet);
            System.out.println(jsonDataString);
        }catch (Exception e){
            logger.error(LogMessage.PH_APPSERVER_JOE_PROGRAM_GENERIC_ERROR,e);
        }

    }
}
