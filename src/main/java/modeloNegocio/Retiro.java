/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modeloNegocio;

/**
 * Representa el retiro de una cuenta.
 *
 * @author norma
 */
public class Retiro {

    private double montoSeleccionado;
    private double comision;
    private double montoFinal;

    /**
     * Constructor que inicializa el monto seleccionado para el retiro.
     *
     * @param montoSeleccionado monto seleccionado
     */
    public Retiro(double montoSeleccionado) {
        this.montoSeleccionado = montoSeleccionado;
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
     * @param montoSeleccionado monto seleccionado nuevo
     */
    public void setMontoSeleccionado(double montoSeleccionado) {
        this.montoSeleccionado = montoSeleccionado;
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

    /**
     * Obtiene el monto final que será retirado.
     *
     * @return monto final
     */
    public double getMontoFinal() {
        return montoFinal;
    }

    /**
     * Asigna el monto final que será retirado.
     *
     * @param montoFinal monto final nuevo
     */
    public void setMontoFinal(double montoFinal) {
        this.montoFinal = montoFinal;
    }

}
