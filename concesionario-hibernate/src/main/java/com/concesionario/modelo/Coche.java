package com.concesionario.modelo;
import jakarta.persistence.*;

/**
 * Representa un vehículo dentro del sistema del concesionario.
 * Almacena la información básica de identificación y tasación de un coche.
 * 
 * @author Iván
 * @version 3.0
 */
@Entity
@Table(name = "coche") // especifica el nombre de la tabla en la base de datos
public class Coche {

    // Longitudes fijas (en caracteres) de los campos de texto del fichero .dat
    public static final int LONG_BASTIDOR = 17;
    public static final int LONG_MARCA = 10;
    public static final int LONG_MODELO = 15;
    public static final int LONG_MATRICULA = 7;
    public static final int LONG_COMBUSTIBLE = 10;

    // Tamaño en bytes de un registro: cada char ocupa 2 bytes, int y float 4
    // codigo 4 + bastidor 34 + marca 20 + modelo 30 + matricula 14 + precio 4 + anio 4 + km 4 + combustible 20
    public static final int TAM_REGISTRO = 134;

    // Kilómetros a partir de los cuales un coche deja de ser seminuevo
    public static final int KM_SEMINUEVO = 50000;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private int codigo ;

    @Column(name = "bastidor", length = LONG_BASTIDOR)
    private String bastidor ;
    
    @Column(name = "marca", length = LONG_MARCA)
    private String marca ;

    @Column(name = "modelo", length= LONG_MODELO)
    private String modelo ; 

    @Column(name= "matricula", length = LONG_MATRICULA)
    private String matricula ;  

    @Column(name= "precio")
    private float precio ;
    
    @Column(name = "anio")
    private int anio ;

    @Column(name = "km")
    private int km ;

    @Column(name = "combustible", length = LONG_COMBUSTIBLE)
    private String combustible ;

    

    /**
     * Crea una nueva instancia de un coche con todos sus datos obligatorios.
     * 
     * @param codigo Identificador único del coche en la base de datos.
     * @param bastidor Número de bastidor , 17 caracteres. No se puede modificar una vez creado.
     * @param marca Marca del vehículo ("Toyota").
     * @param modelo Modelo del vehículo ("Corolla").
     * @param matricula Matrícula del vehículo, 7 caracteres sin espacios ni guiones (ej. "1234ABC").
     * @param precio Precio de venta del vehículo en euros (€).
     * @param anio Año de matriculación del vehículo (ej. 2018).
     * @param km Kilómetros recorridos por el vehículo .
     * @param combustible Tipo de combustible ("Gasolina", "Diesel", "Hibrido", "Electrico").
     */

    // constructor vacío requisito obligatorioo por JPA para instanciar 
    public Coche(){
        
    }
    
    public Coche(int codigo, String bastidor, String marca, String modelo, String matricula, float precio, int anio, int km, String combustible) {
        this.codigo = codigo;
        this.bastidor = bastidor;
        this.marca = marca;
        this.modelo = modelo;
        this.matricula = matricula;
        this.precio = precio;
        this.anio = anio;
        this.km = km;
        this.combustible = combustible;
    }

    // El código y el bastidor no tienen setter: identifican al coche y no se modifican
    public int getCodigo() {
        return codigo;
    }
    public String getBastidor() {
        return bastidor;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public String getMatricula() {
        return matricula;
    }
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    public float getPrecio() {
        return precio;
    }
    public void setPrecio(float precio) {
        this.precio = precio;
    }
    public int getAnio() {
        return anio;
    }
    public void setAnio(int anio) {
        this.anio = anio;
    }
    public int getKm() {
        return km;
    }
    public void setKm(int km) {
        this.km = km;
    }
    public String getCombustible() {
        return combustible;
    }
    public void setCombustible(String combustible) {
        this.combustible = combustible;
    }

    /**
     * Calcula el estado del coche según sus kilómetros. No se guarda en el fichero,
     * se obtiene cada vez que se necesita.
     * 
     * @return "Nuevo" si tiene 0 km, "Seminuevo" si tiene menos de KM_SEMINUEVO y "Usado" en otro caso.
     */
    public String getEstado() {
        if (km == 0) {
            return "Nuevo";
        } else if (km < KM_SEMINUEVO) {
            return "Seminuevo";
        } else {
            return "Usado";
        }
    }

    @Override // metodo tostring para cuando listemos nos salga esto y no la referencia en memoria
    public String toString() {
        return "Código: " + codigo
                + " | Bastidor: " + bastidor
                + " | " + marca + " " + modelo
                + " | Matrícula: " + matricula
                + " | Precio: " + precio + "€"
                + " | Año: " + anio
                + " | Km: " + km
                + " | Combustible: " + combustible;
    }


}