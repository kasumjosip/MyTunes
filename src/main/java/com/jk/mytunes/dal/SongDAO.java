package com.jk.mytunes.dal;

import com.jk.mytunes.be.Song;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/*
 * Handles database operations related to songs.
 * Provides methods to create, retrieve, update and delete songs.
 */
public class SongDAO {

    private final DatabaseConnection databaseConnection = new DatabaseConnection();

    /*
     * Saves a new song in the database.
     * Uses the song's attributes to insert a new record into the songs table.
     */
    public void createSong(Song song) throws SQLException{

        String sql = "INSERT INTO songs (title, artist, category, durationSeconds, filePath)"+
                     " VALUES(?, ?, ?, ?, ?)";

        try(Connection connection = databaseConnection.connect()){

            try(PreparedStatement statement = connection.prepareStatement(sql)){

                statement.setString(1, song.getTitle());
                statement.setString(2, song.getArtist());
                statement.setString(3, song.getCategory());
                statement.setInt(4, song.getDuration());
                statement.setString(5, song.getSongFilePath());

                statement.executeUpdate();
            }
        }
    }

    /*
     * Retrieves all songs stored in the database.
     * Creates Song objects from the retrieved records and returns them as a list.
     */
    public List<Song> getAllSongs() throws SQLException{

        List<Song> songs = new ArrayList<>();
        String sql = "SELECT * FROM songs";

        try(Connection connection = databaseConnection.connect()){

            try(PreparedStatement statement = connection.prepareStatement(sql)){

                try(ResultSet result = statement.executeQuery()){

                    while(result.next()){

                        String title = result.getString("title");
                        String artist = result.getString("artist");
                        String category = result.getString("category");
                        int duration = result.getInt("durationSeconds");
                        String filePath = result.getString("filePath");
                        int id = result.getInt("id");

                        songs.add(new Song(title, artist, category, duration, filePath, id));
                    }
                }
            }
        }
        return songs;
    }

    /*
     * Updates an existing song in the database.
     * Uses the song's ID to identify which record should be updated.
     */
    public void updateSong(Song song) throws SQLException{

        String sql = "UPDATE songs "+
                     "SET title = ?, artist = ?, category = ?, durationSeconds = ?, filePath = ? "+
                     "WHERE id = ?";

        try(Connection connection = databaseConnection.connect()){

            try(PreparedStatement statement = connection.prepareStatement(sql)){

                statement.setString(1, song.getTitle());
                statement.setString(2, song.getArtist());
                statement.setString(3, song.getCategory());
                statement.setInt(4, song.getDuration());
                statement.setString(5, song.getSongFilePath());
                statement.setInt(6, song.getId());

                statement.executeUpdate();
            }
        }
    }

    /*
     * Deletes a song from the database.
     * Uses the song's ID to identify which record should be deleted.
     */
    public void deleteSong(Song song) throws SQLException{

        String sql = "DELETE FROM songs"+
                     " WHERE id = ?";

        try(Connection connection = databaseConnection.connect()){

            try(PreparedStatement statement = connection.prepareStatement(sql)){

                statement.setInt(1, song.getId());

                statement.executeUpdate();
            }
        }
    }
}
