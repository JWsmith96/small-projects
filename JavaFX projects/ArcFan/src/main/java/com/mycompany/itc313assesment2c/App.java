package com.mycompany.itc313assesment2c;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.layout.BorderPane;
//import javafx.scene.media.Media;
//import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.util.Duration;


/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private double addRotation = 0;

    @Override
    public void start(Stage stage) throws IOException {

        stage.setTitle("Arc Fan");
        
        BorderPane pane = new BorderPane();
        
        Arc arc1 = new Arc();
        Arc arc2 = new Arc();
        Arc arc3 = new Arc();
        Arc arc4 = new Arc();
        Arc center = new Arc();
        
        arc1.setCenterX(50.0f);
        arc1.setCenterY(150.0f);
        
        arc2.setCenterX(250.0f);
        arc2.setCenterY(150.0f);
        
        arc3.setCenterX(150.0f);
        arc3.setCenterY(50.0f);
        
        arc4.setCenterX(150.0f);
        arc4.setCenterY(250.0f);
        
        center.setCenterX(250.0f);
        center.setCenterY(250.0f);
        
        arc1.setRadiusX(100.0f);
        arc1.setRadiusY(15.0f);
        
        arc2.setRadiusX(100.0f);
        arc2.setRadiusY(15.0f);
        
        arc3.setRadiusX(15.0f);
        arc3.setRadiusY(100.0f);
        
        arc4.setRadiusX(15.0f);
        arc4.setRadiusY(100.0f);
        
        center.setRadiusX(40.0f);
        center.setRadiusY(40.0f);
  
        arc1.setStartAngle(0.0f);
        arc1.setLength(500.0f);
        
        arc2.setStartAngle(0.0f);
        arc2.setLength(500.0f);
        
        arc3.setStartAngle(0.0f);
        arc3.setLength(500.0f);
        
        arc4.setStartAngle(0.0f);
        arc4.setLength(500.0f);
        
        center.setStartAngle(0.0f);
        center.setLength(360.0f);
  
        Group group = new Group(arc1, arc2, arc3, arc4, center);
        
        arc1.setTranslateX(100);
        arc1.setTranslateY(100);
        
        arc2.setTranslateX(100);
        arc2.setTranslateY(100);
        
        arc3.setTranslateX(100);
        arc3.setTranslateY(100);
        
        arc4.setTranslateX(100);
        arc4.setTranslateY(100);

        arc1.setFill(Color.BLUE);
        arc2.setFill(Color.BLUE);
        arc3.setFill(Color.RED);
        arc4.setFill(Color.RED);
        
        Timeline forward = new Timeline();
        
        forward.setCycleCount(Integer.MAX_VALUE);
        forward.getKeyFrames().add(
                new KeyFrame(Duration.millis(50), e -> {
                    group.setRotate(addRotation += 15);
                }));
        
        Timeline reverse = new Timeline();
        
        reverse.setCycleCount(Integer.MAX_VALUE);
        reverse.getKeyFrames().add(
                new KeyFrame(Duration.millis(50), e -> {
                    group.setRotate(addRotation -= 15);
                }));
        
        Button startButton = new Button("Start");
        Button reverseButton = new Button("Reverse");
        Button stopButton = new Button("Stop");
        
        ButtonBar bBar = new ButtonBar();       
        bBar.getButtons().addAll(startButton, reverseButton, stopButton);
        
        pane.setBottom(bBar);
        
        
        
//        String soundFile = "beep beep shruuuu.mp3";
//        String soundFile2 = "beep beep.mp3";
//        
//	Media sound = new Media(new File(soundFile).toURI().toString());
//        Media sound2 = new Media(new File(soundFile2).toURI().toString());
//	MediaPlayer player = new MediaPlayer(sound);
//        MediaPlayer player2 = new MediaPlayer(sound2);
    
        
        
        startButton.setOnAction(e -> {
            //player.play();
            reverse.stop();
            forward.play();
        });
        
        reverseButton.setOnAction(e -> {
            //player.play();
            forward.stop();
            reverse.play();
        });
        
        stopButton.setOnAction(e -> {
            //player2.play();
            reverse.stop();
            forward.stop();
        });
        
        pane.getChildren().add(group);
        
        Scene scene = new Scene(pane, 500, 500);
        stage.setScene(scene); 
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }

}