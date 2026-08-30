package com.danielminera.system.controller;

import com.danielminera.system.utils.ViewFactory;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;

public class DashboardController {

    @FXML
    public void onLogout(MouseEvent event) {
        ViewFactory viewFactory = new ViewFactory();
        viewFactory.viewLogin();
    }
}