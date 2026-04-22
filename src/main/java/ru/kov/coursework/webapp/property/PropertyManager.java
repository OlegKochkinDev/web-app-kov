package ru.kov.coursework.webapp.property;

import ru.kov.coursework.webapp.Application;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class PropertyManager {


    private final Map<String, String> properties = new HashMap<String, String>();
    private static PropertyManager instance;


    private PropertyManager() throws IOException {
        if (instance == null) {
            try (InputStream inputStream = Application.class.getClassLoader().getResourceAsStream("config.properties")) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                String line;
                properties.clear();
                while ((line = reader.readLine()) != null) {
                    properties.put(line.split("=")[0], line.split("=")[1]);
                }
            }
            instance = this;
        }
    }

    public static void loadProperties() throws IOException {
        new PropertyManager();
    }

    public static PropertyManager properties() {
        return instance;
    }

    public String getProperty(String key) {
        return properties.get(key);
    }

    public Map<String, String> getProperties() {
        return properties;
    }

}
