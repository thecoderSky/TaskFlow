package com.umang.taskflow.config;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class SchemaManager {

    private final Connection connection;

    public SchemaManager(Connection connection) {
        this.connection = connection;
    }

    public void initializeSchema() {

        try (Statement statement = connection.createStatement()) {

            // USERS
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS users(
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        username VARCHAR(50) UNIQUE NOT NULL,
                        email VARCHAR(100) UNIQUE NOT NULL,
                        password VARCHAR(255) NOT NULL,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                    )
                    """);

            // CATEGORIES
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS categories(
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        name VARCHAR(50) UNIQUE NOT NULL
                    )
                    """);

            // TASKS
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS tasks(
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        title VARCHAR(150) NOT NULL,
                        description TEXT,
                        priority VARCHAR(20) NOT NULL,
                        status VARCHAR(30) NOT NULL,
                        recurrence_type VARCHAR(30),
                        due_date DATETIME,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        completed_at DATETIME,
                        estimated_minutes INT,
                        actual_minutes INT,
                        category_id INT,
                        user_id INT,
            
                        FOREIGN KEY(category_id)
                            REFERENCES categories(id),
            
                        FOREIGN KEY(user_id)
                            REFERENCES users(id)
                    )
                    """);

            // DEPENDENCIES
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS task_dependencies(
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        task_id INT,
                        depends_on INT,

                        FOREIGN KEY(task_id)
                        REFERENCES tasks(id),

                        FOREIGN KEY(depends_on)
                        REFERENCES tasks(id)
                    )
                    """);

            // NOTIFICATIONS
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS notifications(
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        user_id INT,
                        message TEXT,
                        is_read BOOLEAN DEFAULT FALSE,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                        FOREIGN KEY(user_id)
                        REFERENCES users(id)
                    )
                    """);

            // ACTIVITY LOGS
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS activity_logs(
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        action VARCHAR(255),
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                    )
                    """);

            // TASK HISTORY
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS task_history(
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        task_id INT,
                        old_status VARCHAR(20),
                        new_status VARCHAR(20),
                        changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                        FOREIGN KEY(task_id)
                        REFERENCES tasks(id)
                    )
                    """);

            System.out.println("✓ Database Schema Initialized");

        } catch (SQLException e) {
            throw new RuntimeException("Schema Initialization Failed", e);
        }
    }
}