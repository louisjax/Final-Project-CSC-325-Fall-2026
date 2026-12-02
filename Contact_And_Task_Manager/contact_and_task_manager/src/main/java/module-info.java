module hill.jackson {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;
    requires javafx.base;

    opens hill.jackson to javafx.fxml;
    exports hill.jackson;
}
