/* Name: Briones, Kristian Drei A   Grade & Section: BSCS-2A 
 * File Title: HelpStudent        
 * File Function: Displays and Provides Instructions on how to use the Program to the Student */
package unifind;

public class HelpStudent extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HelpStudent.class.getName());

    public HelpStudent(java.awt.Frame parent, boolean modal) {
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
        contactLabel.setText("Student Help Page");
        bg.add(contactLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(91, 30, 220, 30));

        contactText.setBackground(new java.awt.Color(255, 255, 255));
        contactText.setColumns(20);
        contactText.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        contactText.setForeground(new java.awt.Color(0, 0, 0));
        contactText.setRows(5);
        contactText.setText("Inventory:\na. Shows all items currently in the inventory.\nb. You can search or filter items to find what you\n    lost.\n\nPersonal Reports:\na. Allows you to create reports for items you have \n    lost.\nb. Reports must be approved by an admin before \n    appearing in the main inventory.\nc. You can view the status of your reports:\n    Pending – Awaiting admin review.\n    Approved – Added to the inventory by the admin.\n    Rejected – Report was not accepted; check \n                     details and try again.");
        contactText.setAutoscrolls(false);
        contactText.setBorder(null);
        bg.add(contactText, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 100, -1, 310));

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
                HelpStudent dialog = new HelpStudent(new javax.swing.JFrame(), true);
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
