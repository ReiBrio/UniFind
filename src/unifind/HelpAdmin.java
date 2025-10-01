/* Name: Briones, Kristian Drei A   Grade & Section: BSCS-2A 
 * File Title: HelpAdmin           
 * File Function: Displays and Provides Instructions on how to use the Program to the Admin */
package unifind;

public class HelpAdmin extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HelpAdmin.class.getName());

    public HelpAdmin(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new javax.swing.JPanel();
        contactLabel = new javax.swing.JLabel();
        contactText = new javax.swing.JTextArea();
        coinfirmButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        bg.setBackground(new java.awt.Color(255, 255, 255));
        bg.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        contactLabel.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        contactLabel.setForeground(new java.awt.Color(0, 0, 0));
        contactLabel.setText("Admin Help Page");
        bg.add(contactLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 30, -1, 30));

        contactText.setBackground(new java.awt.Color(255, 255, 255));
        contactText.setColumns(20);
        contactText.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        contactText.setForeground(new java.awt.Color(0, 0, 0));
        contactText.setRows(5);
        contactText.setText("Inventory:\na. Displays every item in the inventory along with all\n    their details.\nb. Use the Add Item button to add a new item to\n    the inventory.\nc. Use the Edit Item button to modify the information\n   of an existing item.\nd. You can search items using the search bar or\n    filter by status or date added.\n\nPending Reports:\na. Displays all reports submitted by students for \n    lost items.\nb. You can approve a report to add the item to the\n    inventory.\nc. You can reject a report if it is invalid or spam.\nd. Use the search bar or filters to find specific\n    reports quickly.");
        contactText.setAutoscrolls(false);
        contactText.setBorder(null);
        bg.add(contactText, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 370, 350));

        coinfirmButton.setBackground(new java.awt.Color(67, 76, 230));
        coinfirmButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        coinfirmButton.setForeground(new java.awt.Color(255, 255, 255));
        coinfirmButton.setText("Confirm");
        coinfirmButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        coinfirmButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                coinfirmButtonActionPerformed(evt);
            }
        });
        bg.add(coinfirmButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 440, 110, 40));

        getContentPane().add(bg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 410, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void coinfirmButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_coinfirmButtonActionPerformed
        this.dispose();
    }//GEN-LAST:event_coinfirmButtonActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                HelpAdmin dialog = new HelpAdmin(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bg;
    private javax.swing.JButton coinfirmButton;
    private javax.swing.JLabel contactLabel;
    private javax.swing.JTextArea contactText;
    // End of variables declaration//GEN-END:variables
}
