package com.danielminera.system.controller;

import com.danielminera.system.repository.AuthenticationStatus;
import com.danielminera.system.service.AuthenticationService;
import com.danielminera.system.utils.AlertInformation;
import com.danielminera.system.utils.ViewFactory;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class LoginController implements Initializable {

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtPassword;

    private final AuthenticationService authenticationService =
            new AuthenticationService();

    private final AlertInformation alertInfo =
            new AlertInformation();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    @FXML
    public void onRegister(MouseEvent event) {
        ViewFactory viewFactory = new ViewFactory();
        viewFactory.viewRegister();
    }

    @FXML
    public void onLogin(MouseEvent event) {

        String email = txtEmail.getText().trim();
        String password = txtPassword.getText().trim();

        if (email.isEmpty() || password.isEmpty()) {

            alertInfo.viewAlert(
                    "ERROR",
                    "CAMPOS VACÍOS",
                    "INGRESE SUS DATOS",
                    "Debe ingresar correo y contraseña."
            );

            return;
        }

        AuthenticationStatus status =
                authenticationService.authenticate(email, password);

        if (status == AuthenticationStatus.LOGIN_SUCCESS) {

            ViewFactory viewFactory = new ViewFactory();
            viewFactory.viewDashboard();

        } else {

            alertInfo.viewAlert(
                    "ERROR",
                    "USUARIO NO EXISTE",
                    "CUENTA NO ENCONTRADA",
                    "Debe registrarse para poder ingresar."
            );
        }
    }
}
        
    
