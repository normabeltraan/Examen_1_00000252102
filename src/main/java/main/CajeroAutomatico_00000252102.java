/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package main;

import modeloNegocio.Cuenta;
import modeloVista.IModeloVista;
import modeloVista.ModeloVistaFacade;

/**
 * Clase que se encarga de configurar el modelo del sistema y todo lo necesario
 * para arrancar el programa.
 *
 * @author norma
 */
public class CajeroAutomatico_00000252102 {

    public static void main(String[] args) {
        IModeloVista modeloVista = ModeloVistaFacade.getInstance();

        String nombre = javax.swing.JOptionPane.showInputDialog("Ingrese su nombre:");
        Cuenta cuenta = new Cuenta("11252102", 2000.00, nombre);

        modeloVista.agregarCuenta(cuenta);

        modeloVista.iniciarPantalla();

    }
}
