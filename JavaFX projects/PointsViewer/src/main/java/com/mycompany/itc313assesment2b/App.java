package com.mycompany.itc313assesment2b;

import java.io.File;
import java.io.FileWriter;
import java.net.URISyntaxException;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Scanner;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private double originalX = 200f;
    private double originalY = 200f;

    @Override
    public void start(Stage stage) throws IOException  {
        
        stage.setTitle("Show Points");
        
        BorderPane pane = new BorderPane();
        ObservableList<Circle> obsList = FXCollections.observableArrayList();
        
        Label l = new Label();
        pane.setBottom(l);
        BorderPane.setAlignment(l, Pos.CENTER);     
        
        File tempRoot;
        try {
            tempRoot = new File(App.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getParentFile().getParentFile();
        } catch (URISyntaxException e) {
            tempRoot = new File(".");
        }
        final File projectRoot = tempRoot;
        File file = new File(projectRoot, "points.txt");
        Scanner scanner = new Scanner(file);
        
        while(scanner.hasNext()){
            String data = scanner.nextLine();
            if(scanner.hasNext()){
                scanner.nextLine();
            }
            
            int indexX = data.indexOf(";");
            String inputX = data.substring(2, indexX);
            int x = Integer.valueOf(inputX);
            
            int indexY =  2 + data.indexOf("y");
            String inputY = data.substring(indexY);
            int y = Integer.valueOf(inputY);
            
            Circle c = new Circle(5);
            
            c.setCenterX(x);
            c.setCenterY(y);

            obsList.add(c);   
            
            c.setOnMouseEntered(e -> {            
            int tempx = (int)(e.getX());
            int tempy = (int)(e.getY());
            l.setFont(Font.font("Arial", 12));
            l.setText("x:" + tempx + "  Y:" + tempy);
        });
        
	c.setOnMousePressed((MouseEvent m) -> {
            scene.setCursor(Cursor.CLOSED_HAND);
	});
		
		
	c.setOnMouseReleased((MouseEvent m) -> {
            scene.setCursor(Cursor.DEFAULT);
            int tempx = (int)(m.getX());
            int tempy = (int)(m.getY());
            l.setFont(Font.font("Arial", 12));
            l.setText("*x:" + tempx + "  Y:" + tempy);
                        
	});
						
				
	c.setOnMouseDragged((MouseEvent m) -> {
            
            
            double offsetX = m.getX() - originalX;
            double offsetY = m.getY() - originalY;
		
            c.setCenterX(c.getCenterX() + offsetX);
            c.setCenterY(c.getCenterY() + offsetY);
		
            originalX = m.getX();
            originalY = m.getY();
                        
                        
	});
                
        ContextMenu cm = new ContextMenu();
                
            Menu MenuDelete = new Menu("Delete");

            cm.getItems().addAll(MenuDelete);

            c.setOnContextMenuRequested(e -> {
                cm.show(c.getScene().getWindow(), e.getSceneX(), e.getSceneY());
            });

            MenuDelete.setOnAction(e -> {
                pane.getChildren().remove(c);
            });

            FileWriter writer = new FileWriter(new File(projectRoot, "points.txt"));

            stage.setOnCloseRequest(e -> {
                for(int i = 0; i < obsList.size(); i++){   
                    int ix = (int) obsList.get(i).getCenterX();
                    int iy = (int) obsList.get(i).getCenterY();
                    try {
                        writer.write("x=" + ix + "; y=" + iy + "\n");
                        writer.write("\n");
                    } catch (IOException ex) {
                    }
                }
            try {
                writer.close();
            } catch (IOException ex) {
            }
            });
            
            pane.getChildren().addAll(c);
        }
             
        
        scene = new Scene(pane, 400, 400);
        stage.setScene(scene);
        stage.show();
    }


    public static void main(String[] args) {
        launch();
    }

}