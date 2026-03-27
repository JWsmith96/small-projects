module com.mycompany.itc313assesment2b {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.itc313assesment2b to javafx.fxml;
    exports com.mycompany.itc313assesment2b;
}
