package com.danielminera.system.controller;

import com.danielminera.system.model.Users;
import com.danielminera.system.service.UserService;
import com.danielminera.system.utils.AlertInformation;
import com.danielminera.system.utils.Validations;
import com.danielminera.system.utils.ViewFactory;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class RegisterController implements Initializable {

    @FXML
    private TextField txtUser;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtLastName;

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField pwdPassword;

    @FXML
    private PasswordField pwdConfirmPassword;

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnCreateUser;

    private final Validations validate = new Validations();
    private final AlertInformation alertInfo = new AlertInformation();
    private final UserService userService = new UserService();

    @Override
    public void initialize(URL url, ResourceBundle rb) {

    }

    @FXML
    public void onCanceRegister(MouseEvent event) {
        ViewFactory viewFactory = new ViewFactory();
        viewFactory.viewLogin();
    }

    @FXML
    public void onRegisterUser(MouseEvent event) {

        String user = txtUser.getText().trim();
        String name = txtName.getText().trim();
        String lastName = txtLastName.getText().trim();
        String email = txtEmail.getText().trim();
        String password = pwdPassword.getText().trim();
        String confirmPassword = pwdConfirmPassword.getText().trim();

        // Validar campos vacíos
        if (validate.validateTextEmpty(user)
                || validate.validateTextEmpty(name)
                || validate.validateTextEmpty(lastName)
                || validate.validateTextEmpty(email)
                || validate.validateTextEmpty(password)
                || validate.validateTextEmpty(confirmPassword)) {

            alertInfo.viewAlert(
                    "ERROR",
                    "ERROR DE CAMPO",
                    "ERROR CAMPOS VACÍOS",
                    "NO LLENASTE LOS CAMPOS"
            );

            return;
        }

        // Validar correo
        if (!validate.validateEmail(email)) {

            alertInfo.viewAlert(
                    "ERROR",
                    "ERROR DE EMAIL",
                    "ERROR CAMPO EMAIL",
                    "INGRESASTE UN EMAIL INCORRECTO"
            );

            return;
        }

        // Validar contraseñas
        if (!password.equals(confirmPassword)) {

            alertInfo.viewAlert(
                    "ERROR",
                    "ERROR DE CONTRASEÑA",
                    "LAS CONTRASEÑAS NO COINCIDEN",
                    "VERIFICA LAS CONTRASEÑAS INGRESADAS"
            );

            return;
        }

        // Crear objeto usuario
        Users newUser = new Users(
                name,
                lastName,
                email,
                user,
                password,
                null
        );

        // Guardar usuario en la base de datos
        boolean created = userService.createUser(newUser);

        if (created) {

            alertInfo.viewAlert(
                    "INFORMACIÓN",
                    "USUARIO CREADO",
                    "REGISTRO EXITOSO",
                    "EL USUARIO FUE CREADO CORRECTAMENTE"
            );

            // Regresar al Login
            ViewFactory viewFactory = new ViewFactory();
            viewFactory.viewLogin();

        } else {

            alertInfo.viewAlert(
                    "ERROR",
                    "ERROR AL CREAR USUARIO",
                    "NO SE PUDO CREAR EL USUARIO",
                    "OCURRIÓ UN ERROR AL GUARDAR EL USUARIO"
            );
        }
    }
}