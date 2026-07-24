package com.umang.taskflow.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public class DatabaseManager {

    private static DatabaseManager instance;

    private Connection connection;

    private final String host;
    private final String port;
    private final String database;
    private final String username;
    private final String password;

    private DatabaseManager() {

        Properties properties = new Properties();

        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("application.properties")) {

            if (input == null) {
                throw new RuntimeException("application.properties not found.");
            }

            properties.load(input);

            host = properties.getProperty("db.host");
            port = properties.getProperty("db.port");
            database = properties.getProperty("db.name");
            username = properties.getProperty("db.username");
            password = properties.getProperty("db.password");

            initializeDatabase();

        } catch (IOException e) {
            throw new RuntimeException("Failed to load application.properties", e);
        }
    }

    public static synchronized DatabaseManager getInstance() {

        if (instance == null) {
            instance = new DatabaseManager();
        }

        return instance;
    }

    private void initializeDatabase() {

        try {

            String rootUrl = "jdbc:mysql://" + host + ":" + port +
                    "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

            Connection rootConnection = DriverManager.getConnection(rootUrl, username, password);

            Statement statement = rootConnection.createStatement();

            statement.executeUpdate("CREATE DATABASE IF NOT EXISTS " + database);

            rootConnection.close();

            String dbUrl = "jdbc:mysql://" + host + ":" + port + "/" + database +
                    "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

            connection = DriverManager.getConnection(dbUrl, username, password);

            System.out.println("=================================");
            System.out.println(" Connected to TaskFlow Database");
            System.out.println("=================================");

        } catch (SQLException e) {
            throw new RuntimeException("Database Connection Failed", e);
        }

        SchemaManager schemaManager = new SchemaManager(connection);
        schemaManager.initializeSchema();
    }



    public Connection getConnection() {
        return connection;
    }

}