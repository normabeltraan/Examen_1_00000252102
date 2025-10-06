/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import javax.swing.JFrame;
import modeloNegocio.Cuenta;
import modeloVista.ModeloVistaFacade;

/**
 * Frame que representa la pantalla de menú principal.
 * 
 * Esta clase implementa un patrón Singleton para asegurar que solo exista
 * una instancia del frame en la aplicación.
 * 
 * @author norma
 */
public class PantallaMenuPrincipal extends javax.swing.JFrame {

    private static PantallaMenuPrincipal frame;

    /**
     * Contructor que nicializa los componentes de diseño.
     */
    public PantallaMenuPrincipal() {
        initComponents();
    }

     /**
     * Devuelve la instancia única del frame. Si no existe, la crea.
     * 
     * @return instancia
     */
    public static PantallaMenuPrincipal getInstance() {
        if (frame == null) {
            frame = new PantallaMenuPrincipal();
        }
        return frame;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnRetirarEfecitvo = new javax.swing.JButton();
        titulo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(137, 200, 255));

        btnRetirarEfecitvo.setBackground(new java.awt.Color(39, 154, 255));
        btnRetirarEfecitvo.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btnRetirarEfecitvo.setForeground(new java.awt.Color(255, 255, 255));
        btnRetirarEfecitvo.setText("Retirar efectivo");
        btnRetirarEfecitvo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRetirarEfecitvoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(339, 339, 339)
                .addComponent(btnRetirarEfecitvo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(88, Short.MAX_VALUE)
                .addComponent(btnRetirarEfecitvo, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(77, 77, 77))
        );

        titulo.setBackground(new java.awt.Color(137, 200, 255));
        titulo.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        titulo.setForeground(new java.awt.Color(137, 200, 255));
        titulo.setText("Menú Principal");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(314, 314, 314)
                .addComponent(titulo)
                .addContainerGap(320, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(79, 79, 79)
                .addComponent(titulo)
                .addGap(85, 85, 85)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(134, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

     /**
     * Acción que se ejecuta al presionar el botón "Retirar efectivo".
     * 
     * Este método obtiene la cuenta actual del modelo, crea una nueva ventana
     * para el retiro de efectivo con el panel correspondiente y cierra el
     * frame de menú principal.
     * 
     * @param evt El evento generado al hacer clic en el botón.
     */
    private void btnRetirarEfecitvoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRetirarEfecitvoActionPerformed
        ModeloVistaFacade modeloVista = ModeloVistaFacade.getInstance();

        Cuenta cuenta = modeloVista.getCuenta();

        JFrame PantalaRetirarEfectivo = new JFrame("Retirar Efectivo");
        PanelRetiro panelRetiro = new PanelRetiro(cuenta);

        PantalaRetirarEfectivo.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        PantalaRetirarEfectivo.setSize(this.getSize());
        PantalaRetirarEfectivo.setLocationRelativeTo(null);
        PantalaRetirarEfectivo.add(panelRetiro);
        PantalaRetirarEfectivo.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_btnRetirarEfecitvoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRetirarEfecitvo;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel titulo;
    // End of variables declaration//GEN-END:variables
}
