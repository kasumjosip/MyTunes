package com.jk.mytunes.bll;


import com.jk.mytunes.be.Song;
import com.jk.mytunes.dal.SongDAO;

import java.io.File;
import java.sql.SQLException;
import java.util.List;
import java.util.Locale;

public class SongManager {

    private final SongDAO songDao = new SongDAO();


    public void newSong(String title, String artist, String category, int min, int sec, File songFile) throws SQLException {

        int duration = 0;
        String filePath;

        if(min > 0 && sec >= 0 && sec < 60 || min == 0 && sec > 0 && sec < 60 ){

            duration = min * 60 + sec;


        }else{

            throw new IllegalArgumentException("Invalid duration format.");


        }

        if(songFile != null && songFile.exists() && songFile.isFile() && songFile.canRead()){

             String fileNameLowerCase = songFile.getName().toLowerCase(Locale.ROOT);

            if(fileNameLowerCase.endsWith(".mp3") || fileNameLowerCase.endsWith(".wav")){


                filePath = songFile.getAbsolutePath();


            }else{

                throw new IllegalArgumentException("Invalid file type chosen.");


            }


        }else{

            throw new IllegalArgumentException("Invalid file chosen.");


        }

        songDao.createSong(new Song(title, artist, category, duration, filePath ));

    }


    public List<Song> getAllSongs() throws SQLException {



        return songDao.getAllSongs();

    }



    public void editSong(Song song, String title, String artist, String category, int min, int sec, File songFile ) throws SQLException {

        int duration = 0;
        String filePath;

        if(min > 0 && sec >= 0 && sec < 60 || min == 0 && sec > 0 && sec < 60 ){

            duration = min * 60 + sec;


        }else{

            throw new IllegalArgumentException("Invalid duration format.");


        }

        if(songFile != null && songFile.exists() && songFile.isFile() && songFile.canRead()){

            String fileNameLowerCase = songFile.getName().toLowerCase(Locale.ROOT);

            if(fileNameLowerCase.endsWith(".mp3") || fileNameLowerCase.endsWith(".wav")){


                filePath = songFile.getAbsolutePath();


            }else{

                throw new IllegalArgumentException("Invalid file type chosen.");


            }


        }else{

            throw new IllegalArgumentException("Invalid file chosen.");


        }

        songDao.updateSong(new Song(title, artist, category, duration, filePath, song.getId()));

    }


    public void deleteSong( Song song) throws SQLException {


        songDao.deleteSong(song);



    }


}
