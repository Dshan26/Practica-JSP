package com.autenticacion.modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Clase DAO que encapsula las operaciones de acceso a datos
 * para la entidad Cliente. Implementa el patrón DAO para
 * separar la lógica SQL del resto de la aplicación.
 */
public class ClienteDAO {

    /**
     * Autentica un cliente verificando usuario y contraseña contra la BD.
     *
     * @param usuario    nombre de usuario
     * @param contrasena contraseña del usuario
     * @return objeto Cliente si las credenciales son válidas, null si no
     * @throws SQLException si ocurre un error de base de datos
     */
    public Cliente autenticar(String usuario, String contrasena) throws SQLException {
        String sql = "SELECT * FROM Cliente WHERE Usuario = ? AND Contraseña = ?";
        Connection conexion = null;
        try {
            conexion = ConexionBD.getConexion();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, contrasena);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapearCliente(rs);
            }
            return null;
        } finally {
            ConexionBD.cerrarConexion(conexion);
        }
    }

    /**
     * Crea un objeto Cliente a partir de la fila actual del ResultSet.
     *
     * @param rs ResultSet posicionado en una fila válida
     * @return objeto Cliente con los datos de la fila
     * @throws SQLException si ocurre un error al leer el ResultSet
     */
    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente();
        cliente.setTipoId(rs.getString("TipoID"));
        cliente.setNroId(rs.getString("NroID"));
        cliente.setNombre(rs.getString("Nombre"));
        cliente.setApellido(rs.getString("Apellido"));
        cliente.setUsuario(rs.getString("Usuario"));
        cliente.setContrasena(rs.getString("Contraseña"));
        cliente.setNoCelular(rs.getString("NoCelular"));
        cliente.setCorreoElectronico(rs.getString("CorreoElectronico"));
        return cliente;
    }
}
