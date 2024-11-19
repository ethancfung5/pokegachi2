package com.example;

import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.ObservableList;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class MainGameController implements Initializable {
  
    @FXML
    private PieChart Timer;
    @FXML
    private Button start_stop;
    @FXML
    private ImageView Character;

    private Timeline timeline; // Store a reference to the timeline

    public void startStop() {
        if (timeline.getStatus() == Timeline.Status.RUNNING) {
            timeline.pause();
            start_stop.setText("Start");
            Image image = new Image(getClass().getResourceAsStream("sprites/chad1.gif"));
            Character.setImage(image);
        } else {
            timeline.play();
            start_stop.setText("Pause");
            Image image = new Image(getClass().getResourceAsStream("sprites/chad1_sleep.gif"));
            Character.setImage(image);
        }
    }
    @Override
    public void initialize(URL url, ResourceBundle resources) {
        // Initialize data
        ObservableList<PieChart.Data> data = FXCollections.observableArrayList(
            new PieChart.Data("First", 1500),
            new PieChart.Data("Second", 0)
        );
        Timer.setData(data);
        Timer.setRotate(-90);

        // Create Timeline to update the chart every second
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> changeTime()));
        timeline.setCycleCount(Timeline.INDEFINITE); // Run indefinitely
    }    public void changeTime() {
        try {
            ObservableList<PieChart.Data> data = Timer.getData();
            if (data == null) return;
    
            double firstValue = data.get(0).getPieValue() - 1;
            double secondValue = data.get(1).getPieValue() + 1;
    
            if (firstValue < 0) firstValue = 0;
    
            data.get(0).setPieValue(firstValue);
            data.get(1).setPieValue(secondValue);
    
            if (firstValue == 0 && secondValue == 0) {
                timeline.stop();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
