module com.example.systeme_gestion_clinique {
    requires jakarta.persistence;
    requires java.sql;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires static lombok;
    requires org.hibernate.orm.core;
    requires layout;
    requires kernel;
    requires jbcrypt;
    requires java.desktop;
    requires com.fasterxml.jackson.databind;
    requires com.almasb.fxgl.entity;
    requires annotations;
    requires javafx.base;
    requires javafx.graphics;
    opens com.example.systeme_gestion_clinique.model to jakarta.persistence,org.hibernate.orm.core;
    opens com.example.systeme_gestion_clinique to org.hibernate.orm.core, javafx.fxml, javafx.graphics;

    opens com.example.systeme_gestion_clinique.controller to javafx.fxml;

    exports com.example.systeme_gestion_clinique.model;
}