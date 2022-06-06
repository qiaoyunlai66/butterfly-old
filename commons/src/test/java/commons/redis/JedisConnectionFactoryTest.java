package commons.redis;

import com.framework.logging.PhLogger;
import com.framework.logging.bean.LogMessage;
import junit.framework.TestCase;

public class JedisConnectionFactoryTest extends TestCase {

    private final static PhLogger logger = PhLogger.getLogger(JedisConnectionFactoryTest.class);

    public void testGetInstance() {

        try {
            JedisConnectionFactory.getInstance().jedis().set("test", "qiao");
        }catch (Exception e){

            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);

        }

    }

}