/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modeloVista;

import java.util.List;
import modeloNegocio.Cuenta;
import modeloNegocio.IModeloNegocio;
import modeloNegocio.ModeloNegocioImp;
import modeloNegocio.Recibo;

/**
 * Clase que implementa los métodos de la interfaz IModeloControl.
 * @author norma
 */
public class ModeloControlImp implements IModeloControl  {

    private IModeloNegocio negocio = ModeloNegocioImp.getInstance();
    
     /**
     * Obtiene los montos disponibles para retirar en relación al saldo actual
     * del cliente.
     * @param cuenta cuenta del cliente
     * @return lista con todos los montos disponibles en  múltiplos de 200
     */
    @Override
    public List<Double> obtenerMontosDisponibles(Cuenta cuenta) {
        return negocio.obtenerMontosDisponibles(cuenta);
    }

    /**
     * Método para actualizar el estado de la cuenta del cliente. Actualiza el
     * monto seleccionado, comisión y el monto final total del retiro.
     *
     * @param monto monto seleccionado.
     */
    @Override
    public void seleccionarMonto(double monto) {
        negocio.seleccionarMonto(monto);
    }

    /**
     * Procesa el retiro restando el monto final al saldo actual del cliente.
     * Verifica que si se puede realizar el retiro.
     * @param cuenta cuenta del cliente 
     * @param estado estado de la cuenta del cliente
     * @return recibo del retiro
     */
    @Override
    public Recibo confirmarRetiro(Cuenta cuenta, EstadoCuentaSubject estado) {
        return negocio.confirmarRetiro(cuenta, estado);
    }
    
    
}
