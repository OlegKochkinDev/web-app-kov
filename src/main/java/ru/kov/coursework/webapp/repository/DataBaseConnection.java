package ru.kov.coursework.webapp.repository;

import ru.kov.coursework.webapp.httpExceptions.HttpException;
import ru.kov.coursework.webapp.httpExceptions.InternalServerErrorException;
import ru.kov.coursework.webapp.property.PropertyManager;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DataBaseConnection {

    private Connection connection = null;
    private Statement statement = null;


    public void connect() throws HttpException {
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection(PropertyManager.properties().getProperty("db.url"));
            statement = connection.createStatement();
        } catch (SQLException | ClassNotFoundException e) {
            throw new InternalServerErrorException();
        }
    }

    public Connection getConnection() {
        return connection;
    }

    void disconnect() {
        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }


}