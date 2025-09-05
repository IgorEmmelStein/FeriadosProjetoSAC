module com.mycompany.feriadosprojetosac {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.base;
    opens controller to javafx.fxml;

    opens com.mycompany.feriadosprojetosac to javafx.fxml;
    opens  classes to javafx.base;  //
    exports com.mycompany.feriadosprojetosac;
}
