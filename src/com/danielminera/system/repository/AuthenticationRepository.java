package com.danielminera.system.repository;

import com.danielminera.system.config.ConexionDB;
import com.danielminera.system.model.Users;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthenticationRepository implements AuthenticationInterface {

    private final ConexionDB conexionDB = ConexionDB.getInstanciaConexionDB();

    @Override
    public Users login(String email, String password) {

        String sql = "SELECT name, lastname, email, `user`, password, id_user "
                   + "FROM Users WHERE email = ? AND password = ?";

        try (PreparedStatement statement =
                conexionDB.getConnection().prepareStatement(sql)) {

            statement.setString(1, email);
            statement.setString(2, password);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new Users(
                            result.getString("name"),
                            result.getString("lastname"),
                            result.getString("email"),
                            result.getString("user"),
                            result.getString("password"),
                            result.getString("id_user")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error en autenticación: " + e.getMessage());
        }

        return null;
    }
}