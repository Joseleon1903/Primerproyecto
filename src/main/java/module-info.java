module gs.hexagonaldemo.primerproyecto {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens gs.hexagonaldemo.primerproyecto to javafx.fxml;
    exports gs.hexagonaldemo.primerproyecto;
    exports gs.hexagonaldemo.primerproyecto.controller;
    exports gs.hexagonaldemo.primerproyecto.controller.admin;
    exports gs.hexagonaldemo.primerproyecto.controller.client;
    exports gs.hexagonaldemo.primerproyecto.models;
    exports gs.hexagonaldemo.primerproyecto.views;
}