package com.joe.qiao.domain.commons;

import com.joe.qiao.domain.logging.ButterflyLogger;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 10/05/2018.
 */
public class PlaceHolder {
    ButterflyLogger logger = ButterflyLogger.getLogger(PlaceHolder.class);

    public Pattern pattern;

    public PlaceHolder(String placeHolder )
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

    public static void main(String[] args) {
        PlaceHolder placeHolderConverter = new PlaceHolder("\\$_hello_\\$");
        placeHolderConverter.test();
    }
    
    private void test(){
        String s = format("$_hello_$hahahha_$_hello_$_","Hi");
        logger.info(s);
    }
    
}
