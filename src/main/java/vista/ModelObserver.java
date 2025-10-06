package vista;

import modeloVista.EstadoCuentaSubject;
import modeloVista.Subject;

/**
 * Clase que implmenta la interfaz IObserver.
 *
 * @author norma
 */
public class ModelObserver implements IObserver {

    /**
     * Actualiza los datos del estado de la cuenta.
     *
     * @param subject sujeto que observa.
     */
    @Override
    public void update(Subject subject) {
        EstadoCuentaSubject estado = (EstadoCuentaSubject) subject;
        PantallaRetirarEfectivo.getInstance().actualizarVista(
                estado.getMontoSeleccionado(),
                estado.getComision(),
                estado.getMontoFinal()
        );
    }

}
