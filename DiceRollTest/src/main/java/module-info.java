module com.example.dicerolltest {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.dicerolltest to javafx.fxml;
    exports com.example.dicerolltest;
}