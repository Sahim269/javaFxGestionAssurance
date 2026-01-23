module com.groupeshm.gestion_assurance_fx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jakarta.persistence;
    requires org.hibernate.orm.core;


    opens com.groupeshm.gestion_assurance_fx to javafx.fxml;
    opens com.groupeshm.gestion_assurance_fx.entity to javafx.base, org.hibernate.orm.core;
    exports com.groupeshm.gestion_assurance_fx;
}