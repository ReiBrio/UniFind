/* Name: Briones, Kristian Drei A   Grade & Section: BSCS-2A 
 * Filo Title: About                
 * File Function: Displays the About page of the App */
package unifind;

public class About extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(About.class.getName());

    public About(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        aboutBG = new javax.swing.JPanel();
        aboutLabel = new javax.swing.JLabel();
        aboutText = new javax.swing.JTextArea();
        coinfirmButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        aboutBG.setBackground(new java.awt.Color(255, 255, 255));
        aboutBG.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        aboutLabel.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        aboutLabel.setForeground(new java.awt.Color(0, 0, 0));
        aboutLabel.setText("About Unifind");
        aboutBG.add(aboutLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 30, 160, 30));

        aboutText.setBackground(new java.awt.Color(255, 255, 255));
        aboutText.setColumns(20);
        aboutText.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        aboutText.setForeground(new java.awt.Color(0, 0, 0));
        aboutText.setRows(5);
        aboutText.setText("UniFind is the official Lost and Found platform of \nthe University of Northern Philippines.It was built to\nunify students, promote honesty, and strengthen \ntrust within the campus community.\n\nEvery year, countless items—ID cards, wallets, \nbooks, and personal belongings—go missing. Many \nof them never find their way back to their rightful \nowners. UniFind bridges this gap by providing a safe, \neasy-to-use digital space where students can report \nlost items, list found belongings, and coordinate \nreturns.\n\nAt UniFind, we believe that small acts of honesty \nbuild a stronger, kinder university community. \nTogether, we can ensure no item is left behind and \nno student feels disconnected.");
        aboutText.setAutoscrolls(false);
        aboutText.setBorder(null);
        aboutBG.add(aboutText, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 370, 340));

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
        aboutBG.add(coinfirmButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 440, 110, 40));

        getContentPane().add(aboutBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 410, 500));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    
    // close About Jdialog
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
                About dialog = new About(new javax.swing.JFrame(), true);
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
    private javax.swing.JPanel aboutBG;
    private javax.swing.JLabel aboutLabel;
    private javax.swing.JTextArea aboutText;
    private javax.swing.JButton coinfirmButton;
    // End of variables declaration//GEN-END:variables
}
