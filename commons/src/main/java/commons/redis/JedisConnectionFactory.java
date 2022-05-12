package commons.redis;

import org.apache.commons.io.IOUtils;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisCommands;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

import java.io.ByteArrayOutputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;


public class JedisConnectionFactory {

    private static JedisPool jedisPool;
    
    private static final JedisConnectionFactory jedisConnectionFactory = new JedisConnectionFactory();

    private JedisConnectionFactory() {
        JedisPoolConfig poolConfig = new JedisPoolConfig();
        poolConfig.setTestOnBorrow(true);//testOnBorrow = true;
        poolConfig.setMaxTotal(100);//maxActive = 100;
        poolConfig.setMaxIdle(5);  //maxIdle = 5;
        poolConfig.setMinIdle(1);//minIdle = 1;
        poolConfig.setTestOnReturn(true);//testOnReturn = true;
        poolConfig.setTestWhileIdle(true);//testWhileIdle = true;
        poolConfig.setNumTestsPerEvictionRun(10);//numTestsPerEvictionRun = 10;
        poolConfig.setTimeBetweenEvictionRunsMillis(60000);//timeBetweenEvictionRunsMillis = 60000;
        poolConfig.setMaxWaitMillis(3000);//maxWait = 3000;
        jedisPool = new JedisPool(poolConfig, "localhost", 6379, 0);
    }

    public static JedisConnectionFactory getInstance() {
        return jedisConnectionFactory;
    }
    
    public JedisPool getJedisPool() {
        return jedisPool;
    }

    public Jedis jedis(){
        if(jedisPool == null){
            throw new IllegalStateException("Jedis not initialized.");
        }
        return jedisPool.getResource();
    }

    public void del(byte[] key) {

        Jedis j = jedis();
        try {
            j.del(key);
        } finally {
            close(j);
        }
    }

    public void set(String key, Object value) {
        byte[] kbytes = toByte(key);
        byte[] vbytes = toByte(value);

        Jedis j = jedis();
        try {
            j.set(kbytes, vbytes);
        } finally {
            close(j);
        }
    }

    public static byte[] toByte(Object value){
        byte[] bytes = new byte[0];
        if (value != null) {
            if(value instanceof String || value instanceof Number){
                bytes = (String.valueOf(value)).getBytes();
            } else if (!(value instanceof byte[])) {
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                ObjectOutput out = null;
                try {
                    out = new ObjectOutputStream(bos);
                    out.writeObject(value);
                    out.flush();
                    bytes = bos.toByteArray();
                } catch (Exception e){
                    e.printStackTrace();
                } finally {
                    IOUtils.closeQuietly(bos);
                }
            } else {
                bytes = (byte[]) value;
            }
        }
        return bytes;
    }


    private static void close(JedisCommands j) {
        if (j instanceof Jedis) {
            ((Jedis) j).close();
        }
    }

}
