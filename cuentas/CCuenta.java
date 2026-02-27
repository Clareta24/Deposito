package cuentas;

/**
 * Clase que representa una cuenta bancaria. Permite realizar operaciones
 * básicas como ingresar y retirar dinero, así como consultar el estado del
 * saldo.
 */
public class CCuenta {

    /**
     * Nombre del titular de la cuenta
     */
    private String nombre;

    /**
     * Número de cuenta
     */
    private String cuenta;

    /**
     * Saldo actual de la cuenta
     */
    private double saldo;

    /**
     * Tipo de interés (no se utiliza en este ejemplo)
     */
    private double tipoInteres;

    /**
     * Constructor por defecto.
     */
    public CCuenta() {
    }

    /**
     * Constructor que inicializa la cuenta con los datos proporcionados.
     *
     * @param nom Nombre del titular
     * @param cue Número de cuenta
     * @param sal Saldo inicial
     * @param tipo Tipo de interés
     */
    public CCuenta(String nom, String cue, double sal, double tipo) {
        this.nombre = nom;
        this.cuenta = cue;
        this.saldo = sal;
        this.tipoInteres = tipo;
    }

    /**
     * Devuelve el saldo actual de la cuenta.
     *
     * @return Saldo actual
     */
    public double estado() {
        return saldo;
    }

    /**
     * Permite ingresar una cantidad en la cuenta.
     *
     * @param cantidad Cantidad a ingresar (debe ser mayor que 0)
     * @throws Exception Si la cantidad es negativa
     */
    public void ingresar(double cantidad) throws Exception {
        if (cantidad < 0) {
            throw new Exception("No se puede ingresar una cantidad negativa");
        }
        saldo += cantidad;
    }

    /**
     * Permite retirar una cantidad de la cuenta.
     *
     * @param cantidad Cantidad a retirar (debe ser mayor que 0 y menor o igual
     * al saldo)
     * @throws Exception Si la cantidad es negativa o no hay suficiente saldo
     */
    public void retirar(double cantidad) throws Exception {
        if (cantidad <= 0) {
            throw new Exception("No se puede retirar una cantidad negativa");
        }
        if (saldo < cantidad) {
            throw new Exception("No hay suficiente saldo");
        }
        saldo -= cantidad;
    }

    // ----- GETTERS -----
    public String getNombre() {
        return nombre;
    }

    public String getCuenta() {
        return cuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getTipoInteres() {
        return tipoInteres;
    }

    // ----- SETTERS -----
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setTipoInteres(double tipoInteres) {
        this.tipoInteres = tipoInteres;
    }
}
