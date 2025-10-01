/* Name: Briones, Kristian Drei A   Grade & Section: BSCS-2A 
 * File Title: TermsAndConditions
 * File Function: Displays Terms and Conditions of the program */
package unifind;

public class TermsAndConditions extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TermsAndConditions.class.getName());

    public TermsAndConditions(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new javax.swing.JPanel();
        tncLabel = new javax.swing.JLabel();
        tncTxtScroll = new javax.swing.JScrollPane();
        tncText = new javax.swing.JTextArea();
        coinfirmButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        bg.setBackground(new java.awt.Color(255, 255, 255));
        bg.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tncLabel.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        tncLabel.setForeground(new java.awt.Color(0, 0, 0));
        tncLabel.setText("Terms and Conditions");
        bg.add(tncLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 18, 260, 40));

        tncTxtScroll.setBackground(new java.awt.Color(255, 255, 255));
        tncTxtScroll.setBorder(null);
        tncTxtScroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        tncTxtScroll.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        tncText.setBackground(new java.awt.Color(255, 255, 255));
        tncText.setColumns(20);
        tncText.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        tncText.setForeground(new java.awt.Color(0, 0, 0));
        tncText.setRows(5);
        tncText.setText("1. Acceptance of Terms\n    By creating an account and using UniFind, you agree to \n    comply with these Terms and Conditions. If you do not \n    agree, please do not use the app.\n\n2. Purpose of UniFind\n    UniFind is a platform created for the University of \n    Northern Philippines community to report, list, and \n    recover lost or found items. The service is intended to \n    foster kindness, honesty, and unity among students.\n  \n3. User Responsibilities\n    a. Users must provide accurate and truthful information \n        when reporting lost or found items.\n    b. Users are responsible for treating others with respect\n        and for handling found items with care.\n    c. Users may not use UniFind for fraudulent, harmful, \n        or illegal activities.\n\n4. Item Handling\n    a. Found items must be returned directly to their rightful\n        owners whenever possible.\n    b. Users are encouraged to verify ownership before \n        releasing an item.\n    c. UniFind is not liable for disputes regarding ownership \n        of items.\n\n5. Privacy and Security\n    a. Personal information (such as names, emails, or \n        contact details) is collected solely for the purpose of \n        facilitating item return.\n    b. UniFind does not sell or misuse your data.\n\n6. Limitation of Liability\n    UniFind serves only as a medium to connect students. \n    The developers are not responsible for lost, damaged, \n    or unrecovered items.\n\n7. Amendments\n    UniFind may update these Terms and Conditions as \n    needed. Users will be informed of major changes.");
        tncText.setAutoscrolls(false);
        tncText.setBorder(null);
        tncTxtScroll.setViewportView(tncText);

        bg.add(tncTxtScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 400, 350));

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Dispose JDialog
    private void coinfirmButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_coinfirmButtonActionPerformed
        // TODO add your handling code here:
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
                TermsAndConditions dialog = new TermsAndConditions(new javax.swing.JFrame(), true);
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
    private javax.swing.JLabel tncLabel;
    private javax.swing.JTextArea tncText;
    private javax.swing.JScrollPane tncTxtScroll;
    // End of variables declaration//GEN-END:variables
}
