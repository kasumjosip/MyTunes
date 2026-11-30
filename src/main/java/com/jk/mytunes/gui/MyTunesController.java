package com.jk.mytunes.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class MyTunesController {
    public TableView tblVwSongsInPlaylist;
    public TableView tblVwPlaylist;
    public TableView tblVwAllSongs;
    public TableColumn tblClmName;
    public TableColumn tblClmSong;
    public TableColumn tblClmTime;
    public TableColumn tblClmTitle;
    public TableColumn tblClmArtist;
    public TableColumn tblClmCategory;
    public TableColumn tblClmDuration;
    public TextField filterTxtBox;
    public Button btnFilterSongs;
    public Button btnNewSong;
    public Button btnEditSong;
    public Button btnDeleteSong;

    @FXML
    private Label welcomeText;


    public void onBtnFilterSongsClicked(ActionEvent actionEvent) {
    }

    public void onBtnNewSongClicked(ActionEvent actionEvent) {
    }

    public void onBtnEditSongClicked(ActionEvent actionEvent) {
    }

    public void onBtnDeleteSongClicked(ActionEvent actionEvent) {
    }
}
