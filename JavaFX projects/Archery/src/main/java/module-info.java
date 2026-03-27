module com.mycompany.archery {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.archery to javafx.fxml;
    exports com.mycompany.archery;
}
