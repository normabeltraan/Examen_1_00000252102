/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modeloVista;

import java.util.List;
import modeloNegocio.Cuenta;
import modeloNegocio.Recibo;

/**
 * Interfaz que define el contrato para la comunicación entre el modelo de la
 * vista y el control.
 * @author norma
 */
public interface IModeloControl {

    /**
     * Obtiene los montos disponibles para retirar en relación al saldo actual
     * del cliente.
     * @param cuenta cuenta del cliente
     * @return lista con todos los montos disponibles en  múltiplos de 200
     */
    public List<Double> obtenerMontosDisponibles(Cuenta cuenta);

    /**
     * Método para actualizar el estado de la cuenta del cliente. Actualiza el
     * monto seleccionado, comisión y el monto final total del retiro.
     *
     * @param monto monto seleccionado.
     */
    public void seleccionarMonto(double monto);

     /**
     * Procesa el retiro restando el monto final al saldo actual del cliente.
     * Verifica que si se puede realizar el retiro.
     * @param cuenta cuenta del cliente 
     * @param estado estado de la cuenta del cliente
     * @return recibo del retiro
     */
    public Recibo confirmarRetiro(Cuenta cuenta, EstadoCuentaSubject estado);

}
