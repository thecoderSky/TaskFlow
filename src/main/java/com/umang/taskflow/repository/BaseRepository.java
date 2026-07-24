package com.umang.taskflow.repository;

import com.umang.taskflow.config.DatabaseManager;

import java.sql.Connection;

public abstract class BaseRepository {

    protected final Connection connection;

    protected BaseRepository() {
        connection = DatabaseManager.getInstance().getConnection();
    }

}