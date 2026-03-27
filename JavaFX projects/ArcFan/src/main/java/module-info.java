module com.mycompany.itc313assesment2c {
    requires javafx.controls;
    requires javafx.fxml;	
    requires javafx.media;

    opens com.mycompany.itc313assesment2c to javafx.fxml;
    exports com.mycompany.itc313assesment2c;
}
