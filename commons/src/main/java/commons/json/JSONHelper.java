package commons.json;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;


import java.io.IOException;
import java.util.*;

/**
 * Created by Joe Qiao on 19/12/2017.
 */
public class JSONHelper {
    /**
     * API JACKSON
     * @param obj
     * @return
     * @throws IOException
     */
    public static String toJackjson(Object obj) throws Exception{
        if(obj == null){
            return null;
        }
        ObjectMapper mapper=new ObjectMapper();
        /**
         * include null value
         */
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        String serialized = mapper.writeValueAsString(obj);
        return serialized;
    }

    /**
     * API JACKSON
     * @param obj
     * @return
     * @throws IOException
     */
    public static String toJsonJackSonWithPrettyPrint(Object obj) throws IOException{
        if(obj == null){
            return null;
        }
        ObjectMapper mapper=new ObjectMapper();
        /**
         * ignore null value
         */
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        /**
         * enable pretty-printing by setting the SerializationFeature.INDENT_OUTPUT
         */
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        String serialized = mapper.writeValueAsString(obj);
        return serialized;
    }

    /**
     * API JACKSON
     * @param json
     * @return
     * @throws IOException
     */
    public static String toJsonJackSonWithPrettyPrint(String json) throws Exception{
        if(StringUtils.isEmpty(json)){
            return null;
        }
       return toJsonJackSonWithPrettyPrint(fromJackJson(json,Object.class));
    }

    /**
     * API JACKSON
     * @param json
     * @param clazz
     * @param <T>
     * @return
     * @throws IOException
     */
    public static <T> T fromJackJson(String json, Class<T> clazz) throws IOException {
        ObjectMapper mapper=new ObjectMapper();
        /**
         * Ignore unknow properties when deserialize json to object
         */
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,false);
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        return mapper.readValue(json,clazz);
    }

    /**
     * Using API JACKSON which support annotation
     * @param json clazz
     * @param clazz
     * @return list of object for json
     * @throws Exception
     */
    public static <T> List<T> fromJackJsonList(String json,Class<T> clazz) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,false);
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        CollectionLikeType collectionLikeType = objectMapper.getTypeFactory().constructCollectionType(
                List.class, clazz);
        return  objectMapper.readValue(json,collectionLikeType);
    }


    /**
     * API JACKSON serialize object to json support interface
     * @param obj
     * @return
     * @throws Exception
     */
    public static String toJsonSerialized(Object obj) throws Exception{
        if(obj == null){
            return null;
        }
        ObjectMapper mapper=new ObjectMapper();
        mapper.enableDefaultTyping();
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        String serialized = mapper.writeValueAsString(obj);
        return serialized;
    }
    
    /**
     * API JACKSON deserialize json to object support interface
     * @param json
     * @param clazz
     * @param <T>
     * @return
     * @throws IOException
     */
    public static <T> T fromJsonDeSerialized(String json, Class<T> clazz) throws IOException {
        ObjectMapper mapper=new ObjectMapper();
        mapper.enableDefaultTyping();
        return mapper.readValue(json,clazz);
    }

    
    
    /**
     * @deprecated 
     *  API gson
     */
    public static <T> List<T> fromJson(String json, Class<T> clazz) throws Exception{
        List<T> rets = (List<T>) new Gson().fromJson(json, new TypeToken<List<T>>(){}.getType());
        return rets;
    }

    /**
     * @API gson
     */
    public static <T> List<T> fromJsonForObjList(String json, Class<T> clazz) throws Exception {
        List<T> ret = new ArrayList<>();
        if(StringUtils.isBlank(json)){
            return ret;
        }
        List list = JSONHelper.fromJsonForBoj(json, ArrayList.class);
        for (Object obj : list) {
            T item = JSONHelper.fromJsonForBoj(JSONHelper.toJackjson(obj), clazz);
            ret.add(item);
        }
        return ret;
    }

    /**
     * API gson
     * @param json
     * @param clazz
     * @param <T>
     * @return
     * @throws Exception
     */
    public static <T> T fromJsonForBoj(String json, Class<T> clazz) throws Exception {
        if(StringUtils.isBlank(json)){
            return null;
        }
        T obj = new Gson().fromJson(json, clazz);
        return obj;
    }

    public static Map<String, String> getMapFromJson(String json, String keyName, String valName) throws Exception {
        Map<String, String> ret = new HashMap<>();
        if(StringUtils.isEmpty(json)){
            return ret;
        }
        JSONArray jsonArray=new JSONArray(json);
        for(Iterator it = jsonArray.iterator(); it.hasNext();){
            JSONObject jsonObejct= (JSONObject) it.next();
            ret.put(jsonObejct.get(keyName).toString(),jsonObejct.get(valName).toString());
        }
        return ret;
    }

    public static String getValue(String json,String... args) {
        JSONObject jsonObject = new JSONObject(json);
        Object obj = jsonObject;
        for(String arg:args){
            obj = ((JSONObject)obj).get(arg);
        }
        return obj==null?null:obj.toString();
    }
}
