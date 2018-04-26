package com.joe.qiao.drreports.element;


import com.joe.qiao.domain.fileparser.FileReaderHelper;
import com.joe.qiao.domain.logging.LogMessage;
import com.joe.qiao.drreports.element.core.AbstractElement;
import com.joe.qiao.drreports.global.GlobalContext;
import net.sf.dynamicreports.report.builder.component.ComponentBuilder;
import net.sf.dynamicreports.report.builder.component.TextFieldBuilder;
import net.sf.dynamicreports.report.constant.Markup;

import java.io.File;

import static net.sf.dynamicreports.report.builder.DynamicReports.cmp;
import static net.sf.dynamicreports.report.builder.DynamicReports.stl;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 26/04/2018.
 */
public class HtmlElement extends AbstractElement{

    private String text;
    private String path;
    @Override
    public ComponentBuilder build() {
        TextFieldBuilder textBuilder = null;
        if(text!=null){
            textBuilder = cmp.text(text);
        }else if(path!=null){
            try {
                String globalPath = GlobalContext.getGlobalContext().getGlobalPath();
                textBuilder = cmp.text(FileReaderHelper.parseFile(globalPath==null?path:globalPath+ File.separator+path));
            } catch (Exception e) {
                logger.error(LogMessage.PH_APPSERVER_CUSTOMIZE_BUILD_ELEMENT_ERROR,e);
                return null;
            }
        }else{
            logger.error(LogMessage.PH_APPSERVER_CUSTOMIZE_BUILD_ELEMENT_ERROR,"No html text found");
            return null;
        }
        if(textBuilder!=null)textBuilder.setStyle(stl.style().setMarkup(Markup.HTML));
        return textBuilder;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
   
}
