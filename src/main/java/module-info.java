module part1.home1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens part1.home1 to javafx.fxml;
    exports part1.home1;
}