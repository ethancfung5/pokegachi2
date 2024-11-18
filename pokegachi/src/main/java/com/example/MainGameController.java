package com.example;

import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;

public class MainGameController implements Initializable {
  
    @FXML
    private PieChart Timer;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Timer.getData().add(new PieChart.Data("Timer", 100));
    }
}
