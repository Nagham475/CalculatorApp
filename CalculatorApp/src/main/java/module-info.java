module com.mycompany.calculatorapp {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.calculatorapp to javafx.fxml;
    exports com.mycompany.calculatorapp;
}
