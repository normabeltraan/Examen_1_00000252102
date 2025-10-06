/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modeloVista;

import modeloNegocio.Cuenta;
import vista.IObserver;
import vista.ModelObserver;
import vista.PantallaMenuPrincipal;

/**
 * Clase que implementa la fachada entre el modelo de la vista y el modelo de
 * negocio.
 *
 * Asegura que no se interactúe directamente con las clases internas del modelo,
 * manteniendo una separación clara.
 *
 * Implementa el patrón Singleton para garantizar que solo exista una única
 * instancia en toda la aplicación.
 *
 * @author norma
 */
public class ModeloVistaFacade implements IModeloVista {

    private EstadoCuentaSubject estadoCuenta;

    private PantallaMenuPrincipal frameCajero;

    private IObserver observer = new ModelObserver();

    private static ModeloVistaFacade modeloVista;

    private Cuenta cuenta;

    /**
     * Constructor privado que inicializa el estado de la cuenta (subject).
     */
    private ModeloVistaFacade() {
        estadoCuenta = new EstadoCuentaSubject();
    }

    /**
     * Devuelve la instancia de la fachada. Si no existe, la crea al momento de
     * invocarse.
     *
     * @return instancia
     */
    public static ModeloVistaFacade getInstance() {
        if (modeloVista == null) {
            modeloVista = new ModeloVistaFacade();
        }
        return modeloVista;
    }

    /**
     * Obtiene la cuenta.
     *
     * @return cuenta
     */
    public Cuenta getCuenta() {
        return this.cuenta;
    }

    /**
     * Obtiene el estado de la cuenta.
     *
     * @return estado de la cuenta
     */
    public EstadoCuentaSubject getEstadoCuentaSubject() {
        return this.estadoCuenta;
    }

    /**
     * Inicializa el frame y lo configura.
     */
    @Override
    public void iniciarPantalla() {
        PantallaMenuPrincipal frame = PantallaMenuPrincipal.getInstance();
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frameCajero = frame;
    }

    /**
     * Indica la actualización del estado de la cuenta del cliente. Actualiza el
     * monto seleccionado, comisión y el monto final total del retiro.
     *
     * @param monto
     * @param porcentajeComision
     */
    @Override
    public void seleccionarMonto(double monto, double porcentajeComision) {
        if (estadoCuenta != null) {
            estadoCuenta.seleccionarMonto(monto, porcentajeComision);
        }
    }

    /**
     * Confirma el retiro correctamente hecho.
     */
    @Override
    public void confirmarRetiro() {
        if (estadoCuenta != null) {
            estadoCuenta.confirmarRetiro();
        }
    }

    /**
     * Agrega una cuenta, la cual es la principal y con la que se trabajará en
     * la ejecución del programa.
     *
     * @param cuenta cuenta
     */
    @Override
    public void agregarCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
        estadoCuenta.setNombreCliente(cuenta.getNombreCliente());
        estadoCuenta.setSaldoActual(cuenta.getSaldoActual());
        estadoCuenta.addObserver(observer);
    }

}
