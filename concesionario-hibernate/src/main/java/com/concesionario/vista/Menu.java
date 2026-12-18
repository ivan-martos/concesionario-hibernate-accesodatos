package com.concesionario.vista;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import com.concesionario.dao.ConcesionarioDAO;
import com.concesionario.dao.ConcesionarioDAOFactory;
import com.concesionario.dao.Modo;
import com.concesionario.modelo.Cliente;
import com.concesionario.modelo.Coche;

/**
 * Clase de la capa de vista de la aplicación. Muestra los menús mediante
 * cuadros de diálogo de Swing ({@link JOptionPane}), pide los datos al usuario
 * y delega todas las operaciones en un {@link ConcesionarioDAO}, sin saber si
 * los datos se guardan en memoria, en SQLite o en MariaDB.
 *
 * @author Iván
 * @version 2.0
 */
public class Menu {
        /**
     * Arranca la aplicación. Muestra el menú de conexión, obtiene el DAO del
     * {@link Modo} elegido a través de {@link ConcesionarioDAOFactory} y abre el
     * menú de gestión. Se repite hasta que el usuario sale.
     */

    // metodo para iniciar
    public void iniciar() {
        Modo modo;
        do {
            modo = menuConexion();
            if (modo != null) {
                try {
                    ConcesionarioDAO dao = ConcesionarioDAOFactory.getConcesionarioDAO(modo);
                    menuGestion(dao, modo);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error al conectar: " + e.getMessage());
                }
            }
        } while (modo != null);
    }


        /**
     * Muestra el menú de tipo de conexión (MOCK, SQLITE o MARIA-DB).
     *
     * @return El {@link Modo} elegido, o {@code null} si el usuario cancela o sale.
     */
    // menu 1 conexiones a las distintas bases de datos
    private Modo menuConexion() {
        Modo modo = null;
        int opcion = -1;

        do {
            String entrada = JOptionPane.showInputDialog(
                    "***********************************\n"
                            + " MENÚ TIPO DE CONEXIÓN \n "
                            + "***********************************\n"
                            + "1. MOCK \n"
                            + "2. SQLITE \n"
                            + "3. MARIA-DB \n"
                            + "************************************\n"
                            + "0. Salir\n"
                            + "************************************");

            if (entrada == null) {
                return null;
            }

            try {
                opcion = Integer.parseInt(entrada);

                switch (opcion) {
                    case 1 -> modo = Modo.MOCK;
                    case 2 -> modo = Modo.SQLITE;
                    case 3 -> modo = Modo.MARIADB;
                    case 0 -> modo = null;
                    default -> JOptionPane.showMessageDialog(null, "Opción no válida.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Introduce un número válido.");
            }

        } while (modo == null && opcion != 0);

        return modo;
    }
    /**
     * Muestra el menú de gestión y ejecuta la operación elegida sobre el DAO.
     *
     * @param dao  Implementación de {@link ConcesionarioDAO} con la que se trabaja.
     * @param modo Modo de persistencia elegido, que se muestra en el título del menú.
     */

    // menu 2 interactuar con la base de datos (creacion, eliminacion de tablas,
    // inser, selec etc)
    private void menuGestion(ConcesionarioDAO dao, Modo modo) {
        int opcion = -1;

        do {
            String entrada = JOptionPane.showInputDialog(
                     "-------------------------------------------------\n"
                            + "--- MENÚ BASE DE DATOS TIPO ---> " + modo + "\n"
                            + "-------------------------------------------------\n"
                            + " 1. Crear tabla\n"
                            + " 2. Insertar registro\n"
                            + " 3. Actualizar registro\n"
                            + " 4. Listar todos\n"
                            + " 5. Consultar por valor\n"
                            + " 6. Borrar registro\n"
                            + " 7. Eliminar Tabla\n"
                            + "-------------------------------------------------\n"
                            + "0. Volver\n"
                            + "-------------------------------------------------"
                        );

            if (entrada == null) {
                return;
            }

            try {
                opcion = Integer.parseInt(entrada);

                switch (opcion) {
                    case 1 -> crearTabla(dao);
                    case 2 -> insertarRegistro(dao);
                    case 3 -> actualizarRegistro(dao);
                    case 4 -> listarRegistros(dao);
                    case 5 -> consultarPorValor(dao);
                    case 6 -> borrarRegistro(dao);
                    case 7 -> eliminarTablas(dao);
                    case 0 -> {
                    }
                    default -> JOptionPane.showMessageDialog(null, "Opción no válida.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Introduce un número válido.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

   
  // menu para seleccionar tabla (Coche clientes)
    private int elegirTabla() {
        while (true) {
            String entrada = JOptionPane.showInputDialog(
                    "SELECCIONA TABLA\n"
                            + "1. Coches\n"
                            + "2. Clientes\n"
                            + "0. Cancelar");

            if (entrada == null) {
                return 0;
            }

            try {
                int opcion = Integer.parseInt(entrada.trim());
                if (opcion >= 0 && opcion <= 2) {
                    return opcion;
                }
                JOptionPane.showMessageDialog(null, "Elige 1, 2 o 0.");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Introduce un número válido.");
            }
        }
    }

    // metodos internos para interactuar con la base de datos desde el menuGestion
    private void crearTabla(ConcesionarioDAO dao) throws Exception {
        int tabla = elegirTabla();
        switch (tabla) {
            case 1 -> {
                dao.crearTablaCoches();
                JOptionPane.showMessageDialog(null, "Tabla coches creada.");
            }
            case 2 -> {
                dao.crearTablaClientes();
                JOptionPane.showMessageDialog(null, "Tabla clientes creada.");
            }
            case 0 -> {
            }
            default -> JOptionPane.showMessageDialog(null, "Tabla no válida.");
        }
    }

    private void eliminarTablas(ConcesionarioDAO dao) throws Exception {
        int tabla = elegirTabla();
        switch (tabla) {
            case 1 -> {
                dao.eliminarTablaCoches();
                JOptionPane.showMessageDialog(null, "Tabla coches eliminada.");
            }
            case 2 -> {
                dao.eliminarTablaClientes();
                JOptionPane.showMessageDialog(null, "Tabla clientes eliminada.");
            }
            case 0 -> {
            }
            default -> JOptionPane.showMessageDialog(null, "Tabla no válida.");
        }
    }

    private void insertarRegistro(ConcesionarioDAO dao) throws Exception {
        int tabla = elegirTabla();
        switch (tabla) {
            case 1 -> {
                Coche coche = pedirDatosCoche(false);//en metodos de autoincremento de codigo no pide codigo
                int filas = dao.insertarCoche(coche);
                JOptionPane.showMessageDialog(null, "Coches insertados " + filas);
            }
            case 2 -> {
                Cliente cliente = pedirDatosCliente(false); //en metodos de autoincremento de codigo no pide codigo
                int filas = dao.insertarCliente(cliente);
                JOptionPane.showMessageDialog(null, "Clientes insertados " + filas);
            }
            case 0 -> {

            }
            default -> JOptionPane.showMessageDialog(null, "Tabla no válida.");
        }
    }

    private void actualizarRegistro(ConcesionarioDAO dao) throws Exception {
        int tabla = elegirTabla(); // elegimos tabla coches, clientes...
        switch (tabla) {//evaluamos tabla
            case 1 -> { //si es 1
                Coche coche = pedirDatosCoche(true); //llamamos al metodo pedir datos
                int filas = dao.actualizarCoche(coche); // creamos una variable y guardamos las filas afectadas
                JOptionPane.showMessageDialog(null, "coches actulizados " + filas); //informamos de las filas que hemos actualizado
            }
            case 2 -> {
                Cliente cliente = pedirDatosCliente(true);
                int filas = dao.actualizarClciente(cliente);
                JOptionPane.showMessageDialog(null, "Clientes actulizado " + filas);
            }
            case 0 -> {                
            }
            default -> JOptionPane.showMessageDialog(null, "tabla no valida");
        }
    }

    private void listarRegistros(ConcesionarioDAO dao) throws Exception {
        int tabla = elegirTabla();//elegimos la tabla
        switch (tabla) { //evaluamos tabla en el switch por si eligen listar coche o clientes
            case 1 -> { 
                List<Coche> coches = dao.listaCoches(); //usamos la lista de coches de dao
                if(coches.isEmpty()){ //si la lista esta vacia y no hay clientes lo avisamos al usuarioo
                    JOptionPane.showMessageDialog(null, "No hay cohces registrados");
                }else{
                    String texto =  "--- Listado coches ---\n"; 
                    for (Coche coche : coches) { //recorremos la lista
                        texto += coche.toString() + "\n"; //concatenamos cada registro y hacemos un salto de linea
                    }
                    JOptionPane.showMessageDialog(null, texto); //sacmos todo el listado
                }
            }
           case 2 -> {
                List<Cliente> clientes = dao.listaClientes();
                if (clientes.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "No hay clientes registrados");
                } else {
                    String texto = "--- Listado clientes ---\n";
                    for (Cliente cliente : clientes) {
                        texto += cliente.toString() + "\n";
                    }
                    JOptionPane.showMessageDialog(null, texto);
                }
            }
            case 0 ->{ // si el usuario pulsa cero queda null

            }
            default -> JOptionPane.showMessageDialog(null, "Tabla no encontrada"); // si nno se encuentra la tabla avisamos al usuario
        }
    }

    private void consultarPorValor(ConcesionarioDAO dao) throws Exception {
        int tabla = elegirTabla();

        switch (tabla) {
            case 1 ->{
                String marca = JOptionPane.showInputDialog("Marca del coche a buscar");
                if(marca != null){
                    List<Coche> coches = dao.listarCochesPorMarca(marca);
                    if(coches.isEmpty()){
                        JOptionPane.showMessageDialog(null, "No se encontraron coches de la marca " + marca);
                    }else{
                        String texto = "--- COCHES DE LA MARCA " + marca.toUpperCase() + " ---\n";
                        for (Coche coche : coches) {
                            texto += coche.toString() + "\n";
                        }
                        JOptionPane.showMessageDialog(null, texto);
                    }
                }
            }
            case 2 ->{
                String dni = JOptionPane.showInputDialog("DNI del cliente a buscar");
                if(dni != null){
                    Cliente cliente = dao.buscarClientePorDni(dni);
                    if(cliente == null){
                        JOptionPane.showMessageDialog(null, "No se ha encontrado el cliente  con DNI: " + dni);
                    }else{
                        JOptionPane.showMessageDialog(null, cliente.toString());
                    }
                }
            }
            case 0 ->{                
            }
            default -> JOptionPane.showMessageDialog(null, "Tabla no encontrada");
        }
    }


    //borrrar  registro
private void borrarRegistro(ConcesionarioDAO dao) throws Exception {
        int tabla = elegirTabla();
        switch (tabla) {
            case 1 -> {
                int codigo = pedirEntero("Código del coche a borrar:", 1, Integer.MAX_VALUE);
                Coche coche = new Coche(codigo, "", "", "", "", 0f, 0, 0, "");
                int filas = dao.borrarCoche(coche);
                JOptionPane.showMessageDialog(null, "Coches borrados: " + filas);
            }
            case 2 -> {
                int codigo = pedirEntero("Código del cliente a borrar:", 1, Integer.MAX_VALUE);
                Cliente cliente = new Cliente(codigo, "", "", "", "", "");
                int filas = dao.borrarCliente(cliente);
                JOptionPane.showMessageDialog(null, "Clientes borrados: " + filas);
            }
            case 0 -> {
            }
            default -> JOptionPane.showMessageDialog(null, "Registro no encontrado");
        }
    }

    //pedir datos coche, cliente
   private Coche pedirDatosCoche(boolean pedirCodigo) {
        int codigo = 0;
        if (pedirCodigo) {
            codigo = pedirEntero("Código del coche:", 1, Integer.MAX_VALUE);
        }
        String bastidor = JOptionPane.showInputDialog("Bastidor:");
        String marca = JOptionPane.showInputDialog("Marca:");
        String modelo = JOptionPane.showInputDialog("Modelo:");
        String matricula = JOptionPane.showInputDialog("Matrícula:");
        float precio = pedirFloat("Precio:", 0f);
        int anio = pedirEntero("Año (1900 - 2026):", 1900, 2026);
        int km = pedirEntero("Kilómetros:", 0, Integer.MAX_VALUE);
        String combustible = JOptionPane.showInputDialog("Combustible:");

        return new Coche(codigo, bastidor, marca, modelo, matricula, precio, anio, km, combustible);
    }

    private Cliente pedirDatosCliente(boolean pedirCodigo) {
        int codigo = 0;
        if (pedirCodigo) {
            codigo = pedirEntero("Código del cliente:", 1, Integer.MAX_VALUE);
        }
        String dni = JOptionPane.showInputDialog("DNI:");
        String nombre = JOptionPane.showInputDialog("Nombre:");
        String apellido = JOptionPane.showInputDialog("Apellido:");
        String telefono = JOptionPane.showInputDialog("Teléfono:");
        String email = JOptionPane.showInputDialog("Email:");

        if (pedirCodigo) {
            return new Cliente(codigo, dni, nombre, apellido, telefono, email);
        }
        return new Cliente(dni, nombre, apellido, telefono, email);
    }
        /**
     * Métodos de validación de datos numéricos ({@code pedirEntero} para enteros y
     * {@code pedirFloat} para decimales). Repiten la pregunta hasta que el usuario
     * introduce un valor válido dentro del rango permitido.
     *
     * @throws IllegalArgumentException Si el usuario cancela el cuadro de diálogo.
     */

    //metodos de validacion para int y para float(precio)
    private int pedirEntero(String mensaje, int min, int max) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(mensaje);
            if (entrada == null) {
                throw new IllegalArgumentException("Operación cancelada.");
            }
            try {
                int valor = Integer.parseInt(entrada.trim());
                if (valor >= min && valor <= max) {
                    return valor;
                }
                JOptionPane.showMessageDialog(null, "Introduce un número entre " + min + " y " + max + ".");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Introduce un número entero válido.");
            }
        }
    }
        // Igual que pedirEntero, pero con decimales (acepta coma o punto)
    private float pedirFloat(String mensaje, float min) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(mensaje);
            if (entrada == null) {
                throw new IllegalArgumentException("Operación cancelada.");
            }
            try {
                float valor = Float.parseFloat(entrada.trim().replace(",", "."));
                if (valor >= min) {
                    return valor;
                }
                JOptionPane.showMessageDialog(null, "El valor debe ser mayor o igual a " + min + ".");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Introduce un número decimal válido.");
            }
        }
    }

}