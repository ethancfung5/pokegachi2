package com.example;

import javafx.fxml.FXML;
import java.io.IOException;
public class InventoryController {



    public void switchToStore() throws IOException {
        Transistions.switchToStore();
    }
    public void switchToMain() throws IOException {
        Transistions.switchToMain();
    }
}