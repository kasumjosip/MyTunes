package com.jk.mytunes.dal;

import com.jk.mytunes.be.Song;

import java.sql.Connection;
import java.sql.SQLException;

public class SongDAO {

    private DatabaseConnection databaseConnection = new DatabaseConnection();


    public void createSong(Song song) throws SQLException {

        try(Connection connect = databaseConnection.connect()){



        }





    }


}
