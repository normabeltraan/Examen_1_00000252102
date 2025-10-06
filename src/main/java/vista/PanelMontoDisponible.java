/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.Consumer;

/**
 * Panel que representa un monto disponible.
 * Permite seleccionar el monto con un clic.
 * 
 * @author norma
 */
public class PanelMontoDisponible extends javax.swing.JPanel {

    private double monto;

    /**
     * Constructor que inicializa el atributo de la clase (monto).
     * @param monto monto que se mostrará en el panel
     * @param accionSeleccion La acción que se ejecutará cuando el usuario haga clic 
     * en el panel o en la etiqueta, recibiendo como parámetro el monto de este panel.
     */
    public PanelMontoDisponible(double monto, Consumer<Double> accionSeleccion) {
        initComponents();
        this.monto = monto;

        labelMonto.setText(String.format("$%.2f", monto));

        MouseAdapter clickListener = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (accionSeleccion != null) {
                    accionSeleccion.accept(monto);
                }
            }
        };

        this.addMouseListener(clickListener);
        labelMonto.addMouseListener(clickListener);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        labelMonto = new javax.swing.JLabel();

        setBackground(new java.awt.Color(137, 200, 255));

        labelMonto.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelMonto.setForeground(new java.awt.Color(255, 255, 255));
        labelMonto.setText("$200");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelMonto, javax.swing.GroupLayout.DEFAULT_SIZE, 129, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(labelMonto)
                .addContainerGap(17, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Obtiene el monto del panel.
     * @return monto
     */
    public double getMonto() {
        return monto;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel labelMonto;
    // End of variables declaration//GEN-END:variables
}
