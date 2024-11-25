package com.example;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import javafx.fxml.FXML;
import org.json.JSONObject;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;
import java.nio.file.Path;
import javafx.scene.text.Text;

public class LogInController implements Initializable {

    private static boolean jsonRead = false;

    private static int totalSessions;

    private static int totalTime;

    private static String timeEnd;

    private static String timeStart;

    @FXML
    private Text totalStudyTime;

    @FXML
    private Text averageStudyTime;

    @Override
    public void initialize(URL url, ResourceBundle resources) {
        // try {
        //     if (!jsonRead) {
        //         readParentalControls();
        //         jsonRead = true;
        //     }
        //     if (totalStudyTime != null) {
        //         totalStudyTime.setText(String.valueOf(totalTime));
        //     }
        //     if (averageStudyTime != null) {
        //         averageStudyTime.setText(String.valueOf(totalTime / totalSessions));
        //     }
        // } catch (IOException e) {
        //     System.err.println("Error reading file: " + e.getMessage());
        // }
    }

    @FXML
    private void logIn() throws IOException {
        Transistions.switchToParentalControls();
    }
}