package com.mycompany.archery;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import static javafx.application.Application.launch;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;


/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        Circle c1 = new Circle(100);
        Circle c2 = new Circle(80);
        Circle c3 = new Circle(60);
        Circle c4 = new Circle(40);
        Circle c5 = new Circle(20);
        
        c1.setFill(Color.WHITE);
        c2.setFill(Color.BLACK);
        c3.setFill(Color.CYAN);
        c4.setFill(Color.RED);
        c5.setFill(Color.GOLD);
        
        StackPane p = new StackPane();
        p.getChildren().addAll(c1, c2, c3, c4, c5);
        
        scene = new Scene(p, 400, 400);
        stage.setResizable(false);
        scene.setFill(Color.DARKSEAGREEN);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}