module com.example.winterwonderland {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.winterwonderland to javafx.fxml;
    exports com.example.winterwonderland;
}