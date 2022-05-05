package commons.redis;

import junit.framework.TestCase;

public class JedisConnectionFactoryTest extends TestCase {

    public void testGetInstance() {

        JedisConnectionFactory.getInstance().jedis().set("test","qiao");

    }

}