package com.drreports.element;

import com.drreports.core.Element;
import net.sf.dynamicreports.report.builder.component.ComponentBuilder;

import java.util.List;

/**
 * @author Joe Qiao
 * @Date 24/01/2018.
 */
public class RectangleElement implements Element{
    private List<Element> elements;
    private String bgColorHex;
    
    @Override
    public ComponentBuilder build() {
        if(elements==null||elements.size()<1){
            return null;
        }
        for(Element element:elements){
          
        }
        return null;
    }

    public List<Element> getElements() {
        return elements;
    }

    public void setElements(List<Element> elements) {
        this.elements = elements;
    }

    public String getBgColorHex() {
        return bgColorHex;
    }

    public void setBgColorHex(String bgColorHex) {
        this.bgColorHex = bgColorHex;
    }
}
