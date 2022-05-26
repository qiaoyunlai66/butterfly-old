package com.jsreport.tools;

import com.fasterxml.jackson.databind.util.JSONPObject;
import com.framework.logging.PhLogger;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import commons.json.JSONHelper;
import net.sf.jasperreports.engine.util.JsonUtil;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/19
 */
public class DefinitionHelper {

    private final static PhLogger logger = PhLogger.getLogger(DefinitionHelper.class);

    public String trans(String source, String target) throws Exception {

        List<String> list  = JSONHelper.fromJackJsonList(target, String.class);

       JSONArray jsonArray = new JSONArray(source);
        Iterator it = jsonArray.iterator();
        logger.info("source size:"+jsonArray.length());
        int index = 0;
        int listIndex=0;
        while (it.hasNext()){
            JSONObject jsonObject = (JSONObject) it.next();
            index++;
            jsonObject.remove("reportId");
            jsonObject.put("naturalId",list.get(listIndex));
            if(index==3){
                index=0;
                listIndex++;
            }

        }
        return JSONHelper.toJsonJackSonWithPrettyPrint(jsonArray.toString());

    }

}
