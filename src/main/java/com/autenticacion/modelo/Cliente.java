package com.autenticacion.modelo;

/**
 * Clase POJO que representa la entidad Cliente de la base de datos.
 * Encapsula los 8 campos de la tabla Cliente.
 */
public class Cliente {

    private String tipoId;
    private String nroId;
    private String nombre;
    private String apellido;
    private String usuario;
    private String contrasena;
    private String noCelular;
    private String correoElectronico;

    /**
     * Constructor vacío.
     */
    public Cliente() {
    }

    /**
     * Constructor completo con los 8 atributos.
     */
    public Cliente(String tipoId, String nroId, String nombre, String apellido,
                   String usuario, String contrasena, String noCelular,
                   String correoElectronico) {
        this.tipoId = tipoId;
        this.nroId = nroId;
        this.nombre = nombre;
        this.apellido = apellido;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.noCelular = noCelular;
        this.correoElectronico = correoElectronico;
    }

    public String getTipoId() {
        return tipoId;
    }

    public void setTipoId(String tipoId) {
        this.tipoId = tipoId;
    }

    public String getNroId() {
        return nroId;
    }

    public void setNroId(String nroId) {
        this.nroId = nroId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getNoCelular() {
        return noCelular;
    }

    public void setNoCelular(String noCelular) {
        this.noCelular = noCelular;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }
}
