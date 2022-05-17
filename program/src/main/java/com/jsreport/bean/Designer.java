package com.jsreport.bean;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.EnumUtils;

import java.util.*;

public class Designer {

    private List<Map<String,String>> properties = new ArrayList<>();

    enum Type{
        CHART("CHART"),TABLE("TABLE");
        private String value;

        Type(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    @JsonCreator
    public Designer(@JsonProperty("reports") List<Report> reports) {

        if(CollectionUtils.isNotEmpty(reports)){

            for(Report report:reports){
                properties.addAll(report.getProperties());
            }

        }

    }

    public List<Map<String, String>> getProperties() {
        return properties;
    }
}
class Report{

    private List<Map<String,String>> properties = new ArrayList<>();

    @JsonCreator
    public Report(@JsonProperty("design") Design design) {

        if(design!=null&&CollectionUtils.isNotEmpty(design.getProperties())){
            properties.addAll(design.getProperties());
        }

    }

    public List<Map<String, String>> getProperties() {
        return properties;
    }

    public void setProperties(List<Map<String, String>> properties) {
        this.properties = properties;
    }
}
class Design{

    private List<Map<String,String>> properties = new ArrayList<>();

    @JsonCreator
    public Design(@JsonProperty("children") List<Child> children) {

        if(CollectionUtils.isNotEmpty(children)){

            for(Child child:children){

                properties.addAll(child.getProperties());

            }

        }

    }

    public List<Map<String, String>> getProperties() {
        return properties;
    }
}

class Child {
    private List<Map<String,String>> properties = new ArrayList<>();
    private Map<String,String> map;

    @JsonProperty("children")
    public void doSetter(List<Child> children){

        if(CollectionUtils.isNotEmpty(children)){
            for(Child child:children){
                properties.addAll(child.getProperties());
            }
        }

    }

    @JsonProperty("type")
    public void doSetter(String type){
        if(map==null){
            map=new HashMap<>();
        }

        if (EnumUtils.isValidEnum(Designer.Type.class,type)) {

            properties.add(map);
            map.put("type",type);

        }

    }

    @JsonAnySetter
    public void doSetter(String key,String value){
        if(map==null){
            map=new HashMap<>();
        }
        map.put(key,value);
    }

    public List<Map<String, String>> getProperties() {
        return properties;
    }
}



