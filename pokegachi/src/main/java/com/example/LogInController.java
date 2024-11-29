package com.example;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;

import javafx.fxml.FXML;
import org.json.JSONObject;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;
import java.nio.file.Path;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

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

    @FXML
    private TextField parentPassword;

    @FXML
    private Label errorMessageLabel;

    @Override
    public void initialize(URL url, ResourceBundle resources) {
        // try {
        // if (!jsonRead) {
        // readParentalControls();
        // jsonRead = true;
        // }
        // if (totalStudyTime != null) {
        // totalStudyTime.setText(String.valueOf(totalTime));
        // }
        // if (averageStudyTime != null) {
        // averageStudyTime.setText(String.valueOf(totalTime / totalSessions));
        // }
        // } catch (IOException e) {
        // System.err.println("Error reading file: " + e.getMessage());
        // }
    }

    public void initialize() {
        errorMessageLabel.setVisible(false);
    }

    public void switchToPrimary() throws IOException {
        Transistions.switchToPrimary();
    }
    @FXML
    private void logIn() throws IOException {
        try {
            String hashPassword = hashPassword("thomas");
            String password = parentPassword.getText();
            // System.out.println(password);
            if (password != null) {
                boolean isPasswordValid = LogInController.verifyPassword(password, hashPassword);
                System.out.println("Password valid: " + isPasswordValid);
                errorMessageLabel.setVisible(false);
                if (isPasswordValid) {
                    Transistions.switchToParentalControls();
                } else {
                    errorMessageLabel.setText("Wrong password");
                    errorMessageLabel.setVisible(true); // Make the label visible
                    errorMessageLabel.setStyle("-fx-text-fill: red;"); // Set red color
                }
            }
        } catch (IOException e) {
            System.err.println("I/O Error from LogIn");
        } catch (Exception e) {
            System.err.println("Error verifying password");
        }
    }

    // Method to hash a password using PBKDF2 with Salt
    public static String hashPassword(String password) throws Exception {
        // Generate a random salt
        byte[] salt = generateSalt();

        // Hash the password using PBKDF2 with a salt
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 10000, 256); // 10,000 iterations, 256-bit hash
        SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] hash = skf.generateSecret(spec).getEncoded();

        // Combine the salt and hash for storage
        byte[] saltAndHash = new byte[salt.length + hash.length];
        System.arraycopy(salt, 0, saltAndHash, 0, salt.length);
        System.arraycopy(hash, 0, saltAndHash, salt.length, hash.length);

        // Return the result as Base64 to store
        return Base64.getEncoder().encodeToString(saltAndHash);
    }

    // Method to verify the password by comparing it with the stored hash
    public static boolean verifyPassword(String password, String storedHash) throws Exception {
        // Decode the stored hash
        byte[] decodedHash = Base64.getDecoder().decode(storedHash);

        // Extract salt from the stored hash
        byte[] salt = new byte[16]; // Salt length is 16 bytes (for 256-bit hash)
        System.arraycopy(decodedHash, 0, salt, 0, salt.length);

        // Extract the hash from the stored hash
        byte[] storedPasswordHash = new byte[decodedHash.length - salt.length];
        System.arraycopy(decodedHash, salt.length, storedPasswordHash, 0, storedPasswordHash.length);

        // Hash the input password using the extracted salt
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 10000, 256);
        SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] passwordHash = skf.generateSecret(spec).getEncoded();

        // Compare the two hashes
        return MessageDigest.isEqual(storedPasswordHash, passwordHash);
    }

    // Generate a random salt
    private static byte[] generateSalt() {
        SecureRandom sr = new SecureRandom();
        byte[] salt = new byte[16]; // Salt length is 16 bytes (for 256-bit hash)
        sr.nextBytes(salt);
        return salt;
    }
}