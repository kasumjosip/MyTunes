package com.jk.mytunes.be;

import java.io.File;
import java.util.Locale;

public class Song {

    private String title;
    private String  artist;
    private String category;
    private int min;
    private int sec;
    private File songFile;


    public Song( String title, String artist, String category, int min, int sec, File file){

        setTitle(title);
        setArtist(artist);
        setCategory(category);
        setTime(min,sec);
        setSongFile(file);

    }


    public void setTitle(String title){

        if(title != null && !title.trim().isEmpty()){

            this.title = title.trim();
        }else{
            throw new IllegalArgumentException("Invalid title.");
        }
    }
    public String getTitle(){

        return title;

    }



    public void setArtist(String artist){

        if(artist != null && !artist.trim().isEmpty()){

            this.artist = artist.trim();
        }else{
            throw new IllegalArgumentException("Invalid artist.");
        }
    }

    public String getArtist(){

        return artist;

    }



    public void setCategory(String category){

        if(category != null && !category.trim().isEmpty()){

            this.category = category.trim();
        }else{
            throw new IllegalArgumentException("Invalid category.");
        }
    }

    public String getCategory(){

        return category;

    }



    public void setTime(int min,int sec){

        if((min == 0 && sec >0 && sec < 60) || min > 0 && sec>=0 && sec < 60){

            this.min = min;
            this.sec = sec;
        }else{
            throw new IllegalArgumentException("Invalid time.");
        }
    }

    public int getMinutes(){

        return min;

    }

    public int getSeconds(){

        return sec;

    }



    public void setSongFile(File file){

        if(file != null && file.exists() && file.isFile()){

            String fileName = file.getName().toLowerCase(Locale.ROOT);

            if(fileName.endsWith(".mp3")||fileName.endsWith(".wav")){

                this.songFile = file;

            }else{
                throw new IllegalArgumentException("Invalid file type in name.");
            }

        }else{
            throw new IllegalArgumentException("Invalid file.");
        }
    }

    public File getSongFile(){

        return songFile;
    }


}