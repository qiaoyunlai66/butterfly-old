package com.domain.bean;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.framework.logging.PhLogger;


import java.util.List;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/16
 */
public class JsonInnerClass {
    private final static PhLogger logger = PhLogger.getLogger(JsonInnerClass.class);
    private String outerName1;
    private String outerName2;

    @JsonProperty("inner")
    public void setInner(List<InnerClass> innerList) throws Exception {
        outerName1 = innerList.get(0).getInnerName();
    }

    public String getOutName(){
        return outerName1;
    }

    static class InnerClass{
        String innerName;

        @JsonProperty("name")
        public void setInnerName(String innerName){
            this.innerName = innerName;
        }


        public String getInnerName(){
            return innerName;
        }
    }
}
