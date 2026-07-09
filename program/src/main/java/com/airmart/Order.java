package com.airmart;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.apache.commons.collections.CollectionUtils;

import java.util.Collections;
import java.util.List;


public class Order {
    @JsonProperty(value = "content")
    private List<Content> contents;

    public List<Content> getContents() {
        return contents;
    }

    public void setContents(List<Content> contents) {
        this.contents = contents;
    }

    public String getorders(String filter) {
        StringBuilder sb = new StringBuilder();
        boolean appendTitle = false;
        for(Content content:getContents()){
            boolean isWen = false;
            String bodyName= null;
            if(CollectionUtils.isNotEmpty(content.getBodyList())) {
                for (Body body : content.getBodyList()) {
                    if (body.name.contains(filter)) {
                        isWen = true;
                        bodyName = body.name;
                    }
                }
            }

            if(isWen){
               if(!appendTitle){
                   appendTitle = true;
                   sb.append("customer Name,Id,Order Id, Order Detail");
               }
               sb.append("\n");
               sb.append(content.getName());
               sb.append(",");
                sb.append(content.getId());
                sb.append(",");

                sb.append(content.getDisplayId());
                sb.append(",");

                sb.append(bodyName);

            }
        }
        return sb.toString();
    }
}

class Content{

    int id;
    @JsonProperty(value = "display_id")
    String displayId;
    @JsonProperty(value = "wx_name")
    String name;
    @JsonProperty(value = "body")
    List<Body> bodyList;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDisplayId() {
        return displayId;
    }

    public void setDisplayId(String displayId) {
        this.displayId = displayId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Body> getBodyList() {
        return bodyList;
    }

    public void setBodyList(List<Body> bodyList) {
        this.bodyList = bodyList;
    }
}

class Body{

    String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

