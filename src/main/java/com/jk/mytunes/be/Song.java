package com.jk.mytunes.be;


public class Song {

    private String title;
    private String  artist;
    private String category;
    private int durationInSec;
    private String songFilePath;
    private int id;


    public Song( String title, String artist, String category, int duration, String songFilePath){

        setTitle(title);
        setArtist(artist);
        setCategory(category);
        setDuration(duration);
        setSongFilePath(songFilePath);

    }
    public Song( String title, String artist, String category, int duration, String songFilePath, int id){

        this(title, artist, category, duration,songFilePath);
        setId(id);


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

        if(category == null || category.trim().isEmpty()){

            this.category = null;

        }else{

            this.category = category.trim();
        }
    }

    public String getCategory(){

        return category;

    }



    public void setDuration(int duration){

        if(duration > 0){

            this.durationInSec = duration;
        }else{
            throw new IllegalArgumentException("Duration cannot be negative.");
        }
    }

    public int getDuration(){


        return durationInSec;

    }



    public void setSongFilePath(String filePath){

        if(filePath != null && !filePath.trim().isEmpty()){

            this.songFilePath = filePath;
        }else{
            throw new IllegalArgumentException("Invalid File path.");
        }
    }

    public String getSongFilePath(){

        return songFilePath;
    }



    public void setId(int id) {

        if(id > 0) {

            this.id = id;
        }else{
            throw new IllegalArgumentException("Invalid id.");
        }
    }


    public int getId() {

        return id;

    }

}