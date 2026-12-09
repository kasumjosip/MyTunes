package com.jk.mytunes.gui;

import com.jk.mytunes.be.Song;
import com.jk.mytunes.bll.SongManager;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Locale;

/*
 * Controls the main MyTunes application window.
 * Handles user interactions with the song library, including displaying,
 * filtering, creating, editing and deleting songs.
 */
public class MyTunesController {

    @FXML
    private Label lblError;
    @FXML
    private TableView<Song> tblVwAllSongs;
    @FXML
    private TableColumn<Song, String> tblClmTitle;
    @FXML
    private TableColumn<Song, String> tblClmArtist;
    @FXML
    private TableColumn<Song, String> tblClmCategory;
    @FXML
    private TableColumn<Song, String> tblClmDuration;
    @FXML
    private TextField filterTxtBox;
    @FXML
    private Button btnFilterSongs;


    private final SongManager songManager = new SongManager();
    private final ObservableList<Song> allSongs = FXCollections.observableArrayList();
    private boolean filterActive = false;

    /*
     * Initializes the main window.
     * Configures the song table and loads the songs from the database.
     */
    @FXML
    private void initialize(){

        configureAllSongsTable();

        try{
            refreshAllSongs();

        }catch(SQLException e){

            lblError.setText("Could not load songs from database.");
        }

    }

    /*
     * Filters the song table by title or artist.
     * The button switches between applying the filter and clearing it.
     */
    @FXML
    private void onBtnFilterSongsClicked(){

        lblError.setText("");
        String query = filterTxtBox.getText().trim().toLowerCase(Locale.ROOT);

        if(!filterActive){

            ObservableList<Song> filteredSongs = FXCollections.observableArrayList();

            for(Song song : allSongs){

                String title = song.getTitle().toLowerCase(Locale.ROOT);
                String artist = song.getArtist().toLowerCase(Locale.ROOT);

                if(title.contains(query) || artist.contains(query)){

                    filteredSongs.add(song);
                }
            }

            tblVwAllSongs.setItems(filteredSongs);
            filterActive = true;
            btnFilterSongs.setText("Clear");

        }else{
            clearFilter();
        }
    }

    /*
     * Clears the active filter and restores the complete song list.
     * Resets the filter input, button text and filter state.
     */
    private void clearFilter(){

        filterActive = false;
        btnFilterSongs.setText("Filter");
        filterTxtBox.clear();
        tblVwAllSongs.setItems(allSongs);

    }

    /*
     * Opens the song dialog in creation mode.
     */
    @FXML
    private void onBtnNewSongClicked(){

        lblError.setText("");
        openSongDialog(null,false);
    }

    /*
     * Opens the song dialog in edit mode for the selected song.
     * Displays an error if no song has been selected.
     */
    @FXML
    private void onBtnEditSongClicked(){

        lblError.setText("");
        Song selectedSong = tblVwAllSongs.getSelectionModel().getSelectedItem();

        if(selectedSong != null){

            openSongDialog(selectedSong, true);
        }else{

            lblError.setText("Song not selected.");
        }
    }

    /*
     * Deletes the selected song after user confirmation.
     * Refreshes the song table and clears any active filter after deletion.
     */
    @FXML
    private void onBtnDeleteSongClicked(){

        lblError.setText("");
        Song selected = tblVwAllSongs.getSelectionModel().getSelectedItem();

        if(selected != null){
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Delete Song");
            confirmation.setHeaderText("Confirm deletion");
            confirmation.setContentText("Are you sure you want to delete " + selected.getTitle() + "?");

            confirmation.showAndWait();

            if(confirmation.getResult() == ButtonType.OK){

                try{
                    songManager.deleteSong(selected);
                    refreshAllSongs();
                    clearFilter();

                }catch(SQLException e){

                    lblError.setText("Could not delete song from database.");
                }
            }

        }else{
            lblError.setText("Song not selected.");
        }

    }

    /*
     * Configures how each song attribute is displayed in the corresponding table column.
     */
    private void configureAllSongsTable(){

        tblClmTitle.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTitle()));
        tblClmArtist.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getArtist()));
        tblClmCategory.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCategory()));
        tblClmDuration.setCellValueFactory(cellData -> new SimpleStringProperty(formatDuration(cellData.getValue().getDuration())));

    }

    /*
     * Retrieves the latest song data from the business logic layer.
     * Updates the observable list and connects it to the song table.
     */
    private void refreshAllSongs() throws SQLException{

        allSongs.setAll(songManager.getAllSongs());
        tblVwAllSongs.setItems(allSongs);

    }


    /*
     * Converts a duration in seconds into a minutes:seconds display format.
     */
    private String formatDuration(int duration){

        int minutes = duration / 60;
        int seconds = duration % 60;

        return String.format("%02d:%02d", minutes, seconds);
    }

    /*
     * Opens the song dialog for creating or editing a song.
     * Passes the selected song and operation mode to the dialog controller.
     * Refreshes the song table after the dialog closes.
     */
    private void openSongDialog(Song selected, boolean edit){

        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/jk/mytunes/SongDialog-view.fxml"));

            Parent root = loader.load();
            SongDialogController controller = loader.getController();
            controller.setMode(edit);

            if(selected != null){
                controller.populateFields(selected);
            }

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.showAndWait();
            refreshAllSongs();
            clearFilter();

        }catch(IOException e){

            lblError.setText("Could not open the song dialog.");
        }catch(SQLException e){

            lblError.setText("Could not load songs from database.");
        }
    }
}
