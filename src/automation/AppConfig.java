package automation;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class AppConfig {

    private final Properties properties = new Properties();

    public AppConfig(String fileName) throws IOException {
        FileInputStream fis = new FileInputStream(fileName);
        properties.load(fis);
        fis.close();
    }

    public String getCommandFile() {
        return properties.getProperty("COMMAND_FILE");
    }

    public String getOutputFile() {
        return properties.getProperty("OUTPUT_FILE");
    }
}