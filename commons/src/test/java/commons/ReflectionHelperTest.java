package commons;

import junit.framework.TestCase;
import com.framework.logging.PhLogger;
import com.framework.logging.bean.LogMessage;

import java.util.List;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/6/2
 */
public class ReflectionHelperTest extends TestCase {

    private final static PhLogger logger = PhLogger.getLogger(ReflectionHelperTest.class);

    public void testReflectionHelperTest() {
        try {
            doTest();
        } catch (Exception e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR, e);
        }
    }

    private void doTest() throws Exception {

       List<String> clazzList = ReflectionHelper.scan("org.quartz");
       StringBuilder sb = new StringBuilder();
       for(String clazz:clazzList){
           sb.append("\n");
           sb.append(clazz);
       }
//       Set<Class> clazzList = ReflectionHelper.findAllClassesUsingReflectionsLibrary("org.quartz");
//       StringBuilder sb = new StringBuilder();
//       for(Class clazz:clazzList){
//           sb.append("\n");
//           sb.append(clazz.getName());
//       }
       logger.info(clazzList.size()+"\n"+sb.toString());

    }


}