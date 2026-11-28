package com.jk.mytunes.dal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    public Connection connect() throws SQLException {

        return DriverManager.getConnection("jdbc:sqlite:database/mytunes.db");

    }
}
