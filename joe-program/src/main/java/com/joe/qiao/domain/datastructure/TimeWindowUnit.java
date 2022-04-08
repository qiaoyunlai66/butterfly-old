/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.joe.qiao.domain.datastructure;

import java.util.Calendar;

/**
 *
 * @author mli
 */
public enum TimeWindowUnit {
    Minute(60),
    Hourly(3600),
    Daily(24 * Hourly.seconds),
    Weekly(7 * Daily.seconds),
    Monthly(30 * Daily.seconds),
    Quarter(3L * Monthly.seconds),
    Year(4L * Quarter.seconds);
    
    private long seconds;
    
    public final static String SHORT_UNIT_PATTERN ="[hdwmqy]";
    
    private TimeWindowUnit(long second) {
        this.seconds = second;
    }

    /**
     * 
     * @return
     */
    public long toSeconds()
    {
    	return seconds;
    }
    
    /**
     * 
     * @return
     */
    public long toMilliSecond() {
        return seconds * 1000L;
    }

    /**
     * Return the name of the time unit without "ly" suffix
     *  or the key of locale name.
     * 
     * @return
     */
    public String toShortString()
    {
    	switch (this.ordinal())
    	{
    	case 0: return "Minute";
    	case 1: return "Hour";
    	case 2: return "Day";
    	case 3: return "Week";
    	case 4: return "Month";
    	case 5: return "Quarter";
    	case 6: return "Year";
    	}
    	return "";
    }
    
    public String toLocalShortKey()
    {
    	switch (this.ordinal())
    	{
    	case 0: return "label.minute";
    	case 1: return "label.hour";
    	case 2: return "label.day";
    	case 3: return "label.week";
    	case 4: return "label.month";
    	case 5: return "label.quarter";
    	case 6: return "label.year";
    	}
    	return "";
    }
    
    public String toLocalPlurKey()
    {
    	switch (this.ordinal())
    	{
    	case 0: return "label.minutes";
    	case 1: return "label.hours";
    	case 2: return "label.days";
    	case 3: return "label.weeks";
    	case 4: return "label.months";
    	case 5: return "label.quarters";
    	case 6: return "label.years";
    	}
    	return "";
    }
    
    
    /**
     * Return the pluralize name of the time unit without "ly" suffix
     *  or the key of locale name.
     * 
     * @return
     */
    public String toPluralize()
    {
    	switch (this.ordinal())
    	{
    	case 0: return "Minutes";
    	case 1: return "Hours";
    	case 2: return "Days";
    	case 3: return "Weeks";
    	case 4: return "Months";
    	case 5: return "Quarters";
    	case 6: return "Years";
    	}
    	return "";
    }
    
    
    public int toCalendarField()
    {
    	if (ordinal() == Minute.ordinal())
    	{
    		return Calendar.MINUTE;
    	}
    	
    	if (ordinal() == Hourly.ordinal())
    	{
    		return Calendar.HOUR_OF_DAY;
    	}
    	
    	if (ordinal() == Daily.ordinal())
    	{
    		return Calendar.DAY_OF_YEAR;
    	}
    	if (ordinal() == Weekly.ordinal())
    	{
    		return Calendar.WEEK_OF_YEAR;
    	}
    	if (ordinal() == Monthly.ordinal() || ordinal() == Quarter.ordinal())
    	{
    		return Calendar.MONTH;
    	}
    	
    	if (ordinal() == Year.ordinal())
    	{
    		return Calendar.YEAR;
    	}
    	
    	return -1;
    	
    }

	public static TimeWindowUnit convertShort(String unitShort)
    {
		if ("h".equalsIgnoreCase(unitShort))
		{
			return Hourly;
		}
	    if ("d".equalsIgnoreCase(unitShort))
	    {
	    	return Daily;
	    }
	    if ("w".equalsIgnoreCase(unitShort))
	    {
	    	return Weekly;
	    }
	    if ("m".equalsIgnoreCase(unitShort))
	    {
	    	return Monthly;
	    }
	    if ("q".equalsIgnoreCase(unitShort))
	    {
	    	return Quarter;
	    }
	    if ("y".equalsIgnoreCase(unitShort))
	    {
	    	return Year;
	    }
	    return null;
    }
}
