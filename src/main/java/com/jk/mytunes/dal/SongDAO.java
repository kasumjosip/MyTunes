package com.jk.mytunes.dal;

import com.jk.mytunes.be.Song;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SongDAO {

    private final DatabaseConnection databaseConnection = new DatabaseConnection();


    public void createSong(Song song) throws SQLException {

        String sql = "INSERT INTO songs (title, artist, category, durationSeconds, filePath) VALUES(?,?,?,?,?)";

        try(Connection connect = databaseConnection.connect()){

            try(PreparedStatement statement = connect.prepareStatement(sql) ){

                statement.setString(1,song.getTitle());
                statement.setString(2,song.getArtist());
                statement.setString(3,song.getCategory());
                statement.setInt(4, song.getDuration());
                statement.setString(5,song.getSongFilePath());

                statement.executeUpdate();
            }
        }
    }

    public List<Song> getAllSongs() throws SQLException {

        List<Song> songs = new ArrayList<>();
        String sql = "SELECT * FROM songs";

        try(Connection connect = databaseConnection.connect()){

            try(PreparedStatement statement = connect.prepareStatement(sql)){

                try(ResultSet result = statement.executeQuery()){

                    while(result.next()){

                        String title = result.getString("title");
                        String artist = result.getString("artist");
                        String category = result.getString("category");
                        int duration = result.getInt("durationSeconds");
                        String filePath = result.getString("filePath");
                        int id = result.getInt("id");

                        songs.add(new Song(title,artist,category,duration,filePath, id));



                    }


                }
            }
        }
        return songs;
    }

    public void updateSong(Song song) throws SQLException {

        String sql = "UPDATE songs "+
                "SET title = ?, artist = ?, category = ?, durationSeconds = ?, filePath = ? "+
                "WHERE id= ?";

        try(Connection connect = databaseConnection.connect()){

            try(PreparedStatement statement = connect.prepareStatement(sql) ){

                statement.setString(1,song.getTitle());
                statement.setString(2,song.getArtist());
                statement.setString(3,song.getCategory());
                statement.setInt(4, song.getDuration());
                statement.setString(5,song.getSongFilePath());
                statement.setInt(6,song.getId());

                statement.executeUpdate();
            }
        }
    }

    public void deleteSong(Song song) throws SQLException {

        String sql = "DELETE FROM songs WHERE id= ?";

        try(Connection connect = databaseConnection.connect()){

            try(PreparedStatement statement = connect.prepareStatement(sql) ){

                statement.setInt(1,song.getId());

                statement.executeUpdate();
            }
        }
    }



}
