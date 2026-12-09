package com.jk.mytunes.gui;

import com.jk.mytunes.be.Song;
import com.jk.mytunes.bll.SongManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.sql.SQLException;

/*
 * Controls the dialog used to create and edit songs.
 * Handles user input, displays validation errors and communicates
 * with the business logic layer through SongManager.
 */
public class SongDialogController {

    @FXML
    private Label lblOperationName;
    @FXML
    private TextField txtFieldTitle;
    @FXML
    private TextField txtFieldArtist;
    @FXML
    private TextField txtFieldCategory;
    @FXML
    private TextField txtFieldMinutes;
    @FXML
    private TextField txtFieldSeconds;
    @FXML
    private TextField txtFieldFile;
    @FXML
    private Button btnBrowse;
    @FXML
    private Button btnCancel;
    @FXML
    private Label lblTitleError;
    @FXML
    private Label lblArtistError;
    @FXML
    private Label lblCategoryError;
    @FXML
    private Label lblTimeError;
    @FXML
    private Label lblFileError;

    private File selectedFile;
    private boolean editMode;
    private Song editingSong;

    private final SongManager songManager = new SongManager();


    /*
     * Closes the dialog when the user clicks Cancel.
     */
    @FXML
    private void onBtnCancelClicked(){

        closeDialog();
    }

    /*
     * Reads the user's input and attempts to create or update a song.
     * Checks the duration input format before passing the information
     * to the business logic layer.
     * Displays validation or database errors if the operation fails.
     */
    @FXML
    private void onBtnSaveClicked(){

        lblTitleError.setText("");
        lblArtistError.setText("");
        lblCategoryError.setText("");
        lblTimeError.setText("");
        lblFileError.setText("");

        String title = txtFieldTitle.getText();
        String artist = txtFieldArtist.getText();
        String category = txtFieldCategory.getText();
        int minutes = 0;
        int seconds = 0;
        boolean durationInputValid = true;

        try{
            minutes = Integer.parseInt(txtFieldMinutes.getText());


        }catch(NumberFormatException e){
            lblTimeError.setText("Invalid duration format.");
            durationInputValid = false;

        }

        try{
            seconds = Integer.parseInt(txtFieldSeconds.getText());

        }catch(NumberFormatException e){

            lblTimeError.setText("Invalid duration format.");
            durationInputValid = false;
        }

        if(durationInputValid){
            try{

                if(!editMode){

                    songManager.newSong(title, artist, category, minutes, seconds, selectedFile);

                }else{

                    songManager.editSong(editingSong, title, artist, category, minutes, seconds, selectedFile);

                }

                closeDialog();

            }catch(IllegalArgumentException e){

                displayValidationError(e);

            }catch(SQLException e){

                lblFileError.setText("Database error.");
            }
        }
    }

    /*
     * Displays validation errors from the business entity and business logic
     * layers in the corresponding error labels in the dialog.
     */
    private void displayValidationError(IllegalArgumentException e){

        if(e.getMessage().equals("Invalid title.")){

            lblTitleError.setText(e.getMessage());

        }else if(e.getMessage().equals("Invalid artist.")){

            lblArtistError.setText(e.getMessage());

        }else if(e.getMessage().equals("Invalid duration format.")
                       || e.getMessage().equals("Duration must be greater than zero.")){

            lblTimeError.setText(e.getMessage());

        }else if(e.getMessage().equals("Invalid file chosen.")
                || e.getMessage().equals("Invalid file type chosen.")){

            lblFileError.setText(e.getMessage());
        }
    }

    /*
     * Opens a file chooser that allows the user to select an MP3 or WAV file.
     * Updates the selected file and displays its path if a file is chosen.
     * Keeps the previously selected file if the user cancels the file chooser.
     */
    @FXML
    private void onBtnBrowseClicked(){

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Song");

        FileChooser.ExtensionFilter filter =
                new FileChooser.ExtensionFilter("Audio Files", "*.mp3", "*.wav");

        fileChooser.getExtensionFilters().add(filter);

        File newFile = fileChooser.showOpenDialog(btnBrowse.getScene().getWindow());

        if(newFile != null){

            selectedFile = newFile;
            txtFieldFile.setText(selectedFile.getAbsolutePath());
        }
    }

    /*
     * Sets the dialog's mode and updates its heading.
     * Determines whether saving will create a new song or edit an existing one.
     */
    public void setMode(boolean edit){

        editMode = edit;

        if(edit){

            lblOperationName.setText("Edit Song");

        }else{

            lblOperationName.setText("New Song");
        }
    }

    /*
     * Populates the dialog fields with the selected song's information.
     * Stores the existing song and its file for the update operation.
     */
    public void populateFields(Song song){

        txtFieldTitle.setText(song.getTitle());
        txtFieldArtist.setText(song.getArtist());
        txtFieldCategory.setText(song.getCategory());
        txtFieldMinutes.setText(String.valueOf((song.getDuration() / 60)));
        txtFieldSeconds.setText(String.valueOf((song.getDuration() % 60)));
        txtFieldFile.setText(song.getSongFilePath());

        selectedFile = new File(song.getSongFilePath());
        editingSong = song;
    }

    /*
     * Closes the dialog window.
     */
    private void closeDialog(){

        Stage stage = (Stage) btnCancel.getScene().getWindow();
        stage.close();
    }
}
