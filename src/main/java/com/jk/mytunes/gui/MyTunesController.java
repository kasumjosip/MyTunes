package com.jk.mytunes.gui;

import com.jk.mytunes.be.Song;
import com.jk.mytunes.bll.SongManager;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class MyTunesController {

    @FXML
    private Label lblError;
    @FXML
    private TableView tblVwSongsInPlaylist;
    @FXML
    private TableView tblVwPlaylist;
    @FXML
    private TableColumn tblClmName;
    @FXML
    private TableColumn tblClmSong;
    @FXML
    private TableColumn tblClmTime;
    @FXML
    private TableView<Song> tblVwAllSongs;
    @FXML
    private TableColumn<Song, String> tblClmTitle;
    @FXML
    private TableColumn<Song, String>tblClmArtist;
    @FXML
    private TableColumn<Song, String>tblClmCategory;
    @FXML
    private TableColumn<Song, String>tblClmDuration;
    @FXML
    private TextField filterTxtBox;
    @FXML
    private Button btnFilterSongs;
    @FXML
    private Button btnNewSong;
    @FXML
    private Button btnEditSong;
    @FXML
    private Button btnDeleteSong;

    private final SongManager songManager = new SongManager();
    private ObservableList<Song> allSongs = FXCollections.observableArrayList();

    @FXML
    private void initialize() {

        configureAllSongsTable();

        try{
            refreshAllSongs();

        }catch(SQLException e){

            lblError.setText("Could not load songs from database.");
        }

    }



    @FXML
    private void onBtnFilterSongsClicked(ActionEvent actionEvent) {
 
        String query = filterTxtBox.getText().trim().toLowerCase();



        if(btnFilterSongs.getText().equals("Filter")){

            updateFilterButton();
            ObservableList<Song> filteredSongs= FXCollections.observableArrayList();

            for(Song filtered : allSongs){

                String title = filtered.getTitle().trim().toLowerCase();
                String artist = filtered.getArtist().trim().toLowerCase();


                if(title.contains(query)|| artist.contains(query)){

                    filteredSongs.add(filtered);
                }

            }

            tblVwAllSongs.setItems(filteredSongs);


        }else{

            tblVwAllSongs.setItems(allSongs);
            updateFilterButton();
        }

    }

    private void updateFilterButton(){

        if(btnFilterSongs.getText().equals("Filter")){

            btnFilterSongs.setText("Clear");
        }else{

            btnFilterSongs.setText("Filter");
        }


    }



    @FXML
    private void onBtnNewSongClicked(ActionEvent actionEvent) {

        openSongDialog(null,false);
    }

    @FXML
    private void onBtnEditSongClicked(ActionEvent actionEvent) {

        Song selected = tblVwAllSongs.getSelectionModel().getSelectedItem();

        if(selected != null){

            openSongDialog( selected, true);
        }else{
            lblError.setText("Song not selected.");
        }
    }

    @FXML
    private void onBtnDeleteSongClicked(ActionEvent actionEvent) {

        Song selected = tblVwAllSongs.getSelectionModel().getSelectedItem();

        if(selected != null){
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Delete Song");
            confirmation.setHeaderText("Confirm deletion");
            confirmation.setContentText("Are you sure you want to delete " + selected.getTitle() + "?");

            confirmation.showAndWait();

            if (confirmation.getResult() == ButtonType.OK) {

                try{
                    songManager.deleteSong(selected);
                    refreshAllSongs();
                    lblError.setText("");


            }catch(SQLException e) {

                    lblError.setText("Could not delete song from database.");

                }
            }

        } else {
            lblError.setText("Song not selected.");
        }

    }



    private void configureAllSongsTable(){

        tblClmTitle.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTitle()));
        tblClmArtist.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getArtist()));
        tblClmCategory.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCategory()));
        tblClmDuration.setCellValueFactory(cellData -> new SimpleStringProperty(formatDuration(cellData.getValue().getDuration())));




    }

    private void refreshAllSongs() throws SQLException {

        allSongs.setAll(songManager.getAllSongs());
        tblVwAllSongs.setItems(allSongs);

    }

    private String formatDuration(int duration){

        int min = duration / 60;
        int sec = duration % 60;

        return  String.format("%02d:%02d", min,sec);
    }

    private void openSongDialog(Song selected, boolean edit){

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/jk/mytunes/SongDialog-view.fxml"));

            Parent root = loader.load();
            SongDialogController controller = loader.getController();
            controller.setMode(edit);

            if(selected != null) {
                controller.populateTxtFields(selected);
            }

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.showAndWait();
            refreshAllSongs();


        }catch(IOException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            lblError.setText("Could not load songs from database.");
        }


    }
}
