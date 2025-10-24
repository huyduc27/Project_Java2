module vn.vaccination {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens vn.vaccination to javafx.fxml;
    opens vn.vaccination.controller to javafx.fxml;
    opens vn.vaccination.model to javafx.base;
    
    exports vn.vaccination;
    exports vn.vaccination.controller;
    exports vn.vaccination.model;
    exports vn.vaccination.service;
    exports vn.vaccination.dao;
}

