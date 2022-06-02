package com.redis;

import com.framework.logging.PhLogger;
import com.redis.publish.Publishers;
import com.redis.publish.publisher.HeartBeatPublisher;
import org.apache.commons.lang.StringUtils;

import java.security.MessageDigest;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/5/10
 */
public class RedisHelper {
    private final static PhLogger logger = PhLogger.getLogger(RedisHelper.class);

    public enum Channel{
        JSREPORT_RESULT_CHANNEL("jsreport_result_channel"),
        JSREPORT_CHANNEL("jsreport_channel");

        private String channel;

        Channel(String channel) {
            this.channel = channel;
        }

        public String getChannel() {
            return channel;
        }
        @Override
        public String toString() {
            return getChannel();
        }
    }

    public static String getHash(String str) throws Exception {

        if (StringUtils.isBlank(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder().append(str).append(new Double(Math.random()).longValue()).append(System.currentTimeMillis());
        MessageDigest md = MessageDigest.getInstance("MD5");
        md.update(sb.toString().getBytes());
        byte byteData[] = md.digest();
        StringBuilder sb1 = new StringBuilder();

        for (int i = 0; i < byteData.length; i++) {
            sb1.append(Integer.toString((byteData[i] & 0xff) + 0x100, 16).substring(1));
        }

        return sb1.toString();

    }
}
