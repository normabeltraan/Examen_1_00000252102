/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modeloNegocio;

/**
 * Clase que representa la cuenta de un cliente.
 *
 * @author norma
 */
public class Cuenta {

    private String numeroCuenta;
    private double saldoActual;
    private String nombreCliente;

    /**
     * Contructor vacío.
     */
    public Cuenta() {
    }

    /**
     * Constructor que inicializa todos los atributos de la clase.
     *
     * @param numeroCuenta número de la cuenta
     * @param saldoActual saldo actual de la cuenta
     * @param nombreCliente nombre del cliente
     */
    public Cuenta(String numeroCuenta, double saldoActual, String nombreCliente) {
        this.numeroCuenta = numeroCuenta;
        this.saldoActual = saldoActual;
        this.nombreCliente = nombreCliente;
    }

    /**
     * Obtiene el número de la cuenta.
     *
     * @return número de la cuenta
     */
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    /**
     * Obtiene el saldo actual de la cuenta.
     *
     * @return saldo actual de la cuenta
     */
    public double getSaldoActual() {
        return saldoActual;
    }

    /**
     * Obtiene el nombre del cliente.
     *
     * @return nombre del cliente
     */
    public String getNombreCliente() {
        return nombreCliente;
    }

    /**
     * Asigna el número de la cuenta.
     *
     * @param numeroCuenta nuevo número de la cuenta
     */
    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    /**
     * Asigna el saldo actual de la cuenta.
     *
     * @param saldoActual nuevo saldo actual de la cuenta
     */
    public void setSaldoActual(double saldoActual) {
        this.saldoActual = saldoActual;
    }

    /**
     * Asigna el nombre del cliente.
     *
     * @param nombreCliente nuevo nombre del cliente
     */
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

}
