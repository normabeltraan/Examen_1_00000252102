/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;

import modeloNegocio.Recibo;

/**
 * Panel que contiene todos los datos de un recibo.
 * @author norma
 */
public class PanelRecibo extends javax.swing.JPanel {

    /**
     * Constructor que inicializa los componentes de diseño.
     */
    public PanelRecibo() {
        initComponents();
    }

    /**
     * Se encarga de mostrar la información del recibo.
     * @param recibo recibo
     */
    public void mostrarRecibo(Recibo recibo) {
    if (recibo != null) {
        labelCuenta.setText("***** " + recibo.getCuenta().getNumeroCuenta());
        labelNombre.setText(recibo.getNombreCliente());

        labelCantidadRetirada.setText("$" + recibo.getMontoRetirado());
        labelComision.setText("$" + recibo.getComision());

        this.setVisible(true);
    }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titulo = new javax.swing.JLabel();
        labelNombre = new javax.swing.JLabel();
        lblCuenta = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        lblCantidadRetirada = new javax.swing.JLabel();
        lblComision = new javax.swing.JLabel();
        labelCuenta = new javax.swing.JLabel();
        labelCantidadRetirada = new javax.swing.JLabel();
        labelComision = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));

        titulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        titulo.setText("Recibo de retiro");

        labelNombre.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelNombre.setText("aaaa");

        lblCuenta.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCuenta.setText("Cuenta");

        lblNombre.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblNombre.setText("Nombre");

        lblCantidadRetirada.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCantidadRetirada.setText("Cantidad retirada");

        lblComision.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblComision.setText("Comisión");

        labelCuenta.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelCuenta.setText("***** 9874");

        labelCantidadRetirada.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelCantidadRetirada.setText("$100.00");

        labelComision.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelComision.setText("$10.00");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(82, 82, 82)
                        .addComponent(lblCuenta))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelCuenta)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(labelNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblNombre))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCantidadRetirada)
                            .addComponent(titulo)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(labelCantidadRetirada))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(74, 74, 74)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblComision)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(labelComision)))))
                .addContainerGap(39, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(titulo)
                .addGap(18, 18, 18)
                .addComponent(lblCuenta)
                .addGap(18, 18, 18)
                .addComponent(labelCuenta)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblNombre)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labelNombre)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblCantidadRetirada)
                .addGap(12, 12, 12)
                .addComponent(labelCantidadRetirada)
                .addGap(18, 18, 18)
                .addComponent(lblComision)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labelComision)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel labelCantidadRetirada;
    private javax.swing.JLabel labelComision;
    private javax.swing.JLabel labelCuenta;
    private javax.swing.JLabel labelNombre;
    private javax.swing.JLabel lblCantidadRetirada;
    private javax.swing.JLabel lblComision;
    private javax.swing.JLabel lblCuenta;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel titulo;
    // End of variables declaration//GEN-END:variables
}
