package com.concesionario.dao;

import java.sql.SQLException;
import java.util.List;

import com.concesionario.modelo.Cliente;
import com.concesionario.modelo.Coche;

/**
 * Interfaz que define el contrato de operaciones de acceso a datos (DAO)
 * para la gestión de las entidades {@link Coche} y {@link Cliente} en el concesionario.
 *
 * @author Iván
 * @version 2.0
 */
public interface ConcesionarioDAO {

    // MÉTODOS DE COCHES   

    public int insertarCoche(Coche c) throws SQLException;

    public int actualizarCoche(Coche c) throws SQLException;

    public int borrarCoche(Coche c) throws SQLException;

    public List<Coche> listaCoches() throws SQLException;

    public List<Coche> listarCochesPorMarca(String marca) throws SQLException;
    


    // MÉTODOS DE CLIENTES  


    public int insertarCliente(Cliente cl) throws SQLException;

    public int actualizarClciente(Cliente cl) throws SQLException;

    public int borrarCliente(Cliente cl) throws SQLException;

    public List<Cliente> listaClientes() throws SQLException;

    public Cliente buscarClientePorDni(String dni) throws SQLException;

}