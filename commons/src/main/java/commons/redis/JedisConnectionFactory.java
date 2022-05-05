package commons.redis;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;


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
}
