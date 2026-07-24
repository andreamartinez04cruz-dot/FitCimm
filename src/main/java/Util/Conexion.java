package Util;

import java.sql.Connection;  //Conexion con la base de datos
import java.sql.DriverManager; //Abrir la conexion con la DB
import java.sql.SQLException; //Si hay algun error en la conexion

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/fit_cimm";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "root";


    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver MySQL no encontrado", e);
        }
    }

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }
}
