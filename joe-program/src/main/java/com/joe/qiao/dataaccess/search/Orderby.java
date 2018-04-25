/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.joe.qiao.dataaccess.search;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 */
public class Orderby implements java.io.Serializable {
    private static final long serialVersionUID = -4725331163420658392L;
    private String name;
    private boolean ascending;

    public Orderby() {
    }

    public Orderby(String name) {
        this.name = name;
        this.ascending = true;
    }
    
    public Orderby(String name, boolean ascending) {
        this.name = name;
        this.ascending = ascending;
    }

    public boolean isAscending() {
        return ascending;
    }

    public void setAscending(boolean ascending) {
        this.ascending = ascending;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    
}
