package com.mycompany.itc313assignment3c;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


/**
 * JavaFX LightDisplay
 */
public class LightDisplay extends javafx.application.Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Timer");
	BorderPane pane = new BorderPane();
        pane.setBackground(Background.EMPTY);
        pane.setPadding(new Insets(10, 10, 10, 10));
        
        //create flashing light objects
        int radius = 20;
        FlashingLight f1 = new FlashingLight(20);
        FlashingLight f2 = new FlashingLight(20);
        FlashingLight f3 = new FlashingLight(20);
        FlashingLight f4 = new FlashingLight(20);
        FlashingLight f5 = new FlashingLight(20);
        FlashingLight f6 = new FlashingLight(20);
        f1.setFill(Color.RED);
        f2.setFill(Color.BLUE);
        f3.setFill(Color.GREEN);
        f4.setFill(Color.YELLOW);
        f5.setFill(Color.BLACK);
        f6.setFill(Color.PINK);
        
        //create Hbox to list Lights
        HBox lightBox = new HBox();
        lightBox.getChildren().addAll(f1, f2, f3, f4, f5, f6);
        lightBox.setAlignment(Pos.CENTER);
        pane.setCenter(lightBox);
        
        //create buttons
	Button start = new Button("Start");
        Button stop = new Button("Stop");
        Button pause = new Button("Pause");
        Button resume = new Button("Resume");
        
        // add to HBox
	HBox btnBox = new HBox();
        btnBox.getChildren().addAll(start,stop, pause, resume);
        btnBox.setSpacing(25);
        btnBox.setAlignment(Pos.CENTER);
        
        //create menu
        MenuBar menuBar = new MenuBar();
        Menu menuFile = new Menu("File");
        Menu menuHelp = new Menu("Help");
        menuBar.getMenus().addAll(menuFile, menuHelp);
        
        MenuItem exit = new MenuItem("Exit");
        MenuItem info = new MenuItem("Info");
        menuFile.getItems().addAll(exit);
        menuHelp.getItems().addAll(info);
        
        pane.setTop(menuBar);
        pane.setBottom(btnBox);

        start.setOnAction(e -> {
            f1.start();
            f2.start();
            f3.start();
            f4.start();
            f5.start();
            f6.start();
        });
        
        pause.setOnAction(e -> {
            f1.pause();
            f2.pause();
            f3.pause();
            f4.pause();
            f5.pause();
            f6.pause();
        });
        
        resume.setOnAction(e -> {
            f1.resume();
            f2.resume();
            f3.resume();
            f4.resume();
            f5.resume();
            f6.resume();
        });
        
        stop.setOnAction(e -> {
            f1.stop();
            f2.stop();
            f3.stop();
            f4.stop();
            f5.stop();
            f6.stop();
        });
        
        //create dialog and display
        info.setOnAction(e -> {
            Dialog<String> dialog = new Dialog<String>();
            dialog.setTitle("About Light Display");
            dialog.setContentText("Light Display Application\n Version 1.0\n\n A Javafx Application for displaying Lights.\n\n © Joseph Smith" );
            dialog.getDialogPane().getButtonTypes().addAll(ButtonType.CLOSE);
            dialog.showAndWait();
        });
        
        exit.setOnAction(e -> {
            stage.close();
        });
        
        var scene = new Scene(pane, 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}