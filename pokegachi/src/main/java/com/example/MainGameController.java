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
import javafx.scene.text.Text;
import javafx.scene.control.ProgressBar;

import java.io.IOException;

public class MainGameController implements Initializable {
  
    @FXML
    private PieChart Timer;
    @FXML
    private Button start_stop;
    @FXML
    private ImageView Character;
    @FXML
    private Text Time;

    private boolean resting = false;

    @FXML
    private ProgressBar experience;

    @FXML
    private ProgressBar hunger;

    @FXML 
    private ProgressBar sleepiness;

    @FXML
    private ProgressBar happiness;

    @FXML
    private Text balance;

    Pet pet;

    private Timeline timeline; // Store a reference to the timeline
    private int seconds = 25 * 60; // 25 minutes in seconds
    public void startStop() {
        if (timeline.getStatus() == Timeline.Status.RUNNING && seconds > 0) {
            timeline.pause();
            start_stop.setText("Start");
            Image image = new Image(getClass().getResourceAsStream("sprites/"+pet.getSpecies().toLowerCase()+pet.getEvolution()+".gif"));
            Character.setImage(image);
        } else if (seconds > 0) {
            timeline.play();
            start_stop.setText("Pause");
            Image image = new Image(getClass().getResourceAsStream("sprites/"+pet.getSpecies().toLowerCase()+pet.getEvolution()+"_sleep.gif"));
            Character.setImage(image);
        }
    }
    public void updateTime() {
        int minutes = seconds / 60;
        int secondsRemaining = seconds % 60;
        String timeString = String.format("%02d:%02d", minutes, secondsRemaining);
        Time.setText(timeString);
    }

    public void switchToStore() throws IOException {
        Transistions.switchToStore();
    }
    public void switchToInventory() throws IOException {
        Transistions.switchToInventory();
    }
        
    @Override
    public void initialize(URL url, ResourceBundle resources) {
        // Initialize data
        ObservableList<PieChart.Data> data = FXCollections.observableArrayList(
            new PieChart.Data("First", seconds),
            new PieChart.Data("Second", 0)
        );
        //Initalize Pet Data
        pet = Pet.getInstance();
        System.out.println("sprites/"+pet.getSpecies()+pet.getEvolution()+"_sleep.gif");
        System.out.println(pet.getExperience() + " " + pet.getHunger() + " " + pet.getSleepiness() + " " + pet.getHappiness());
        System.out.println("Test1");
        experience.setProgress(pet.getExperience() / 100);
        System.out.println("Test2");
        hunger.setProgress(pet.getHunger() / 100);
        System.out.println("Test3");
        sleepiness.setProgress(pet.getSleepiness() / 100);
        System.out.println("Test4");
        happiness.setProgress(pet.getHappiness() / 100);
        System.out.println("Test5");
        Image image = new Image(getClass().getResourceAsStream("sprites/"+pet.getSpecies().toLowerCase()+pet.getEvolution()+".gif"));
        Character.setImage(image);
        System.out.println("Test6");


        Timer.setData(data);
        Timer.setRotate(-90);

        // Create Timeline to update the chart every second
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> changeTime()));
        timeline.setCycleCount(Timeline.INDEFINITE); // Run indefinitely
    }    
    public void changeTime() {
        try {

            seconds--;
            updateTime();
            ObservableList<PieChart.Data> data = Timer.getData();
            if (data == null) return;
            
            double firstValue = data.get(0).getPieValue() - 1;
            double secondValue = data.get(1).getPieValue() + 1;
        
            data.get(0).setPieValue(firstValue);
            data.get(1).setPieValue(secondValue);
            if (seconds == 0) {
                resting = !resting;
                timeline.stop();
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
