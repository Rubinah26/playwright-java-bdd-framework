package utilities;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();

    public static void loadProperties() {
        // Reads directly from src/test/resources/config.properties
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("Could not find config.properties in src/test/resources/");
            }
            properties.load(input);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        return value != null ? value.trim() : null;
    }
}
//“I use a ConfigReader utility to read configuration values from a properties file.
// This keeps things like the application URL and other settings outside the code,
// so I can change them easily without modifying my test classes.”
//
//One important fix: your path says resoures; it should normally be resources.
// Also, e.printStackTrace() after throw will never execute.