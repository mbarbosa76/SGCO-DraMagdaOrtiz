package com.sgco.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/sgco_dramagdaortiz";

    private static final String USUARIO =
            "root";

    private static final String CLAVE =
            "root";

    public static Connection obtenerConexion() {

        try {

            Connection conexion =
                    DriverManager.getConnection(
                            URL,
                            USUARIO,
                            CLAVE);

            System.out.println("Conexión exitosa");

            return conexion;

        } catch (SQLException e) {

            System.out.println(
                    "Error de conexión: "
                            + e.getMessage());

            return null;
        }
    }
}