package com.mycompany.itc313assesment2a;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application {
    
    private static Scene scene;

    @Override
    public void start(Stage stage) {

        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
            new PieChart.Data("ATC", 10),
            new PieChart.Data("NSW", 20),
            new PieChart.Data("VIC", 15),
            new PieChart.Data("QLD", 15),
            new PieChart.Data("SA", 15),
            new PieChart.Data("WA", 15),
            new PieChart.Data("NT", 5),
            new PieChart.Data("TAS", 5));
            
        PieChart pieChart = new PieChart();
        pieChart.setData(pieChartData);
        pieChart.setTitle("XYZ");
        pieChart.setClockwise(true);
        pieChart.setLabelLineLength(50);
        pieChart.setLabelsVisible(true);
        pieChart.setStartAngle(90); 

        Group root = new Group(pieChart);
        
        stage.setTitle("Sales summary for XYZ"); 
        scene = new Scene(root, 500, 500);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}