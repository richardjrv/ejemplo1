module com.mycompany.ejemplo1 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.ejemplo1 to javafx.fxml;
    exports com.mycompany.ejemplo1;
}
