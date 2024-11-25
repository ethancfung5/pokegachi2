package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.scene.text.Text;
import javafx.scene.image.ImageView;
public class InventoryController implements Initializable {
    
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

    @FXML
    private ImageView Character;

    Pet pet;

    public void initialize(URL url, ResourceBundle resources){
        
        // Get the pet instance
        pet = Pet.getInstance();

        // Set initial progress
        updateProgressBars();
        Image image = new Image(getClass().getResourceAsStream("sprites/"+pet.getSpecies().toLowerCase()+pet.getEvolution()+".gif"));
        Character.setImage(image);

        // Create a timeline to refresh progress every second (optional)
        javafx.animation.Timeline timeline = new javafx.animation.Timeline(
            new javafx.animation.KeyFrame(
                javafx.util.Duration.seconds(1),
                e -> updateProgressBars()
            )
        );
        timeline.setCycleCount(javafx.animation.Animation.INDEFINITE);
        timeline.play();
    }
    
    public void updateProgressBars(){
        experience.setProgress(pet.getExperience() / 100.0);
        hunger.setProgress(pet.getHunger() / 100.0);
        sleepiness.setProgress(pet.getSleepiness() / 100.0);
        happiness.setProgress(pet.getHappiness() / 100.0);
        
    }

    public void switchToStore() throws IOException {
        Transistions.switchToStore();
    }
    public void switchToMain() throws IOException {
        Transistions.switchToMain();
    }

}