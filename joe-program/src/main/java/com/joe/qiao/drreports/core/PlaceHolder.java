package com.joe.qiao.drreports.core;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.joe.qiao.drreports.placeholder.ReportPlaceHolder;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 15/05/2018.
 * this interface is used to extend PlaceHolder
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "class"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = ReportPlaceHolder.class, name = "ReportPlaceHolder"),
})
public interface PlaceHolder<R,T> {
    R placeHolder(T t);
}
