/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;

import modeloVista.EstadoCuentaSubject;

/**
 * Panel que contiene las datos que representan el estado de la cuenta.
 *
 * @author norma
 */
public class PanelEstadoCuenta extends javax.swing.JPanel {

    /**
     * Constructor que inicializa los componentes de diseño.
     */
    public PanelEstadoCuenta() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblNombre = new javax.swing.JLabel();
        lblMontoActual = new javax.swing.JLabel();
        lblMontoFinal = new javax.swing.JLabel();
        lblMontoRetirar = new javax.swing.JLabel();
        lblCominsion = new javax.swing.JLabel();
        labelMontoFinal = new javax.swing.JLabel();
        labelNombre = new javax.swing.JLabel();
        labelMontoActual = new javax.swing.JLabel();
        labelCantidadRetirar = new javax.swing.JLabel();
        labelComision = new javax.swing.JLabel();

        setBackground(new java.awt.Color(39, 154, 255));

        lblNombre.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(255, 255, 255));
        lblNombre.setText("Nombre");

        lblMontoActual.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblMontoActual.setForeground(new java.awt.Color(255, 255, 255));
        lblMontoActual.setText("Monto actual");

        lblMontoFinal.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblMontoFinal.setForeground(new java.awt.Color(255, 255, 255));
        lblMontoFinal.setText("Monto final retirado");

        lblMontoRetirar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblMontoRetirar.setForeground(new java.awt.Color(255, 255, 255));
        lblMontoRetirar.setText("Cantidad a retirar");

        lblCominsion.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCominsion.setForeground(new java.awt.Color(255, 255, 255));
        lblCominsion.setText("Comisión");

        labelMontoFinal.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelMontoFinal.setForeground(new java.awt.Color(255, 255, 255));
        labelMontoFinal.setText("$100.00");

        labelNombre.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelNombre.setForeground(new java.awt.Color(255, 255, 255));
        labelNombre.setText("norma");

        labelMontoActual.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelMontoActual.setForeground(new java.awt.Color(255, 255, 255));
        labelMontoActual.setText("$100.00");

        labelCantidadRetirar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelCantidadRetirar.setForeground(new java.awt.Color(255, 255, 255));
        labelCantidadRetirar.setText("$100.00");

        labelComision.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelComision.setForeground(new java.awt.Color(255, 255, 255));
        labelComision.setText("$100.00");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMontoActual, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNombre)
                            .addComponent(labelNombre)
                            .addComponent(lblMontoRetirar))
                        .addContainerGap(90, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelMontoFinal)
                            .addComponent(lblMontoFinal)
                            .addComponent(labelComision)
                            .addComponent(lblCominsion)
                            .addComponent(labelCantidadRetirar)
                            .addComponent(labelMontoActual))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(lblNombre)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelNombre)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblMontoActual)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labelMontoActual)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblMontoRetirar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labelCantidadRetirar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblCominsion)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelComision)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblMontoFinal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labelMontoFinal)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Actualiza el estado de la cuenta en relación al sujeto que es observado.
     *
     * @param subject sujeto.
     */
    public void actualizarDatos(EstadoCuentaSubject subject) {
        if (subject != null) {
            labelNombre.setText(subject.getNombreCliente());
            labelMontoActual.setText("$" + String.format("%.2f", subject.getSaldoActual()));
            labelCantidadRetirar.setText("$" + String.format("%.2f", subject.getMontoSeleccionado()));
            labelComision.setText("$" + String.format("%.2f", subject.getComision()));
            labelMontoFinal.setText("$" + String.format("%.2f", subject.getMontoFinal()));
        }
        repaint();
        revalidate();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel labelCantidadRetirar;
    private javax.swing.JLabel labelComision;
    private javax.swing.JLabel labelMontoActual;
    private javax.swing.JLabel labelMontoFinal;
    private javax.swing.JLabel labelNombre;
    private javax.swing.JLabel lblCominsion;
    private javax.swing.JLabel lblMontoActual;
    private javax.swing.JLabel lblMontoFinal;
    private javax.swing.JLabel lblMontoRetirar;
    private javax.swing.JLabel lblNombre;
    // End of variables declaration//GEN-END:variables
}
