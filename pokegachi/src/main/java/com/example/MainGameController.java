package com.example;

import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.TimerTask;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.collections.ObservableList;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import javafx.scene.control.ProgressBar;
import java.util.Timer;
import java.util.TimerTask;
import java.io.IOException;
import javafx.scene.layout.AnchorPane;

/**
 * Controller for the main gameplay scene.
 * <p>
 * This class handles the game loop, user interactions, and UI updates in the main gameplay scene.
 * It manages the pet's state, game timers, and user actions like playing, exercising, and visiting the vet.
 * 
 * @author Group 9
 * @version 1.0
 */
public class MainGameController implements Initializable {

    @FXML
    private PieChart Timer;
    @FXML
    private Button start_stop;
    @FXML
    private Button switchToMainButton;
    @FXML
    private Button playButton;
    @FXML
    private Button vetButton;
    @FXML
    private Button exerciseButton;

    @FXML
    private Label playCooldownLabel;
    @FXML
    private Label vetCooldownLabel;
    @FXML
    private Label exerciseCooldownLabel;

    @FXML
    private ImageView Character;
    @FXML
    private Text Time;
    @FXML
    private Text name;
    @FXML
    private Text pokeNameDied;

    private boolean resting = false;

    @FXML
    private ProgressBar health;
    @FXML
    private ProgressBar hunger;

    @FXML
    private ProgressBar sleepiness;

    @FXML
    private ProgressBar happiness;

    @FXML
    private Text balance;

    @FXML
    private AnchorPane Background;
    @FXML
    private AnchorPane deathScreen;

    Pet pet;

    private Timeline timeline; // Store a reference to the timeline
    private PomodoroTimer pomodoroTimer = PomodoroTimer.getInstance();

    private SaveFileManager saveFileManager = new SaveFileManager();

    // Flags for allowing commands based on states
    private boolean stateAllowsPlayButton;
    private boolean stateAllowsVetButton;
    private boolean stateAllowsExerciseButton;

    
    /**
     * Switches to the primary scene.
     * 
     * @throws IOException If an issue occurs while switching to the primary scene.
     */
    @FXML
    private void switchToPrimary() throws IOException {
        stopTimeline();
        Transistions.switchToPrimary();
    }

    /**
     * Sets up key bindings for user interactions in the main game scene.
     */
    private void setupKeybinds() {
        // Get the current scene
        Scene scene = App.getScene();
        // Add an event handler for key presses
        scene.setOnKeyPressed(event -> {
            try {
                if (event.getCode() == KeyCode.P) { // Detect Esc key press
                    startStop();
                } else if (event.getCode() == KeyCode.I) { // Detect Esc key press
                    switchToInventory();
                } else if (event.getCode() == KeyCode.S) { // Detect Esc key press
                    switchToStore();
                } else if (event.getCode() == KeyCode.ESCAPE) { // Detect Esc key press
                    removeKeybinds();
                    Transistions.switchToPrimary();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

    }

    /**
     * Removes all key bindings from the current scene.
     */
    private void removeKeybinds() {
        Scene scene = App.getScene();
        scene.setOnKeyPressed(null);
    }

    /**
     * Handles the main game loop, updating the pet's state and visual feedback.
     */
    public void gameLoop() {
        Image  image = null;
        String imageResourcePath;

        if(pet.getHealth() <= 0) {
            pokeNameDied.setText(pet.getName() + "has died");
            deathScreen.setVisible(true);
            deathScreen.setDisable(false);
        }

        if (!pet.isResting() && pet.getHappiness() == 0) { // Angry state
            System.out.println("Not resting, happiness at 0.");
            imageResourcePath = "sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + "_angry" + ".gif";
            // Can't do anything but play
            stateAllowsExerciseButton = false;
            stateAllowsVetButton      = false;
            stateAllowsPlayButton     = true;

        } 
        else if(!pet.isResting() && pet.getHappiness() < 50) { 
            imageResourcePath = "sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + "_angry" + ".gif";

        }// Sleepy state
        else if (!pet.isResting() && pet.getHunger() < 50) { // Hungry state
            System.out.println("Not resting, hunger less than 50.");
            imageResourcePath = "sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + "_hungry" + ".gif";
            
            if (pet.getHunger() >= 25) { // so that it doesn't conflict with super hungry below
                // all commands are allowed
                stateAllowsExerciseButton = true;
                stateAllowsVetButton      = true;
                stateAllowsPlayButton     = true;
            }
        } else if (!pet.isResting()) { // Default state
            System.out.println("Not resting, default.");
            imageResourcePath = "sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + ".gif";
            // all commands are allowed
            stateAllowsExerciseButton = true;
            stateAllowsVetButton      = true;
            stateAllowsPlayButton     = true;
        } else { // Sleeping state
            System.out.println("Sleeping!");
            imageResourcePath = "sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + "_sleep.gif";
            stateAllowsExerciseButton = false;
            stateAllowsVetButton      = false;
            stateAllowsPlayButton     = false;
        }

        image = new Image(getClass().getResourceAsStream(imageResourcePath));
        Character.setImage(image);

        // change colours based on low happiness, low hunger, or low sleep
        if (pet.getHappiness() < 25) { // getting angry!
            System.out.println("Happiness less than 25.");
            Background.setStyle("-fx-background-color: #8B0000;");
        } else if (pet.getHunger() < 25) { // super hungry!
            System.out.println("Hunger less than 25.");
            Background.setStyle("-fx-background-color: #8B8000;");
            // can't do anything! Must go to inventory and feed!
            stateAllowsExerciseButton = false;
            stateAllowsVetButton      = false;
            stateAllowsPlayButton     = false;
        } else if (pet.getSleepiness() < 25) {
            Background.setStyle("-fx-background-color: #00008B;");
        }
    }

    /**
     * Starts the main game loop, updating the game state.
     */
    public void startGameLoop() {
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);
        executor.scheduleAtFixedRate(() -> {
            try {
                gameLoop();
                saveFileManager.writeSaveFile();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, 0, 1, TimeUnit.SECONDS);
    }

    /**
     * Starts or stops the Pomodoro timer and updates the pet's resting state accordingly.
     */
    public void startStop() {
        if (timeline.getStatus() == Timeline.Status.RUNNING && pomodoroTimer.getTime() > 0) {
            // waking up poke
            pet.setResting(false);
            timeline.pause();
            start_stop.setText("Start");

            // setting the image based on its state
            if (pet.getHunger() < 50) {
                Image image = new Image(getClass().getResourceAsStream(
                        "sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + "_hungry" + ".gif"));
            } else if (pet.getHappiness() == 0) {
                Image image = new Image(getClass().getResourceAsStream(
                        "sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + "_angry" + ".gif"));
            }

            Image image = new Image(getClass()
                    .getResourceAsStream("sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + ".gif"));
            Character.setImage(image);
        } else if (pomodoroTimer.getTime() > 0) {
            // sleeping poke
            if (!pomodoroTimer.isBreaking()) {
                pet.setResting(true);
                timeline.play();
                start_stop.setText("Pause");
                Image image = new Image(getClass().getResourceAsStream(
                        "sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + "_sleep.gif"));
                Character.setImage(image);
            } else {
                timeline.play();
                start_stop.setText("Pause");
                Image image = new Image(getClass().getResourceAsStream(
                        "sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + ".gif"));
                Character.setImage(image);
            }

        }
    }

    /**
     * Updates the displayed time in the game UI.
     */
    public void updateTime() {
        int minutes = pomodoroTimer.getTime() / 60;
        int secondsRemaining = pomodoroTimer.getTime() % 60;
        String timeString = String.format("%02d:%02d", minutes, secondsRemaining);

        Time.setText(timeString);
    }

    /**
     * Switches to the store scene.
     * 
     * @throws IOException If an issue occurs while switching to the store scene.
     */
    public void switchToStore() throws IOException {
        stopTimeline();
        removeKeybinds();
        Transistions.switchToStore();
    }
    /**
     * Switches to the inventory scene.
     * 
     * @throws IOException If an issue occurs while switching to the inventory scene.
     */
    public void switchToInventory() throws IOException {
        stopTimeline();
        removeKeybinds();
        Transistions.switchToInventory();
    }

    /**
     * Initializes the main game controller.
     * <p>
     * This method sets up key bindings, initializes the Pomodoro timer, updates the pet's initial state,
     * and starts the game loop and cooldown logic. It also configures the UI components, such as progress bars,
     * balance display, and pet character image, to reflect the current game state.
     * 
     * @param url The location used to resolve relative paths for the root object, or null if the location is not known.
     * @param resources The resources used to localize the root object, or null if the root object is not localized.
     */
    @Override
    public void initialize(URL url, ResourceBundle resources) {
        // Initialize data
        System.out.println(pomodoroTimer.getTime());
        setupKeybinds();
        updateTime();
        ObservableList<PieChart.Data> data;
        if (!pomodoroTimer.isBreaking()) {
            Timer.getStylesheets().add(getClass().getResource("study.css").toExternalForm());
            data = FXCollections.observableArrayList(
                    new PieChart.Data("First", pomodoroTimer.getTime()),
                    new PieChart.Data("Second", 1500 - pomodoroTimer.getTime()));
        } else {
            Timer.getStylesheets().add(getClass().getResource("break.css").toExternalForm());
            data = FXCollections.observableArrayList(
                    new PieChart.Data("First", pomodoroTimer.getTime()),
                    new PieChart.Data("Second", 300 - pomodoroTimer.getTime()));
        }

        // Initalize Pet Data
        try {
            balance.setText("$" + String.valueOf(Player.getInstance().getBalance()));
            pet = Pet.getInstance();
            pet.setResting(false);
            name.setText(pet.getName());
            health.setProgress((double) pet.getHealth() / 100);
            hunger.setProgress((double) pet.getHunger() / 100);
            sleepiness.setProgress((double) pet.getSleepiness() / 100);
            happiness.setProgress((double) pet.getHappiness() / 100);
            Image image = new Image(getClass()
                    .getResourceAsStream("sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + ".gif"));
            Character.setImage(image);

            Timer.setData(data);
            Timer.setRotate(-90);

            // Create Timeline to update the chart every second
            if (timeline == null) {
                timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> changeTime()));
                timeline.setCycleCount(Timeline.INDEFINITE); // Run indefinitely
            }

            cooldownLoop();

            startUpdating();
            startGameLoop();
            pet.startGameTickTimer();

        } catch (Exception e) {
            // TODO Auto-generated catch block
        }

    }

     /**
     * Handles cooldown timers for game actions like play, vet visits, and exercise.
     * <p>
     * Continuously updates cooldown states and modifies UI elements like button states and labels.
     * </p>
     */
    private void cooldownLoop() {
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method
        // 'cooldownLoop'");
        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

        // Define a task to run every second
        Runnable tickTask = new Runnable() {
            // private int secondsElapsed = 0; // Tracks the duration

            @Override
            public void run() {
                int playCooldown = Math.max(pomodoroTimer.getPlayCooldown() - 1, 0);
                int vetCooldown = Math.max(pomodoroTimer.getVetCooldown() - 1, 0);
                int exerciseCooldown = Math.max(pomodoroTimer.getExerciseCooldown() - 1, 0);

                pomodoroTimer.setPlayCooldown(playCooldown);
                pomodoroTimer.setVetCooldown(vetCooldown);
                pomodoroTimer.setExerciseCooldown(exerciseCooldown);

                javafx.application.Platform.runLater(() -> {
                    if (playCooldown > 0 || !stateAllowsPlayButton) { playButton.setDisable(true); }
                    else { playButton.setDisable(false); }
                    
                    if (vetCooldown > 0 || !stateAllowsVetButton) { vetButton.setDisable(true); }
                    else { vetButton.setDisable(false); }

                    if (exerciseCooldown > 0 || !stateAllowsExerciseButton) { exerciseButton.setDisable(true); }
                    else { exerciseButton.setDisable(false); }

                    playCooldownLabel.setText(formatTime(playCooldown));
                    playCooldownLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");

                    vetCooldownLabel.setText(formatTime(vetCooldown));
                    vetCooldownLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");

                    exerciseCooldownLabel.setText(formatTime(exerciseCooldown));
                    exerciseCooldownLabel.setStyle("-fx-text-fill: red;-fx-font-weight: bold;");

                });

            }

        };

        // Schedule the task to run at a fixed rate of 1 second
        scheduler.scheduleAtFixedRate(tickTask, 0, 1, TimeUnit.SECONDS);
    }

    /**
     * Converts a time in seconds to a formatted string in the format mm:ss.
     * 
     * @param seconds The time in seconds to be formatted.
     * @return The formatted time string.
     */
    private String formatTime(int seconds) {
        int minutes = seconds / 60; // Calculate minutes
        int remainingSeconds = seconds % 60; // Calculate remaining seconds
        return String.format("%02d:%02d", minutes, remainingSeconds); // Format as mm:ss
    }

    /**
     * Stops the timeline for game updates.
     */
    public void stopTimeline() {
        if (timeline != null) {
            timeline.stop();
        }
    }

    /**
     * Starts a task to continuously update pet data.
     */
    public void startUpdating() {
        Timer timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                updatePetData();
            }
        }, 0, 1000); // 30 seconds in milliseconds
    }

    /**
     * Updates the pet's progress bars based on its current state.
     */
    public void updatePetData() {
        health.setProgress((double) pet.getHealth() / 100);
        hunger.setProgress((double) pet.getHunger() / 100);
        sleepiness.setProgress((double) pet.getSleepiness() / 100);
        happiness.setProgress((double) pet.getHappiness() / 100);
    }

    /**
     * Handles the transition to a break mode.
     * <p>
     * Updates the timer, increments player balance, and changes UI styles.
     */
    public void startBreak() {
        // incrementing the players balance
        Player.getInstance().setBalance(Player.getInstance().getBalance() + 10);
        balance.setText("$" + String.valueOf(Player.getInstance().getBalance()));

        pomodoroTimer.setTime(300);
        updateTime();
        startStop();
        ObservableList<PieChart.Data> data = Timer.getData();
        if (data == null)
            return;

        double firstValue = pomodoroTimer.getTime();
        double secondValue = 0;

        data.get(0).setPieValue(firstValue);
        data.get(1).setPieValue(secondValue);

        Timer.getStylesheets().clear();
        Timer.getStylesheets().add(getClass().getResource("break.css").toExternalForm());

    }

    /**
     * Handles the transition to a study mode.
     * <p>
     * Updates the timer and changes UI styles.
     */
    public void startStudy() {
        pomodoroTimer.setTime(1500);
        updateTime();
        startStop();
        ObservableList<PieChart.Data> data = Timer.getData();
        if (data == null)
            return;

        double firstValue = pomodoroTimer.getTime();
        double secondValue = 0;

        data.get(0).setPieValue(firstValue);
        data.get(1).setPieValue(secondValue);
        Timer.getStylesheets().clear();
        Timer.getStylesheets().add(getClass().getResource("study.css").toExternalForm());
    }

    /**
     * Updates the remaining time and handles transitions between study and break modes.
     */
    public void changeTime() {
        try {
            System.out.println("timer");
            pomodoroTimer.setTime(pomodoroTimer.getTime() - 1);

            updateTime();
            ObservableList<PieChart.Data> data = Timer.getData();
            if (data == null)
                return;

            double firstValue = data.get(0).getPieValue() - 1;
            double secondValue = data.get(1).getPieValue() + 1;

            data.get(0).setPieValue(firstValue);
            data.get(1).setPieValue(secondValue);
            if (pomodoroTimer.getTime() == 0) {
                pomodoroTimer.setBreaking(!pomodoroTimer.isBreaking());
                if (pomodoroTimer.isBreaking()) {
                    System.out.println("Start break");
                    startBreak();
                } else {
                    System.out.println("Start study");
                    startStudy();
                }
                startStop();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Performs the play action for the pet, increasing happiness and reducing sleepiness.
     */
    @FXML
    public void play() {
        if (!playButton.isDisabled()) {
            // Reset cooldown to 300
            pomodoroTimer.setPlayCooldown(300);

            // Disable the button
            playButton.setDisable(true);

            // Perform action related to "play"
            pet.setHappiness(Math.min(pet.getHappiness() + 25, 100.0));
            pet.setSleepiness(Math.max(pet.getSleepiness() - 10, 0.0));

            // Update UI and data
            updatePetData();
        }
    }

    /**
     * Performs the "exercise" action for the pet, modifying various attributes like health and hunger.
     */
    @FXML
    public void exercise() {
        if (!exerciseButton.isDisabled()) {
            // Reset cooldown to 300
            pomodoroTimer.setExerciseCooldown(300);

            // Disable the button
            exerciseButton.setDisable(true);

            // Perform action related to "exercise"
            pet.setHappiness(Math.min(pet.getHappiness() + 20, 100.0)); // moderately increase happiness
            pet.setHealth(Math.min(pet.getHealth() + 10, 100.0));       // slightly increase health
            pet.setHunger(Math.max(pet.getHunger() - 25, 0.0));         // moderately reduce hunger
            pet.setSleepiness(Math.max(pet.getSleepiness() - 40, 0.0)); // greatly reduce sleep <-- might be a bit imbalanced

            // Update UI and data
            updatePetData();
        }
    }

    /**
     * Performs the "vet" action for the pet, modifying various attributese like health, hunger, happiness, and sleepiness
     */
    @FXML
    public void vet() {
        if (!vetButton.isDisabled()) {
            // Reset cooldown to 300
            pomodoroTimer.setVetCooldown(300);

            // Disable the button
            vetButton.setDisable(true);

            // Perform action related to "visit vet"
            pet.setHealth(Math.min(pet.getHealth() + 10, 100.0));
            pet.setHappiness(Math.max(pet.getHappiness() - 30, 0.0));   // greatly reduce happiness
            pet.setHunger(Math.min(pet.getHunger() + 5, 100.0));
            pet.setSleepiness(Math.min(pet.getSleepiness() + 5, 100.0));

            // Update UI and data
            updatePetData();
        }
    }
}
