package com.jk.mytunes.dal;

import com.jk.mytunes.be.Song;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SongDAO {

    private DatabaseConnection databaseConnection = new DatabaseConnection();


    public void createSong(Song song) throws SQLException {

        String sql = "INSERT INTO songs (title, artist, category, durationSeconds, filePath) VALUES(?,?,?,?,?)";

        try(Connection connect = databaseConnection.connect()){

            try(PreparedStatement statement = connect.prepareStatement(sql) ){

                statement.setString(1,song.getTitle());
                statement.setString(2,song.getArtist());
                statement.setString(3,song.getCategory());
                statement.setInt(4, song.getMinutes()*60 + song.getSeconds());
                statement.setString(5,song.getSongFile().getAbsolutePath());

                statement.executeUpdate();

            }




        }


    }


}
