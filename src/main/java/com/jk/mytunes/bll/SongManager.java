package com.jk.mytunes.bll;

import com.jk.mytunes.be.Song;
import com.jk.mytunes.dal.SongDAO;
import java.io.File;
import java.sql.SQLException;
import java.util.List;
import java.util.Locale;

/*
 * Manages song related operations in the business logic layer.
 * Handles song creation, retrieval, editing and deletion,
 * as well as validation of song duration and audio files.
 */
public class SongManager {

    private final SongDAO songDao = new SongDAO();

    /*
     * Creates a new song after validating its duration and audio file.
     * Converts the duration from minutes and seconds into total seconds
     * before creating the Song entity and saving it through the DAO.
     */
    public void newSong(String title, String artist, String category, int minutes, int seconds, File songFile) throws SQLException{

        songDao.createSong(new Song(title, artist, category, calculateDuration(minutes, seconds), validateSongFile(songFile)));

    }

    /*
     * Retrieves all songs stored in the database.
     * Returns the songs as a list of Song objects.
     */
    public List<Song> getAllSongs() throws SQLException{

        return songDao.getAllSongs();

    }

    /*
     * Updates an existing song after validating its new information.
     * Preserves the song's database ID so the DAO updates the correct record.
     */
    public void editSong(Song song, String title, String artist, String category, int minutes, int seconds, File songFile) throws SQLException{

        songDao.updateSong(new Song(title, artist, category, calculateDuration(minutes, seconds), validateSongFile(songFile), song.getId()));

    }

    /*
     * Deletes the specified song from the database.
     */
    public void deleteSong(Song song) throws SQLException{

        songDao.deleteSong(song);

    }

    /*
     * Validates the supplied duration and converts it into total seconds.
     * Minutes must be non-negative, seconds must be between 0 and 59,
     * and the total duration must be greater than zero.
     */
    private int calculateDuration(int minutes, int seconds){

        if(minutes > 0 && seconds >= 0 && seconds < 60
                ||
                minutes == 0 && seconds > 0 && seconds < 60 ){

            return minutes * 60 + seconds;

        }else{
            throw new IllegalArgumentException("Invalid duration format.");
        }
    }

    /*
     * Validates the selected audio file.
     * Checks that the file exists, is a regular readable file,
     * and has an MP3 or WAV extension.
     * Returns the absolute file path if validation succeeds.
     */
    private String validateSongFile(File songFile){

        if(songFile != null && songFile.exists() && songFile.isFile() && songFile.canRead()){

            String lowerCaseFileName = songFile.getName().toLowerCase(Locale.ROOT);

            if(lowerCaseFileName.endsWith(".mp3") || lowerCaseFileName.endsWith(".wav")){

                return songFile.getAbsolutePath();

            }else{
                throw new IllegalArgumentException("Invalid file type chosen.");
            }
        }else{
            throw new IllegalArgumentException("Invalid file chosen.");
        }
    }
}
