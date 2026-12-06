package com.jk.mytunes.gui;

import com.jk.mytunes.be.Song;
import com.jk.mytunes.bll.SongManager;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.sql.SQLException;

public class SongDialogController {
    public Label lblOperationName;
    public TextField txtFieldTitle;
    public TextField txtFieldArtist;
    public TextField txtFieldCategory;
    public TextField txtFieldMinutes;
    public TextField txtFieldSeconds;
    public TextField txtFieldFile;
    public Button btnBrows;
    public Button btnCancel;
    public Button btnSave;
    public Label lblTitleError;
    public Label lblArtistError;
    public Label lblCategoryError;
    public Label lblMinutesError;
    public Label lblSecondsError;
    public Label lblFileError;
    private File selectedFile;
    private boolean edit = false;
    private Song editingSong;

    private final SongManager songManager = new SongManager();


    public void onBtnCancelClicked(ActionEvent actionEvent) {

        closeDialog();
    }

    public void onBtnSaveClicked(ActionEvent actionEvent) {

        lblTitleError.setText("");
        lblArtistError.setText("");
        lblCategoryError.setText("");
        lblMinutesError.setText("");
        lblSecondsError.setText("");
        lblFileError.setText("");


        String title = txtFieldTitle.getText();
        String artist = txtFieldArtist.getText();
        String category = txtFieldCategory.getText();
        int minutes = 0;
        int seconds = 0;
        boolean parsed = true;


        try {
            minutes = Integer.parseInt(txtFieldMinutes.getText());


        }catch(NumberFormatException e) {
            lblMinutesError.setText("Invalid duration format.");
            parsed = false;

        }try{
            seconds = Integer.parseInt(txtFieldSeconds.getText());


        }catch(NumberFormatException e){

            lblSecondsError.setText("Invalid duration format.");
            parsed = false;
        }

        if(parsed && !edit) {
            try {

                songManager.newSong(title, artist, category, minutes, seconds, selectedFile);
                closeDialog();


            } catch (IllegalArgumentException e) {

                if (e.getMessage().equals("Invalid title.")) {
                    lblTitleError.setText(e.getMessage());
                } else if (e.getMessage().equals("Invalid artist.")) {
                    lblArtistError.setText(e.getMessage());
                } else if (e.getMessage().equals("Invalid duration format.") || e.getMessage().equals("Duration cannot be negative.")) {
                    lblMinutesError.setText(e.getMessage());
                    lblSecondsError.setText(e.getMessage());
                } else if (e.getMessage().equals("Invalid file chosen.")
                        || e.getMessage().equals("Invalid file type chosen.")) {
                    lblFileError.setText(e.getMessage());
                }
            } catch (SQLException e) {

                lblFileError.setText("Database error.");


            }

        }else if(parsed && edit){

            try {

                songManager.editSong(editingSong, title, artist, category, minutes, seconds, selectedFile);
                closeDialog();


            } catch (IllegalArgumentException e) {

                if (e.getMessage().equals("Invalid title.")) {
                    lblTitleError.setText(e.getMessage());
                } else if (e.getMessage().equals("Invalid artist.")) {
                    lblArtistError.setText(e.getMessage());
                } else if (e.getMessage().equals("Invalid duration format.") || e.getMessage().equals("Duration cannot be negative.")) {
                    lblMinutesError.setText(e.getMessage());
                    lblSecondsError.setText(e.getMessage());
                } else if (e.getMessage().equals("Invalid file chosen.")
                        || e.getMessage().equals("Invalid file type chosen.")) {
                    lblFileError.setText(e.getMessage());
                }
            } catch (SQLException e) {

                lblFileError.setText("Database error.");


            }
        }
    }

    public void onBtnBrowsClicked(ActionEvent actionEvent) {

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Song");

        FileChooser.ExtensionFilter filter =
                new FileChooser.ExtensionFilter("Audio Files", "*.mp3", "*.wav");

        fileChooser.getExtensionFilters().add(filter);

        selectedFile = fileChooser.showOpenDialog(btnBrows.getScene().getWindow());

        if (selectedFile != null) {

            txtFieldFile.setText(selectedFile.getAbsolutePath());
        }
    }



    public void setMode(boolean edit){
        if(edit){
            lblOperationName.setText("Edit Song");
            this.edit = true;


        }else{
            lblOperationName.setText("New Song");
            this.edit = false;

        }
    }

    public void populateTxtFields(Song song){

        txtFieldTitle.setText(song.getTitle());
        txtFieldArtist.setText(song.getArtist());
        txtFieldCategory.setText(song.getCategory());
        txtFieldMinutes.setText(String.valueOf((song.getDuration() / 60)));
        txtFieldSeconds.setText(String.valueOf((song.getDuration() % 60)));
        txtFieldFile.setText(song.getSongFilePath());
        selectedFile = new File(song.getSongFilePath());
        editingSong = song;


    }


    private void closeDialog() {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        stage.close();
    }
}
