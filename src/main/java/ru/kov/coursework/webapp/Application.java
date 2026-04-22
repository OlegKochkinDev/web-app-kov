package ru.kov.coursework.webapp;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.kov.coursework.webapp.property.PropertyManager;

import java.io.IOException;

public class Application {

    private static final Logger log = LogManager.getLogger();

    public static void main(String[] args) {

        PropertyManager propertyManager;
        int port = -1;
        int threadCount = -1;
        try {
            PropertyManager.loadProperties();
            propertyManager = PropertyManager.properties();
            port = Integer.parseInt(propertyManager.getProperty("server.port"));
            threadCount = Integer.parseInt(propertyManager.getProperty("server.threadCount"));
        } catch (IOException e) {
            log.info("Failed to load properties", e);
        }

        if (port > 0 && threadCount > 0) {
            log.info("port: " + port + " threadCount: " + threadCount);
        } else {
            if (!(args.length > 1)) {
                log.fatal("Не удалось загрузить данные о порте и количестве потоков из аргументов");
                return;
            } else {
                port = Integer.parseInt(args[0]);
                threadCount = Integer.parseInt(args[1]);
            }
        }

        HttpServer server = new HttpServer(port, threadCount);
        server.start();
    }


}

