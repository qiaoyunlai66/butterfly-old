package com.domain.bean;

import com.fasterxml.jackson.annotation.JsonRawValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import commons.json.deserialize.JsonRawDeserializer;

public class JsonRaw {
    private String name;

    @JsonRawValue
    @JsonDeserialize(using = JsonRawDeserializer.class)
    private String json;

    public JsonRaw(String name, String s) {
        this.name = name;
        this.json=s;
    }

    public JsonRaw(){}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getJson() {
        return json;
    }

    public void setJson(String json) {
        this.json = json;
    }
}