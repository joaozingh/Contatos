module org.agenda1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;
    requires jakarta.persistence;


    opens org.agenda1 to javafx.fxml;
    exports org.agenda1;
    exports org.MODEL;
    opens org.MODEL to javafx.fxml;
}