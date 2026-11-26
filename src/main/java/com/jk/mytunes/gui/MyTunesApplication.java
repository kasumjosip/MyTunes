package com.jk.mytunes.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MyTunesApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MyTunesApplication.class.getResource("/com/jk/mytunes/MyTunes-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("My Tunes");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
