package commons;

import junit.framework.TestCase;
import com.framework.logging.PhLogger;
import com.framework.logging.LogMessage;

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

//       Set<Class> set = ReflectionHelper.findAllClassesUsingGoogleGuice("org.quartz.core");
     //  Set<Class> set = ReflectionHelper.findAllClassesUsingReflectionsLibrary("commons");

     //  logger.info(JSONHelper.toJackjson(set));
       logger.info("done.");


    }


}