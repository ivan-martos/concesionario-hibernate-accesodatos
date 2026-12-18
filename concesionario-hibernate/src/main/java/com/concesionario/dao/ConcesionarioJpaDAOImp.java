package com.concesionario.dao;

import java.sql.SQLException;
import java.util.List;

import com.concesionario.modelo.Cliente;
import com.concesionario.modelo.Coche;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * ConcesionarioJpaDAOImp
 */
public class ConcesionarioJpaDAOImp implements ConcesionarioDAO {

    // Declara la fábrica de gestores de entidades
    private final EntityManagerFactory emf;

    // constructor inicia creando la unidad de persistencia
    public ConcesionarioJpaDAOImp() {
        this.emf = Persistence.createEntityManagerFactory("miUnidadPersistencia");
    }

    @Override
    public int insertarCoche(Coche c) throws SQLException {
        // Inciamos la transacion (EntityManager)
        try (EntityManager em = emf.createEntityManager()) {
            try {
                // Iniciamos la transacción, es obligatoria para escritura
                em.getTransaction().begin();
                // registramos el objeto coche(c) ejecuta insert automático
                em.persist(c);
                // confirmamos y aplicamos la transación en la base de datos
                em.getTransaction().commit();
                // Retornamos la clave primaria autogeneradad(@Id/ AUTO_INCREMENT)
                return c.getCodigo();
            } catch (Exception e) {
                // Si algo falla, deshacemos los cambios pendientes
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw e;
            }
        } catch (Exception e) {
            throw new SQLException("Error al insertar el coche mediante JPA", e);
        }
    }

    @Override
    public int actualizarCoche(Coche c) throws SQLException {
        try (EntityManager em = emf.createEntityManager()) {
            try {
                em.getTransaction().begin();
                em.merge(c); // actuliza los datos en la BD usando el @Id
                em.getTransaction().commit(); // confirmamos transacción
                return c.getCodigo();
            } catch (Exception e) {
                // si falla, deshacemos los cambios
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw e;
            }
        } catch (Exception e) {
            throw new SQLException("Error al actualizar el coche mediante JPA", e);
        }
    }

    @Override
    public int borrarCoche(Coche c) throws SQLException {
        try (EntityManager em = emf.createEntityManager()) { // creamos la transación
            try {
                em.getTransaction().begin();// iniciamos la transacion
                Coche buscado = em.find(Coche.class, c.getCodigo());// buscamos en coche por la id(clave primaria)
                if (buscado != null) { // si existe coincide el id con el de la base de datos
                    em.remove(buscado); // ejecuta elk delete
                    return 1; // devuelve 1 por que se elimino 1 fila
                }
                em.getTransaction().commit(); // hacemos commit para que se cierre la transacción aunque no hayamos
                                              // borrado
                return 0; // devuelve 0 si el coche no existe en la bd

            } catch (Exception e) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw e;
            }

        } catch (Exception e) {
            throw new SQLException("Error al borrar el coche ", e);
        }
    }

    @Override
    public List<Coche> listaCoches() throws SQLException {
        // Abrimos la transacción
        try (EntityManager em = emf.createEntityManager()) {
            // no necesitamos para Select abrir con begin.
            // creamos la consulta jpQL sobre tabla(entidad)
            // getResultList()ejecuta la busqueda y devuelve la lista de objetos coche
            return em.createQuery("SELECT c FROM coche C", Coche.class).getResultList();
        } catch (Exception e) {
            throw new SQLException("Error al obtener la lista de coches mediante JPA", e);
        }
    }

    @Override
    public List<Coche> listarCochesPorMarca(String marca) throws SQLException {
        try (EntityManager em = emf.createEntityManager()) {

            // creamos la consulta ahora filtrando por marca y la devvolvemos directamente
            return em.createQuery("SELECT c FROM coche C WHERE c.marca = :marca", Coche.class)
                    .setParameter("marca", marca) // asignamos el valor al parámetro
                    .getResultList();
        } catch (Exception e) {
            throw new SQLException("Error al buscar los coches por marca mediante jpa");
        }
    }

    @Override
    public int insertarCliente(Cliente cl) throws SQLException {
        try (EntityManager em = emf.createEntityManager()) {
            try {
                em.getTransaction().begin();
                em.persist(cl);
                em.getTransaction().commit();
                return cl.getCodigo();
            } catch (Exception e) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw e;
            }

        } catch (Exception e) {
            throw new SQLException("Error al insertar el cliente", e);

        }

    }

    @Override
    public int actualizarClciente(Cliente cl) throws SQLException {
        try (EntityManager em = emf.createEntityManager()) {
            try {
                em.getTransaction().begin();
                em.merge(cl);
                em.getTransaction().commit();
                return cl.getCodigo();
            } catch (Exception e) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw e;
            }
        } catch (Exception e) {
            throw new SQLException("Error al actualizar el cliente", e);
        }
    }

    @Override
    public int borrarCliente(Cliente cl) throws SQLException {
        try (EntityManager em = emf.createEntityManager()) {
            try {
                em.getTransaction().begin();
                Cliente buscado = em.find(Cliente.class, cl.getCodigo());
                if (buscado != null) {
                    em.remove(buscado);
                    em.getTransaction().commit();
                    return 1;
                }
                em.getTransaction().commit();
                return 0;
            } catch (Exception e) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw e;
            }
        } catch (Exception e) {
            throw new SQLException("Error al borrar cliente", e);
        }
    }

    @Override
    public List<Cliente> listaClientes() throws SQLException {
        try (EntityManager em = emf.createEntityManager()) {

            return em.createQuery("SELECT cl FROM Cliente cl", Cliente.class).getResultList();
        } catch (Exception e) {
            throw new SQLException("Error al obtener la lista de clientes", e);
        }
    }

    @Override
    public Cliente buscarClientePorDni(String dni) throws SQLException {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT cl FROM Cliente cl WHERE cl.dni = :dni", Cliente.class)
                    .setParameter("dni", dni)
                    .getResultList()
                    .stream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            throw new SQLException("Error al consultar a la base de datos", e);
        }
    }

}
