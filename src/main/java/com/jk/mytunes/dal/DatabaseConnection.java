package com.jk.mytunes.dal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * Handles the connection between the application and the SQLite database.
 */
public class DatabaseConnection {

    /*
     * Establishes a connection to the MyTunes database.
     * Returns a Connection object that can be used to execute SQL statements.
     */
    public Connection connect() throws SQLException{

        return DriverManager.getConnection("jdbc:sqlite:database/mytunes.db");

    }
}
