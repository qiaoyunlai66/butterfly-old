package com.joe.qiao.drreports.element.core;


import com.joe.qiao.drreports.core.Element;

import java.util.List;

/**
 * @author Joe Qiao
 * @Date 15/03/2018.
 */
public abstract class LayoutElement extends AbstractElement{
    protected List<Element> elements;

    public List<Element> getElements() {
        return elements;
    }

    public void setElements(List<Element> elements) {
        this.elements = elements;
    }
  
}
