package com.example;

import java.io.IOException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.ResourceBundle;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

/**
 * Controller for managing the login process to access parental controls.
 * <p>
 * This class handles user authentication by validating the entered password against a securely hashed password.
 * It also initializes and manages various UI components, such as error messages and session statistics.
 * 
 * @author Group 9
 * @version 1.0
 */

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

    /**
     * Initializes the login controller and sets up UI components.
     * <p>
     * @param url The location used to resolve relative paths for the root object
     * @param resources The resources used to localize the root object
     * Ensures the error message label is hidden at startup.
     */

    public void initialize(URL url, ResourceBundle resources) {
        errorMessageLabel.setVisible(false);
    }

    /**
     * Switches to the primary scene.
     * 
     * @throws IOException If there is an issue switching to the primary scene.
     */
    public void switchToPrimary() throws IOException {
        Transistions.switchToPrimary();
    }

    /**
     * Handles the login process by validating the entered password against a securely hashed password.
     * <p>
     * If the password is correct, the user is navigated to the parental controls. Otherwise, an error message is displayed.
     * </p>
     * 
     * @throws IOException If there is an issue switching scenes.
     */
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

    /**
     * Hashes a password using PBKDF2 with a random salt.
     * <p>
     * The hashed password is stored as a Base64-encoded string, combining both the salt and hash for storage.
     * 
     * @param password The plaintext password to hash.
     * @return The Base64-encoded salted hash of the password.
     * @throws Exception If there is an issue during hashing.
     */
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

    /**
     * Verifies a password by comparing it with a stored salted hash.
     * <p>
     * The method extracts the salt from the stored hash, rehashes the input password using the extracted salt, 
     * and compares the resulting hash with the stored hash.
     * 
     * @param password    The plaintext password to verify.
     * @param storedHash  The Base64-encoded salted hash to compare against.
     * @return {@code true} if the password matches the hash; {@code false} otherwise.
     * @throws Exception If there is an issue during verification.
     */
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

    /**
     * Generates a random salt for password hashing.
     * <p>
     * The salt is a 16-byte array generated using a secure random number generator.
     * 
     * @return A byte array containing the generated salt.
     */
    private static byte[] generateSalt() {
        SecureRandom sr = new SecureRandom();
        byte[] salt = new byte[16]; // Salt length is 16 bytes (for 256-bit hash)
        sr.nextBytes(salt);
        return salt;
    }
}