package com.json.serialize;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import com.framework.logging.PhLogger;
import com.helper.JSONHelper;
import net.sf.dynamicreports.report.builder.column.TextColumnBuilder;
import net.sf.dynamicreports.report.builder.expression.ValueExpression;

import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

public class TextColumnSerializer extends StdSerializer<TextColumnBuilder[]> {

    private static final PhLogger logger = PhLogger.getLogger(TextColumnSerializer.class);

    public TextColumnSerializer(Class<TextColumnBuilder[]> t) {
        super(t);
    }

    public TextColumnSerializer() {
        super(TextColumnBuilder[].class);
    }

    @Override
    public void serialize(TextColumnBuilder[] value, JsonGenerator gen, SerializerProvider provider) throws IOException {

        if(value==null||value.length==0){
            return;
        }

        Map<String,String> ret = new TreeMap<>();
        for(TextColumnBuilder textColumnBuilder : value){
           if(textColumnBuilder.getColumn().getTitleExpression() instanceof ValueExpression){
               ValueExpression<String> valueExpression = (ValueExpression) textColumnBuilder.getColumn().getTitleExpression();
               String v = valueExpression.evaluate(null);
//               if(QueryReportTemplate.RANK.equals(v)){
//                   ret.put("field0",v);
//               }else {
                   ret.put(textColumnBuilder.getColumn().getName(), v);
              // }

           }
        }

        try {
            gen.writeRawValue(JSONHelper.toJackjson(ret.values()));
        } catch (Exception e) {
          //  logger.logCommonError(e);
        }

    }

}
