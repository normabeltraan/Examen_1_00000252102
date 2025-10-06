/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;

import java.util.ArrayList;
import java.util.List;
import javax.swing.Box;
import modeloNegocio.Cuenta;
import control.ControlRetirarEfectivo;
import java.util.function.Consumer;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

/**
 * Panel que contiene una lista de paneles con los montos disponibles.
 *
 * Permite mostrar los montos y notificar cuando un monto es seleccionado.
 *
 * @author norma
 */
public class PanelMontosDisponibles extends javax.swing.JPanel {

    private List<PanelMontoDisponible> montosDisponibles = new ArrayList<>();
    private Cuenta cuenta;
    private JPanel panelContenedor;

    private Consumer<Double> onMontoSeleccionado;

    /**
     * Inicializa los componentes de diseño. Crea un nuevo
     * PanelMontosDisponibles. Inicializa el contenedor de paneles y configura
     * el scroll.
     */
    public PanelMontosDisponibles() {
        initComponents();
        panelContenedor = new JPanel();
        panelContenedor.setLayout(new BoxLayout(panelContenedor, BoxLayout.Y_AXIS));
        jScrollPane1.setViewportView(panelContenedor);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();

        setBackground(new java.awt.Color(39, 154, 255));

        jScrollPane1.setBackground(new java.awt.Color(39, 154, 255));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 172, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 223, Short.MAX_VALUE)
                .addGap(26, 26, 26))
        );
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Asigna la acción que se ejecutará cuando se seleccione un monto.
     *
     * @param callback Acción que recibe el monto seleccionado.
     */
    public void setOnMontoSeleccionado(Consumer<Double> callback) {
        this.onMontoSeleccionado = callback;
    }

    /**
     * Asigna la cuenta.
     *
     * @param cuenta cuenta
     */
    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
        cargarMontosDisponibles();
    }

    /**
     * Obtiene los montos disponibles de la cuenta y los muestra en el panel.
     */
    public void cargarMontosDisponibles() {
        if (cuenta == null) {
            return;
        }
        List<Double> montos = ControlRetirarEfectivo.obtenerMontosDisponibles(cuenta);
        mostrarMontos(montos);
    }

    /**
     * Crea y muestra los paneles de los montos proporcionados. Cada panel
     * ejecuta la acción de seleccionar monto y notifica el callback si está
     * definido.
     *
     * @param montos Lista de montos a mostrar.
     */
    public void mostrarMontos(List<Double> montos) {
        panelContenedor.removeAll();
        montosDisponibles.clear();

        for (Double monto : montos) {
            PanelMontoDisponible p = new PanelMontoDisponible(monto, m -> {
                ControlRetirarEfectivo.seleccionarMonto(m);

                if (onMontoSeleccionado != null) {
                    onMontoSeleccionado.accept(m);
                }

            });

            montosDisponibles.add(p);
            panelContenedor.add(p);
            panelContenedor.add(Box.createVerticalStrut(5));
        }

        panelContenedor.revalidate();
        panelContenedor.repaint();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
