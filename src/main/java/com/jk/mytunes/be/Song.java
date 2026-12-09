package com.jk.mytunes.be;

/*
 * Represents a song in the MyTunes application.
 * Stores the song's attributes and validates their values.
 */
public class Song {

    private String title;
    private String artist;
    private String category;
    private int durationInSec;
    private String songFilePath;

    // Unique identifier assigned to the song in the database.
    private int id;

    /*
     * Creates a new song without a database ID.
     * The database assigns the ID when the song is saved.
     */
    public Song(String title, String artist, String category, int duration, String songFilePath){

        setTitle(title);
        setArtist(artist);
        setCategory(category);
        setDuration(duration);
        setSongFilePath(songFilePath);

    }

    /*
     * Creates a song with an existing database ID.
     * Uses the other constructor to initialise the song attributes.
     */
    public Song(String title, String artist, String category, int duration, String songFilePath, int id){

        this(title, artist, category, duration, songFilePath);
        setId(id);

    }

    /*
     * Sets the song title.
     * The title cannot be null or blank.
     */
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

    /*
     * Sets the artist.
     * The artist cannot be null or blank.
     */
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

    /*
     * Sets the song category.
     * A null or blank category is stored as null because a category is optional.
     */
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

    /*
     * Sets the song duration in seconds.
     * The duration must be greater than zero.
     */
    public void setDuration(int duration){

        if(duration > 0){

            this.durationInSec = duration;
        }else{
            throw new IllegalArgumentException("Duration must be greater than zero.");
        }
    }

    public int getDuration(){

        return durationInSec;

    }

    /*
     * Sets the path to the song file.
     * The path cannot be null or blank.
     */
    public void setSongFilePath(String filePath){

        if(filePath != null && !filePath.trim().isEmpty()){

            this.songFilePath = filePath.trim();
        }else{
            throw new IllegalArgumentException("Invalid file path.");
        }
    }

    public String getSongFilePath(){

        return songFilePath;
    }

    /*
     * Sets the database ID of the song.
     * The ID must be greater than zero.
     */
    public void setId(int id){

        if(id > 0) {

            this.id = id;
        }else{
            throw new IllegalArgumentException("Invalid id.");
        }
    }

    public int getId(){

        return id;

    }

}