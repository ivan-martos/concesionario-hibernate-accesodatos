package com.concesionario.modelo;

/**
 * Representa un cliente dentro del sistema del concesionario.
 * Almacena sus datos personales, de identificación y de contacto.
 *
 * @author Iván
 * @version 2.0
 */
public class Cliente {

    private int codigo;
    private String dni;
    private String nombre;
    private String apellido;
    private String telefono;
    private String email;

    /**
     * Crea una instancia vacía de un cliente, sin ningún dato asignado.
     */
    public Cliente() {
    }

    /**
     * Crea una nueva instancia de un cliente sin código, para las inserciones
     * en las que el código lo genera la base de datos (AUTOINCREMENT).
     *
     * @param dni Documento Nacional de Identidad del cliente (ej. "12345678A").
     * @param nombre Nombre de pila del cliente (ej. "Ana").
     * @param apellido Apellido del cliente (ej. "García").
     * @param telefono Teléfono de contacto del cliente (ej. "600111222").
     * @param email Correo electrónico del cliente (ej. "ana@email.com").
     */
    public Cliente(String dni, String nombre, String apellido, String telefono, String email) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
    }

    /**
     * Crea una nueva instancia de un cliente con todos sus datos, incluido el código.
     * Se usa al leer registros con un SELECT y al actualizar o borrar.
     *
     * @param codigo Identificador único del cliente en la base de datos.
     * @param dni Documento Nacional de Identidad del cliente (ej. "12345678A").
     * @param nombre Nombre de pila del cliente (ej. "Ana").
     * @param apellido Apellido del cliente (ej. "García").
     * @param telefono Teléfono de contacto del cliente (ej. "600111222").
     * @param email Correo electrónico del cliente (ej. "ana@email.com").
     */
    public Cliente(int codigo, String dni, String nombre, String apellido, String telefono, String email) {
        this.codigo = codigo;
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
    }

    // Getters y setters de los atributos del cliente
    public int getCodigo() {
        return codigo;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override // metodo tostring para cuando listemos nos salga esto y no la referencia en memoria
    public String toString() {
        return String.format("[%d] %s %s (DNI: %s) - Tel: %s | %s",
                codigo, nombre, apellido, dni, telefono, email);
    }
}