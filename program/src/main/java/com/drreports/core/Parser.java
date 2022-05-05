package com.drreports.core;

/**
 * @author Joe Qiao
 * @Date 22/01/2018.
 */
public interface Parser<T> {
    boolean parse();
    T getResult();
}
