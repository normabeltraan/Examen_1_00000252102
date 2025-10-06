/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

/**
 * Frame que representa la pantalla de retiro de efectivo.
 *
 * Esta clase implementa un patrón Singleton para asegurar que solo exista una
 * instancia del frame en la aplicación.
 *
 * @author norma
 */
public class PantallaRetirarEfectivo extends javax.swing.JFrame {

    private static PantallaRetirarEfectivo frame;

    /**
     * Cosntructor que inicializa los componentes de diseño.
     */
    public PantallaRetirarEfectivo() {
        initComponents();
    }

    /**
     * Devuelve la instancia única del frame. Si no existe, la crea.
     *
     * @return instancia
     */
    public static PantallaRetirarEfectivo getInstance() {
        if (frame == null) {
            frame = new PantallaRetirarEfectivo();
        }
        return frame;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 944, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 599, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
   
    /**
     * Actualización de datos
     * @param montoSeleccionado monto seleccionado
     * @param comision comisión
     * @param montoFinal monto final
     */
    public void actualizarVista(double montoSeleccionado, double comision, double montoFinal) {
        System.out.println("Monto seleccionado: " + montoSeleccionado);
        System.out.println("Comisión: " + comision);
        System.out.println("Monto final: " + montoFinal);
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
