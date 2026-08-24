package utils;

import org.yaml.snakeyaml.Yaml;

import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

public class ConfigManager {
    private static ConfigManager instance;
    private final Map<String, String> values;

    private ConfigManager() {
        values = new LinkedHashMap<>();
        loadProperties("framework-config.properties");
        loadYaml("framework-config.yaml");
    }

    public static ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    private void loadProperties(String fileName) {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream == null) {
                throw new RuntimeException("Config file not found: " + fileName);
            }
            Properties properties = new Properties();
            properties.load(inputStream);
            for (String key : properties.stringPropertyNames()) {
                values.put(key, properties.getProperty(key));
            }
        } catch (IOException e) {
            throw new RuntimeException("Unable to read config file", e);
        }
    }

    private void loadYaml(String fileName) {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream == null) {
                return;
            }
            Yaml yaml = new Yaml();
            Object loaded = yaml.load(inputStream);
            if (loaded instanceof Map<?, ?> map) {
                for (Map.Entry<?, ?> entry : map.entrySet()) {
                    values.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Unable to read YAML config file", e);
        }
    }

    public String getProperty(String key) {
        return values.get(key);
    }

    public String getValue(String key) {
        return getProperty(key);
    }
}
