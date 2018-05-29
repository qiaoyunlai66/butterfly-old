package com.joe.qiao.drreports.placeholder;



import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 10/05/2018.
 */
public class PlaceHolderConvertor{
    public final static String PLACE_HOLDER_REPORTID ="\\$_REPORT_ID_\\$";
    public final static String PLACE_HOLDER_CUSTOMIZE_REPORT_GLOBAL_PATH = "\\$_CUSTOMIZE_REPORT_GLOBAL_PATH_\\$";
    public final static String PLACE_HOLDER_CURRENT_TEMPLATE_PATH = "\\$_CURRENT_TEMPLATE_PATH_\\$";
    
    public Pattern pattern;

    public PlaceHolderConvertor(String placeHolder )
    {
        this.pattern = Pattern.compile( placeHolder );
    }

    public String format( String text, String... args )
    {
        if ( args == null || args.length == 0 )
        {
            return text;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Matcher matcher = pattern.matcher( text );
        int argsIndex = 0;
        while ( matcher.find() )
        {
            matcher.appendReplacement( stringBuffer, args[argsIndex] );
            if(argsIndex<args.length-1)argsIndex++;
        }
        matcher.appendTail( stringBuffer );
        return stringBuffer.toString();
    }
    
}
