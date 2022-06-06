package com.drreports.element.core;


import com.drreports.core.Element;
import com.framework.logging.bean.LogMessage;

/**
 * @author Joe Qiao
 * @Date 15/03/2018.
 */
public abstract class PlaceholderElement extends LayoutElement{
    private int index;
    
    public void insertPlaceHolder(int index,Element e){
        if(elements==null)return;
        try {
            elements.add(index, e);
        }catch (Exception exp){
            logger.error(LogMessage.PH_APPSERVER_CUSTOMIZE_BUILD_ELEMENT_ERROR,exp);
        }
    }

    public void insertPlaceHolder(Element e){
        if(elements==null)return;
        try {
            elements.add(index, e);
        }catch (Exception exp){
            logger.error(LogMessage.PH_APPSERVER_CUSTOMIZE_BUILD_ELEMENT_ERROR,exp);
        }
    }
    
    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }
}
