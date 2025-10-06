/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modeloNegocio;

/**
 * Clase que representa el recibo de un retiro.
 *
 * @author norma
 */
public class Recibo {

    private Cuenta cuenta;
    private String nombreCliente;
    private double montoRetirado;
    private double comision;

    /**
     * Constructor vacío.
     */
    public Recibo() {
    }

    /**
     * Constructor que inicializa todos los atributos de la clase.
     *
     * @param numeroCuenta número de cuenta del cliente. Deja visible solamente
     * los últimos cuatro dígitos
     * @param nombreCliente nombre del cliente
     * @param montoRetirado monto retirado
     * @param comision comisión aplicada
     */
    public Recibo(String numeroCuenta, String nombreCliente, double montoRetirado, double comision) {
        this.cuenta = new Cuenta();
        if (numeroCuenta.length() >= 4) {
            this.cuenta.setNumeroCuenta(numeroCuenta.substring(numeroCuenta.length() - 4));
        } else {
            this.cuenta.setNumeroCuenta(numeroCuenta);
        }
        this.nombreCliente = nombreCliente;
        this.montoRetirado = montoRetirado;
        this.comision = comision;
    }

    /**
     * Obtiene la cuenta.
     *
     * @return cuenta
     */
    public Cuenta getCuenta() {
        return cuenta;
    }

    /**
     * Asigna la cuenta.
     *
     * @param cuenta cuenta nueva
     */
    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    /**
     * Obtiene el nombre del cliente de la cuenta.
     *
     * @return nombre del cliente de la cuenta
     */
    public String getNombreCliente() {
        return nombreCliente;
    }

    /**
     * Asigna el nombre del cliente de la cuenta.
     *
     * @param nombreCliente nombre del cliente nuevo.
     */
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    /**
     * Obtiene el monto que se retirará.
     *
     * @return monto que se retirará
     */
    public double getMontoRetirado() {
        return montoRetirado;
    }

    /**
     * Asigna el monto que se retirará.
     *
     * @param montoRetirado monto que se retirará nuevo
     */
    public void setMontoRetirado(double montoRetirado) {
        this.montoRetirado = montoRetirado;
    }

    /**
     * Obtiene la comisión del retiro.
     *
     * @return comisión del retiro
     */
    public double getComision() {
        return comision;
    }

    /**
     * Asigna la comisión del retiro.
     *
     * @param comision comisión nueva
     */
    public void setComision(double comision) {
        this.comision = comision;
    }
}
