module org.example.myproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;

    opens org.example.myproject to javafx.fxml;
    opens org.example.myproject.view to javafx.fxml;
    opens org.example.myproject.model to com.google.gson;

    exports org.example.myproject;
    exports org.example.myproject.view;
    exports org.example.myproject.model;
}