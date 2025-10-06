/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modeloVista;

/**
 * Clase que representa el estado de la cuenta del cliente implementado como
 * sujeto (Subject) dentro del patrón de diseño Observer.
 *
 * Permite notificar a sus observadores cada vez que se actualizan ciertos
 * atributos.
 *
 * @author norma
 */
public class EstadoCuentaSubject extends Subject {

    private String nombreCliente;
    private double saldoActual;
    private double montoSeleccionado;
    private double comision;
    private double montoFinal;

    /**
     * Constructor vacío.
     */
    public EstadoCuentaSubject() {
    }

    /**
     * Constructor que inicializá todos los atributos de la clase.
     *
     * @param nombreCliente nombre del cliente
     * @param saldoActual saldo actual de la cuenta
     * @param montoSeleccionado monto seleccionado para retirar
     * @param comision comisión por el retiro
     * @param montoFinal monto final por retirar
     */
    public EstadoCuentaSubject(String nombreCliente, double saldoActual, double montoSeleccionado, double comision, double montoFinal) {
        this.nombreCliente = nombreCliente;
        this.saldoActual = saldoActual;
        this.montoSeleccionado = montoSeleccionado;
        this.comision = comision;
        this.montoFinal = montoFinal;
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
     * Asigna el nombre del cliente.
     *
     * @param nombreCliente nombre del cliente nuevo
     */
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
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
     * Asigna el saldo actual de la cuenta.
     *
     * @param saldoActual nuevo saldo actual de la cuenta
     */
    public void setSaldoActual(double saldoActual) {
        this.saldoActual = saldoActual;
    }

    /**
     * Obtiene el monto seleccionado para el retiro.
     *
     * @return monto seleccionado
     */
    public double getMontoSeleccionado() {
        return montoSeleccionado;
    }

    /**
     * Asigna el monto seleccionado para el retiro.
     *
     * Después de establecer el nuevo monto seleccionado, notifica a todos los
     * observadores registrados.
     *
     * @param montoSeleccionado monto seleccionado nuevo
     */
    public void setMontoSeleccionado(double montoSeleccionado) {
        this.montoSeleccionado = montoSeleccionado;
        this.notifyAllObservers();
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
     * @param comision comisión nueva
     */
    public void setComision(double comision) {
        this.comision = comision;
    }

    /**
     * Obtiene el monto final que será retirado.
     * @return monto final
     */
    public double getMontoFinal() {
        return montoFinal;
    }

    /**
     * Asigna el monto final que será retirado.
     * @param montoFinal monto final nuevo
     */
    public void setMontoFinal(double montoFinal) {
        this.montoFinal = montoFinal;
    }

    /**
     * Actualiza los atributos que se tienen que editar en relación al monto 
     * seleccionado.
     * 
     * Después de hacer las actualizaciones, notifica a todos los
     * observadores registrados.
     * 
     * @param monto monto seleccionado
     * @param porcentajeComision comisión aplicada
     */
    public void seleccionarMonto(double monto, double porcentajeComision) {
        this.montoSeleccionado = monto;
        this.comision = monto * porcentajeComision;
        this.montoFinal = monto + comision;
        notifyAllObservers();
    }

    /**
     * Confirma el retiro correctamente hecho.
     * 
     * Notifica a todos los observadores registrados.
     */
    public void confirmarRetiro() {
        notifyAllObservers();
    }
}
