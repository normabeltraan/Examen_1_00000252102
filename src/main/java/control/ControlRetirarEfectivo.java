/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import java.util.List;
import modeloNegocio.Cuenta;
import modeloNegocio.Recibo;
import modeloVista.EstadoCuentaSubject;
import modeloVista.IModeloControl;
import modeloVista.ModeloControlImp;

/**
 * Clase que representa el control. Interactua con la vista y el modelo de la
 * vista.
 *
 * @author norma
 */
public class ControlRetirarEfectivo {

    private static IModeloControl controlModelo = new ModeloControlImp();

    /**
     * Obtiene los montos disponibles para retirar en relación al saldo actual
     * del cliente.
     *
     * @param cuenta cuenta del cliente
     * @return lista con todos los montos disponibles en múltiplos de 200
     */
    public static List<Double> obtenerMontosDisponibles(Cuenta cuenta) {
        if (controlModelo != null) {
            return controlModelo.obtenerMontosDisponibles(cuenta);
        } else {
            throw new IllegalStateException("ControlModelo no inicializado");
        }
    }

    /**
     * Método para actualizar el estado de la cuenta del cliente. Actualiza el
     * monto seleccionado, comisión y el monto final total del retiro.
     *
     * @param monto monto seleccionado.
     */
    public static void seleccionarMonto(double monto) {
        if (controlModelo != null) {
            controlModelo.seleccionarMonto(monto);
        } else {
            throw new IllegalStateException("ControlModelo no inicializado");
        }
    }

    /**
     * Procesa el retiro restando el monto final al saldo actual del cliente.
     * Verifica que si se puede realizar el retiro.
     *
     * @param cuenta cuenta del cliente
     * @param estado estado de la cuenta del cliente
     * @return recibo del retiro
     */
    public static Recibo confirmarRetiro(Cuenta cuenta, EstadoCuentaSubject estado) {
        if (controlModelo != null) {
            return controlModelo.confirmarRetiro(cuenta, estado);
        } else {
            throw new IllegalStateException("ControlModelo no inicializado");
        }
    }
}
