/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modeloNegocio;

import java.util.ArrayList;
import java.util.List;
import modeloVista.EstadoCuentaSubject;
import modeloVista.IModeloVista;
import modeloVista.ModeloVistaFacade;

/**
 * Clase que implementa los métodos de la interfaz IModeloNegocio
 *
 * @author norma
 */
public class ModeloNegocioImp implements IModeloNegocio {

    private static ModeloNegocioImp modeloNegocioImp;
    private Cuenta cuenta;
    private IModeloVista vista = ModeloVistaFacade.getInstance();

    /**
     * Obtiene la instancia de la ModeloNegocioImp.
     *
     * @return instancia
     */
    public static ModeloNegocioImp getInstance() {
        if (modeloNegocioImp == null) {
            modeloNegocioImp = new ModeloNegocioImp();
        }
        return modeloNegocioImp;
    }

    /**
     * Constructor vacío.
     */
    public ModeloNegocioImp() {
    }

    /**
     * Constructor que inicializa el cuenta.
     *
     * @param cuenta cuenta del cliente.
     */
    public ModeloNegocioImp(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    /**
     * Obtiene la cuenta del cliente.
     *
     * @return
     */
    public Cuenta getCuenta() {
        return cuenta;
    }

    /**
     * Asigna la cuenta del cliente.
     *
     * @param cuenta cuenta nueva.
     */
    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    /**
     * Método para actualizar el estado de la cuenta del cliente. Actualiza el
     * monto seleccionado, comisión y el monto final total del retiro. Utiliza
     * un procentaje de comisión de 0.02.
     *
     * @param monto monto seleccionado.
     */
    @Override
    public void seleccionarMonto(double monto) {
        double porcentajeComision = 0.02;
        vista.seleccionarMonto(monto, porcentajeComision);
    }

    /**
     * Procesa el retiro restando el monto final al saldo actual del cliente.
     * Verifica que si se puede realizar el retiro.
     *
     * @param cuenta cuenta del cliente
     * @param estado estado de la cuenta del cliente
     * @return recibo del retiro
     */
    @Override
    public Recibo confirmarRetiro(Cuenta cuenta, EstadoCuentaSubject estado) {
        if (cuenta.getSaldoActual() >= estado.getMontoFinal()) {
            cuenta.setSaldoActual(cuenta.getSaldoActual() - estado.getMontoFinal());
            vista.confirmarRetiro();
            return new Recibo(cuenta.getNumeroCuenta(), cuenta.getNombreCliente(), estado.getMontoSeleccionado(), estado.getComision());
        } else {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
    }

    /**
     * Obtiene los montos disponibles para retirar en relación al saldo actual
     * del cliente.
     *
     * @param cuenta cuenta del cliente
     * @return lista con todos los montos disponibles en múltiplos de 200
     */
    @Override
    public List<Double> obtenerMontosDisponibles(Cuenta cuenta) {
        this.cuenta = cuenta;
        List<Double> montos = new ArrayList<>();
        for (double m = 200; m <= cuenta.getSaldoActual(); m += 200) {
            montos.add(m);
        }
        return montos;
    }
}
