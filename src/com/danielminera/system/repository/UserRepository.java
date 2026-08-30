package com.danielminera.system.repository;

import com.danielminera.system.config.ConexionDB;
import com.danielminera.system.model.Users;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepository implements UserInterface {

    private final ConexionDB conexionDB = ConexionDB.getInstanciaConexionDB();

    @Override
    public boolean createUser(Users user) {

        String sql = "{call sp_create_users(?, ?, ?, ?, ?)}";

        try (CallableStatement statement = conexionDB.getConnection().prepareCall(sql)) {

            statement.setString(1, user.getName());
            statement.setString(2, user.getLastname());
            statement.setString(3, user.getEmail());
            statement.setString(4, user.getUser());
            statement.setString(5, user.getPassword());

            statement.execute();

            return true;

        } catch (SQLException e) {
            System.out.println("Error al crear usuario: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Users findUserByEmail(String email) {

        String sql = "SELECT name, lastname, email, `user`, password, id_user "
                   + "FROM Users WHERE email = ?";

        try (PreparedStatement statement =
                conexionDB.getConnection().prepareStatement(sql)) {

            statement.setString(1, email);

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
            System.out.println("Error al buscar usuario: " + e.getMessage());
        }

        return null;
    }
}