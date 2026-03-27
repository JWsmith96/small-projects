package com.mycompany.itc313assignment3a;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
/**
 * JavaFX App
 */
public class App extends Application {
    Connection connection = null;
    
    @Override
    public void start(Stage stage) throws FileNotFoundException, IOException {
        String url = "jdbc:mysql://localhost:3306/taxmanagementsystem";
        String username = "root";
        String password = "root";
        
        try {
            connection = DriverManager.getConnection(url, username, password);
	}
	catch (SQLException sqlEx) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Error Connecting to the Database", ButtonType.OK);
            alert.setContentText(sqlEx.getMessage());
            alert.showAndWait();
            System.exit(0);
	}
        
        // layout the required components
	stage.setTitle("Tax Management Database");
	GridPane pane = new GridPane();
	pane.setBackground(Background.EMPTY);
        pane.setPadding(new Insets(10, 10, 10, 10)); 
        pane.setVgap(5); 
        pane.setHgap(5);
        pane.setAlignment(Pos.CENTER);
        
	// center row of text fields
	TextField txtID = new TextField();
	TextField txtFinancialYear = new TextField();
	TextField txtTaxableIncome = new TextField();
        TextField txtTax = new TextField();
        
        // create calculate button
	Button btnCalculate = new Button("Calculate");
        
        // text field labels
	Label labelID = new Label("ID");
        Label labelFinancialYear = new Label("FinancialYear");
        Label labelTaxableIncome = new Label("TaxableIncome");
        Label labelTax = new Label("Tax");
        
        //create more buttons
	Button btnUpdate = new Button("Update");
        Button btnSearch = new Button("Search");
        Button btnDelete = new Button("Delete");

        // add to HBox
	HBox hBoxBottom = new HBox();
        hBoxBottom.getChildren().addAll(btnSearch, btnUpdate, btnDelete);
        hBoxBottom.setSpacing(25);
        hBoxBottom.setAlignment(Pos.CENTER);
        
	// layout the Boxes and buttons in the BorderPane
        pane.add(labelID, 0, 0);
        pane.add(txtID, 1, 0);
        pane.add(labelFinancialYear, 0, 1);
        pane.add(txtFinancialYear, 1, 1);
        pane.add(labelTaxableIncome, 0, 2);
        pane.add(txtTaxableIncome, 1, 2);
        pane.add(labelTax, 0, 3);
        pane.add(txtTax, 1, 3);
        pane.add(btnCalculate, 1, 4);
        pane.add(hBoxBottom, 1, 6);
        
        //read in tax formatting from file
        File tempRoot;
        try {
            tempRoot = new File(App.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getParentFile().getParentFile();
        } catch (URISyntaxException e) {
            tempRoot = new File(".");
        }
        File file = new File(tempRoot, "taxrates.txt");
        Scanner scanner = new Scanner(file);
           
        //first line
        scanner.nextLine();
        String data = scanner.nextLine();
        
        //b = bracket ,number = line , letter = position
        //second line
        data = scanner.nextLine();
        int b2aindex = data.indexOf("$");
        String b2atemp = data.substring(b2aindex, b2aindex + 7);
        b2atemp = b2atemp.replaceAll("[^\\d.]", "");
        int b2a = Integer.valueOf(b2atemp);
        
        int b2bindex = data.indexOf("-");
        
        String b2TOI = data.substring(b2bindex + 10);
        b2TOI = b2TOI.replaceAll("[^\\d.]", "");
        String b2ctemp = b2TOI.substring(0, 2);
        double b2c = Integer.valueOf(b2ctemp) * 0.01;
        
        //third line
        data = scanner.nextLine();
        int b3aindex = data.indexOf("$");
        String b3atemp = data.substring(b3aindex, b3aindex + 7);
        b3atemp = b3atemp.replaceAll("[^\\d.]", "");
        int b3a = Integer.valueOf(b3atemp);
        
        int b3bindex = data.indexOf("-");
        
        String b3TOI = data.substring(b3bindex + 10);
        b3TOI = b3TOI.replaceAll("[^\\d.]", "");
        String b3ctemp = b3TOI.substring(0, 4);
        String b3dtemp = b3TOI.substring(4, 8);
        int b3c = Integer.valueOf(b3ctemp);
        double b3d = Double.valueOf(b3dtemp) * 0.01;
        
        //fourth line
        data = scanner.nextLine();
        int b4aindex = data.indexOf("$");
        String b4atemp = data.substring(b4aindex, b4aindex + 8);
        b4atemp = b4atemp.replaceAll("[^\\d.]", "");
        int b4a = Integer.valueOf(b4atemp);
        
        int b4bindex = data.indexOf("-");
        
        String b4TOI = data.substring(b4bindex + 10);
        b4TOI = b4TOI.replaceAll("[^\\d.]", "");
        String b4ctemp = b4TOI.substring(0, 5);
        String b4dtemp = b4TOI.substring(5, 7);
        int b4c = Integer.valueOf(b4ctemp);
        double b4d = Integer.valueOf(b4dtemp) * 0.01;
        
        //fith line
        data = scanner.nextLine();
        int b5aindex = data.indexOf("$");
        String b5atemp = data.substring(b5aindex, b5aindex + 8);
        b5atemp = b5atemp.replaceAll("[^\\d.]", "");
        int b5a = Integer.valueOf(b5atemp);
                
        String b5TOI = data.substring(b5aindex + 8);
        b5TOI = b5TOI.replaceAll("[^\\d.]", "");
        String b5ctemp = b5TOI.substring(0, 5);
        String b5dtemp = b5TOI.substring(5, 7);
        int b5c = Integer.valueOf(b5ctemp);
        double b5d = Integer.valueOf(b5dtemp) * 0.01;

        scanner.close();
        
        btnCalculate.setOnAction((ActionEvent e) -> {
            PreparedStatement statement = null;
            
            String id = txtID.getText().trim();
            double taxableIncome = Double.parseDouble(txtTaxableIncome.getText().trim());
            String financialYear = txtFinancialYear.getText().trim();
            
            //calculate taxes
            double tax;
            
            if(taxableIncome > b5a){
                tax = ((taxableIncome - (b5a - 1)) * b5d) + b5c;
            }else if(taxableIncome > b4a){
                tax = ((taxableIncome - (b4a - 1)) * b4d) + b4c;
            }else if(taxableIncome > b3a){
                tax = ((taxableIncome - (b3a - 1)) * b3d) + b3c;
            }else if(taxableIncome > b2a){
                tax = (taxableIncome - (b2a - 1)) * b2c;
            }else
                tax = 0;
            
            //store in database
            String query = "INSERT INTO taxmanagementsystem.taxresult(ID, "
                    + "FinancialYear, TaxableIncome, Tax)"
                    + "VALUES('" + id + "','" + financialYear + "','" + taxableIncome + "','" + tax + "');";
            try {
                statement = connection.prepareStatement(query);
                statement.executeUpdate(); 
            }
            catch (NumberFormatException | SQLException ex) {
		Alert alert = new Alert(Alert.AlertType.ERROR, "Error", ButtonType.OK);
		alert.setContentText(ex.getMessage());
		alert.showAndWait();
            }
            
            String taxableIncomeString = String.valueOf(taxableIncome);
            String taxString = String.valueOf(tax);
            
            txtID.setText(id);
            txtFinancialYear.setText(financialYear);
            txtTaxableIncome.setText(taxableIncomeString);
            txtTax.setText(taxString);
        });
        
        btnUpdate.setOnAction((ActionEvent e) -> {
            PreparedStatement statement = null;
             
            try {
                String id = txtID.getText().trim();
                double taxableIncome = Double.parseDouble(txtTaxableIncome.getText().trim());
                String financialYear = txtFinancialYear.getText().trim();
                String query = "UPDATE taxresult SET FinancialYear='" + financialYear + "', TaxableIncome='" + taxableIncome + "' WHERE ID='" + id + "';";
                
                statement = connection.prepareStatement(query);
                statement.executeUpdate();
            }
            catch (NumberFormatException | SQLException ex) {
		Alert alert = new Alert(Alert.AlertType.ERROR, "Error", ButtonType.OK);
		alert.setContentText(ex.getMessage());
		alert.showAndWait();
            }         
        });
        
        btnSearch.setOnAction((ActionEvent e) -> {
            PreparedStatement statement = null;
            ResultSet result = null;
             
            try {
                String id = txtID.getText().trim();
                String query = "SELECT * FROM taxresult WHERE ID='" + id + "';";
                
                statement = connection.prepareStatement(query);
                result = statement.executeQuery();
                
                // set the fields with the returned values else clear the fields
                if(result.next()){
                    txtID.setText(result.getString("ID"));
                    txtFinancialYear.setText(result.getString("FinancialYear"));
                    txtTaxableIncome.setText(result.getString("TaxableIncome"));
                    txtTax.setText(result.getString("Tax"));	
                }else{
                    txtFinancialYear.clear();
                    txtTaxableIncome.clear();
                    txtTax.clear();	
                }
            }
            catch (NumberFormatException | SQLException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Error", ButtonType.OK);
		alert.setContentText(ex.getMessage());
		alert.showAndWait();
            }
        });
        
        btnDelete.setOnAction((ActionEvent e) -> {
            PreparedStatement statement = null;
             
            try {
                String id = txtID.getText().trim();
                String query = "DELETE FROM taxresult WHERE ID='" + id + "';";
                
                statement = connection.prepareStatement(query);
                statement.executeUpdate();
                
                //clear textfields on deletion
                txtFinancialYear.clear();
                txtTaxableIncome.clear();
                txtTax.clear();	
            }
            catch (NumberFormatException | SQLException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Error", ButtonType.OK);
		alert.setContentText(ex.getMessage());
		alert.showAndWait();
            }
        });
        var scene = new Scene(pane, 400, 400, Color.ALICEBLUE);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}