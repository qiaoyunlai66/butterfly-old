package commons;

import com.framework.logging.PhLogger;

import java.io.File;
import java.io.FileNotFoundException;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 2022/6/3
 */
public class SystemHelper {

    private final static PhLogger logger = PhLogger.getLogger(SystemHelper.class);

    public static String getLog4jPropertiesPath() throws FileNotFoundException {

        /**
         *   useDir: supposed to be /Users/joeqiao/projects/butterfly/XXXX
         */
        String path = System.getProperties().get("user.dir").toString();

        int pos = path.lastIndexOf("/");

        if (pos > -1) {

            path = path.substring(0, pos) + "/resources/log4j.properties";

        }

        File file = new File(path);

        if(!file.exists()){
            throw new FileNotFoundException("Invalid path " + path );
        }

        return path;

    }

}
