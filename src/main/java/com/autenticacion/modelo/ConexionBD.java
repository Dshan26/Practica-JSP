package com.autenticacion.modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase utilitaria que centraliza la configuración JDBC
 * y provee conexiones a la base de datos MySQL.
 */
public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/clientes_db";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "Shan.26camilo";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    /**
     * Establece y retorna una conexión a la base de datos MySQL.
     *
     * @return Connection activa a la base de datos clientes_db
     * @throws SQLException si no se puede establecer la conexión o cargar el driver
     */
    public static Connection getConexion() throws SQLException {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se pudo cargar el driver JDBC: " + DRIVER, e);
        }
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }

    /**
     * Cierra la conexión a la base de datos de forma segura.
     *
     * @param conexion la conexión a cerrar (puede ser null)
     */
    public static void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException e) {
                // Error al cerrar la conexión; se ignora de forma segura
            }
        }
    }
}
