module com.groupeshm.gestion_assurance_fx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.groupeshm.gestion_assurance_fx to javafx.fxml;
    opens com.groupeshm.gestion_assurance_fx.entity to javafx.base;
    exports com.groupeshm.gestion_assurance_fx;
}