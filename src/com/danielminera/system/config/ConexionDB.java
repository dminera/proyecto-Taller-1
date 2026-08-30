package com.danielminera.system.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static ConexionDB instanciaConexionDB;
    private Connection connection;

    private ConexionDB() {
        conectar();
    }

    private void conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://"
                    + Enviroment.LOCATION_SERVICE
                    + "/"
                    + Enviroment.DATA_BASE
                    + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

            connection = DriverManager.getConnection(
                    url,
                    Enviroment.USER,
                    Enviroment.PASSWORD
            );

            System.out.println("Conexion a la base de datos exitosa.");

        } catch (ClassNotFoundException e) {
            System.out.println("No se encontro el driver de MySQL: " + e.getMessage());

        } catch (SQLException e) {
            System.out.println("Error de conexion a la base de datos:");
            System.out.println(e.getMessage());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static ConexionDB getInstanciaConexionDB() {
        if (instanciaConexionDB == null) {
            instanciaConexionDB = new ConexionDB();
        }

        return instanciaConexionDB;
    }

    public Connection getConnection() {

        try {
            if (connection == null || connection.isClosed()) {
                conectar();
            }
        } catch (SQLException e) {
            System.out.println("Error comprobando la conexion: " + e.getMessage());
        }

        return connection;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }
}
