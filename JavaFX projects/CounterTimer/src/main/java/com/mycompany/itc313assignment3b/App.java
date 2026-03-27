package com.mycompany.itc313assignment3b;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application{

    @Override
    public void start(Stage stage){
        stage.setTitle("Timer");
	BorderPane pane = new BorderPane();
        pane.setBackground(Background.EMPTY);
        pane.setPadding(new Insets(10, 10, 10, 10));
        
        //create intcounter object and textcounter object
        IntCounter intCounter = new IntCounter(0);
        TextCounter txtCounter = new TextCounter();
        txtCounter.setText(String.valueOf(intCounter.getCount()));
        txtCounter.setFont(Font.font("verdana", FontWeight.BOLD, FontPosture.REGULAR, 50));
        BorderPane.setAlignment(txtCounter, Pos.CENTER);
        pane.setCenter(txtCounter);
        
        //create buttons
	Button start = new Button("Start");
        Button pause = new Button("Pause");
        Button resume = new Button("Resume");

        // add to HBox
	HBox btnBox = new HBox();
        btnBox.getChildren().addAll(start, pause, resume);
        btnBox.setSpacing(25);
        btnBox.setAlignment(Pos.CENTER);
        
        //create menu
        MenuBar menuBar = new MenuBar();
        Menu menuFile = new Menu("File");
        menuBar.getMenus().addAll(menuFile);
        
        MenuItem delay = new MenuItem("Delay");
        MenuItem exit = new MenuItem("Exit");
        menuFile.getItems().addAll(delay, exit);
        
        pane.setTop(menuBar);
        pane.setBottom(btnBox);
         
        start.setOnAction(e -> {
            txtCounter.start();
        });
        
        pause.setOnAction(e -> {
            txtCounter.pause();
        });
        
        resume.setOnAction(e -> {
            txtCounter.resume();
        });
        
        //create dialog, display and prompt user for input
        delay.setOnAction(e -> {
            boolean pass = false;
            txtCounter.pause();
            TextInputDialog textDlg = new TextInputDialog();
            textDlg.setTitle("Enter new timer delay in miliseconds");
            textDlg.setContentText("Delay (ms)");
            textDlg.showAndWait();
            textDlg.getResult();
            int result = 0;
            
            try{
                result = Integer.parseInt(textDlg.getResult());
                if(result > 0){
                    txtCounter.delay(result);
                }else{
                    Alert alert = new Alert(Alert.AlertType.ERROR, "Error, integer must be positive", ButtonType.OK);
                    alert.showAndWait();
                }
            }catch(NumberFormatException ee){
                Alert alert = new Alert(Alert.AlertType.ERROR, "Error, value must be a integer", ButtonType.OK);
                alert.showAndWait();    
            }
        });
        
        exit.setOnAction(e -> {
            stage.close();
        });
    
        var scene = new Scene(pane, 480, 480, Color.WHITE);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}