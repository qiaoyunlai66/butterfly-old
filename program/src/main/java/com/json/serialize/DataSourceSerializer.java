package com.json.serialize;

import com.drreports.global.JRBeanCollectionPaginationDataSource;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import com.framework.logging.PhLogger;
import com.helper.JSONHelper;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.collections.CollectionUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

public class DataSourceSerializer extends StdSerializer<JRDataSource> {

    public DataSourceSerializer(Class<JRDataSource> t) {
        super(t);
    }

    private static final PhLogger logger = PhLogger.getLogger(DataSourceSerializer.class);


    public DataSourceSerializer() {
        super(JRDataSource.class);
    }

    @Override
    public void serialize(JRDataSource value, JsonGenerator gen, SerializerProvider provider) {

        if(value == null){
            return;
        }

        Collection data = null;

        if(value instanceof JRBeanCollectionDataSource){
            data =  ((JRBeanCollectionDataSource) value).getData();
        }else if(value instanceof JRBeanCollectionPaginationDataSource){
            JRBeanCollectionPaginationDataSource dataSource = (JRBeanCollectionPaginationDataSource) value;
            if(CollectionUtils.isNotEmpty(dataSource.getData())) {
                int end = dataSource.getStart()+dataSource.getSize();
                if(end<dataSource.getData().size()){
                    data = ((ArrayList) dataSource.getData()).subList(dataSource.getStart(), end);
                }else {
                    data =dataSource.getData();
                }
            }
        }

        if(CollectionUtils.isEmpty(data)){
            return;
        }

        try {
            String s = JSONHelper.toJackjson(data);
            gen.writeRawValue(s);
        } catch (Exception e) {
            logger.logCommonError(e);
        }

    }

}
