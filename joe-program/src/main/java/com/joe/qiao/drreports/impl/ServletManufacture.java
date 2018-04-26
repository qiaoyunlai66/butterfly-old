package com.joe.qiao.drreports.impl;

import com.joe.qiao.drreports.core.Parser;
import com.joe.qiao.drreports.core.Sectional;
import net.sf.dynamicreports.report.exception.DRException;

import java.io.OutputStream;
import java.util.List;

/**
 * @author Joe Qiao
 * @Date 19/01/2018.
 */
public class ServletManufacture extends AbstractManufacture {
    
    OutputStream out;
    public ServletManufacture(Parser<List<Sectional>> parser, OutputStream out){
        this.parser = parser;
        this.out = out;
    }
    @Override
    public void manufacture() throws DRException {
        this.genReport().toPdf(out);
    }
}
