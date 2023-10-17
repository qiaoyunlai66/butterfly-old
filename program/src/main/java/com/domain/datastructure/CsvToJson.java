package com.domain.datastructure;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvParser;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import com.helper.JSONHelper;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class CsvToJson {

    public static void main(String[] args) {
        try {
           // new CsvToJson().csvToJson();
           // new CsvToJson().csvToJsonMap();
            new CsvToJson().csvToArray();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void csvToArray() throws Exception{

        MappingIterator<List<Object>> rows = new CsvMapper().
                enable(CsvParser.Feature.WRAP_AS_ARRAY)
                  .readerFor(List.class)
                .readValues("item,quantity,unitPrice\n" +
                "\"No. 9 Sprockets\",12,1.23\n" +
                "\"Widget (10mm)\",4,3.45");

        System.out.println(JSONHelper.toJackjson(rows.readAll()));

    }

    private void csvToJsonMap() throws Exception {
        CsvMapper csvMapper = new CsvMapper();
        CsvSchema csvSchema = csvMapper.typedSchemaFor(Map.class).withHeader();
        MappingIterator<Map<String, String>> it = csvMapper.readerFor(Map.class)
                .with(csvSchema.withColumnSeparator(','))
                .readValues("item,quantity,unitPrice\n" +
                        "\"No. 9 Sprockets\",12,1.23\n" +
                        "\"Widget (10mm)\",4,3.45");
        System.out.println(JSONHelper.toJackjson(it.readAll()));

    }

    private void csvToJson() throws IOException {
        CsvSchema orderLineSchema = CsvSchema.emptySchema().withHeader();
        CsvMapper csvMapper = new CsvMapper();
        MappingIterator<OrderLine> orderLines = csvMapper.readerFor(OrderLine.class)
                .with(orderLineSchema)
                .readValues("item,quantity,unitPrice\n" +
                        "\"No. 9 Sprockets\",12,1.23\n" +
                        "\"Widget (10mm)\",4,3.45");
        orderLines.readAll();

        String s = new ObjectMapper()
                .configure(SerializationFeature.INDENT_OUTPUT, true)
                .writeValueAsString(orderLines.readAll());
        System.out.println(s);
    }

}


class OrderLine {
    private String item;
    private int quantity;
    private BigDecimal unitPrice;

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }
}

@JsonPropertyOrder({
        "count",
        "name"
})
abstract class OrderLineForCsv {

    @JsonProperty("name")
    private String item;

    @JsonProperty("count")
    private int quantity;

    @JsonIgnore
    private BigDecimal unitPrice;

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }
}