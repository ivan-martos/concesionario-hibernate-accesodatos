package com.concesionario.dao;

/**
 * Factoría encargada de instanciar y devolver la implementación adecuada de
 * {@link ConcesionarioDAO} según el {@link Modo} de persistencia seleccionado.
 *
 * @author Iván
 * @version 3.0
 */

public class ConcesionarioDAOFactory {

    public static ConcesionarioDAO getConcesionarioDAO(Modo modo) throws Exception {
        return switch (modo) {
            case JPA, HIBERNATE -> new ConcesionarioJpaDAOImp();
            default -> throw new IllegalArgumentException("Modo no soportado: " + modo);
        };
    }
}
