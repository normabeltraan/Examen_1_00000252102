/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modeloVista;

import modeloNegocio.Cuenta;

/**
 * Interfaz que define el contrato para la comunicación entre el modelo de la
 * vista y el modelo de negocio.
 * @author norma
 */
public interface IModeloVista {

    /**
     * Indica la actualización del estado de la cuenta del cliente. Actualiza el
     * monto seleccionado, comisión y el monto final total del retiro.
     * @param monto
     * @param porcentajeComision 
     */
    public void seleccionarMonto(double monto, double porcentajeComision);

    /**
     * Confirma el retiro correctamente hecho.
     */
    public void confirmarRetiro();

     /**
     * Inicializa el frame y lo configura.
     */
    public void iniciarPantalla();

    /**
     * Agrega una cuenta, la cual es la principal y con la
     * que se trabajará en la ejecución del programa.
     * @param cuenta cuenta
     */
    public void agregarCuenta(Cuenta cuenta);
}
