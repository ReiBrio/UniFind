/* Name: Briones, Kristian Drei A   Grade & Section: BSCS-2A 
 * File Title: Contact            
 * File Function: Displays "Contact Information" of UNP */
package unifind;

public class Contact extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Contact.class.getName());

    public Contact(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        contactBG = new javax.swing.JPanel();
        contactLabel = new javax.swing.JLabel();
        phoneIcon = new javax.swing.JLabel();
        locationIcon = new javax.swing.JLabel();
        mailIcon = new javax.swing.JLabel();
        contactText = new javax.swing.JTextArea();
        coinfirmButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        contactBG.setBackground(new java.awt.Color(255, 255, 255));
        contactBG.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        contactLabel.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        contactLabel.setForeground(new java.awt.Color(0, 0, 0));
        contactLabel.setText("Contact Us");
        contactBG.add(contactLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 30, -1, 30));

        phoneIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/phone.png"))); // NOI18N
        contactBG.add(phoneIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 220, 40, 30));

        locationIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/loc.png"))); // NOI18N
        contactBG.add(locationIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 280, 30, -1));

        mailIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/mail.png"))); // NOI18N
        contactBG.add(mailIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 160, 30, 30));

        contactText.setBackground(new java.awt.Color(255, 255, 255));
        contactText.setColumns(20);
        contactText.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        contactText.setForeground(new java.awt.Color(0, 0, 0));
        contactText.setRows(5);
        contactText.setText("We’d love to hear from you! If you have questions, \nsuggestions, or need assistance, please reach out:\n\n\n               Email: support@unifind.unp.edu\n\n\n               Phone: (+63) 912-345-6789\n\n\n               Office: University of Northern Philippines\n               Vigan City, Ilocos Sur\n\n\nStay connected, stay kind, and let’s make UniFind\na true symbol of unity and care within UNP.");
        contactText.setAutoscrolls(false);
        contactText.setBorder(null);
        contactBG.add(contactText, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, -1, 320));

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
        contactBG.add(coinfirmButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 430, 110, 40));

        getContentPane().add(contactBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 410, 500));

        pack();
        setLocationRelativeTo(null);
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
                Contact dialog = new Contact(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton coinfirmButton;
    private javax.swing.JPanel contactBG;
    private javax.swing.JLabel contactLabel;
    private javax.swing.JTextArea contactText;
    private javax.swing.JLabel locationIcon;
    private javax.swing.JLabel mailIcon;
    private javax.swing.JLabel phoneIcon;
    // End of variables declaration//GEN-END:variables
}
