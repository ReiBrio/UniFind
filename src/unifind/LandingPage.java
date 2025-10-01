/* Name: Briones, Kristian Drei A   Grade & Section: BSCS-2A 
 * File Title: LandingPage        
 * File Function: Displays the Landing Page and Introduces the App (UniFind) */
package unifind;

public class LandingPage extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LandingPage.class.getName());

    public LandingPage(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jCheckBoxMenuItem1 = new javax.swing.JCheckBoxMenuItem();
        Background = new javax.swing.JPanel();
        UNiFIndLabel = new javax.swing.JLabel();
        aboutButton = new javax.swing.JLabel();
        contactButton = new javax.swing.JLabel();
        UNPLabel = new javax.swing.JLabel();
        Desc2 = new javax.swing.JLabel();
        LostAndFoundLabel = new javax.swing.JLabel();
        Desc1 = new javax.swing.JLabel();
        MGPic = new javax.swing.JLabel();
        UNPPic = new javax.swing.JLabel();
        getStartedButton = new javax.swing.JButton();
        signInButton = new javax.swing.JButton();

        jCheckBoxMenuItem1.setSelected(true);
        jCheckBoxMenuItem1.setText("jCheckBoxMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Background.setBackground(new java.awt.Color(255, 255, 255));
        Background.setForeground(new java.awt.Color(255, 255, 255));

        UNiFIndLabel.setFont(new java.awt.Font("Arial Black", 1, 50)); // NOI18N
        UNiFIndLabel.setForeground(new java.awt.Color(0, 0, 0));
        UNiFIndLabel.setText("UniFind");

        aboutButton.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        aboutButton.setForeground(new java.awt.Color(153, 153, 153));
        aboutButton.setText("About");
        aboutButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        aboutButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                aboutButtonMouseClicked(evt);
            }
        });

        contactButton.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        contactButton.setForeground(new java.awt.Color(153, 153, 153));
        contactButton.setText("Contact");
        contactButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contactButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                contactButtonMouseClicked(evt);
            }
        });

        UNPLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        UNPLabel.setForeground(new java.awt.Color(0, 0, 0));
        UNPLabel.setText("University of Northern Philippines");

        Desc2.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        Desc2.setForeground(new java.awt.Color(153, 153, 153));
        Desc2.setText("UniFind keeps us unified");

        LostAndFoundLabel.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        LostAndFoundLabel.setForeground(new java.awt.Color(0, 0, 0));
        LostAndFoundLabel.setText("Lost & Found");

        Desc1.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        Desc1.setForeground(new java.awt.Color(153, 153, 153));
        Desc1.setText("Turning every lost item into a found connection,");

        MGPic.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/MG Large.png"))); // NOI18N
        MGPic.setText("jLabel10");

        UNPPic.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/UNP.png"))); // NOI18N

        getStartedButton.setBackground(new java.awt.Color(67, 76, 230));
        getStartedButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getStartedButton.setForeground(new java.awt.Color(255, 255, 255));
        getStartedButton.setText("Get Started >");
        getStartedButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                getStartedButtonActionPerformed(evt);
            }
        });

        signInButton.setBackground(new java.awt.Color(67, 76, 230));
        signInButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        signInButton.setForeground(new java.awt.Color(255, 255, 255));
        signInButton.setText("Sign In");
        signInButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signInButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout BackgroundLayout = new javax.swing.GroupLayout(Background);
        Background.setLayout(BackgroundLayout);
        BackgroundLayout.setHorizontalGroup(
            BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(BackgroundLayout.createSequentialGroup()
                .addGap(93, 93, 93)
                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(MGPic, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(BackgroundLayout.createSequentialGroup()
                        .addComponent(UNPPic)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(UNPLabel)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Desc1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(Desc2, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, BackgroundLayout.createSequentialGroup()
                        .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(BackgroundLayout.createSequentialGroup()
                                .addComponent(aboutButton)
                                .addGap(26, 26, 26)
                                .addComponent(contactButton))
                            .addComponent(UNiFIndLabel))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(LostAndFoundLabel)
                            .addComponent(signInButton)))
                    .addComponent(getStartedButton, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(99, 99, 99))
        );
        BackgroundLayout.setVerticalGroup(
            BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(BackgroundLayout.createSequentialGroup()
                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(BackgroundLayout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(contactButton)
                            .addComponent(aboutButton)
                            .addComponent(UNPLabel)
                            .addComponent(signInButton))
                        .addGap(173, 173, 173)
                        .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(UNiFIndLabel)
                            .addComponent(LostAndFoundLabel))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Desc1, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Desc2, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(getStartedButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(BackgroundLayout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(UNPPic)
                        .addGap(71, 71, 71)
                        .addComponent(MGPic, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(102, Short.MAX_VALUE))
        );

        getContentPane().add(Background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 900, 580));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // To SignIn Page
    private void signInButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signInButtonActionPerformed
        Login login = new Login((java.awt.Frame) this.getParent(), true);
        this.dispose();
        login.setVisible(true);
    }//GEN-LAST:event_signInButtonActionPerformed

    // To SignUp Page
    private void getStartedButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_getStartedButtonActionPerformed
        SignUp signup = new SignUp((java.awt.Frame) this.getParent(), true);
        this.dispose();
        signup.setVisible(true);
    }//GEN-LAST:event_getStartedButtonActionPerformed

    // Open About JDialog
    private void aboutButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_aboutButtonMouseClicked
        About about = new About((java.awt.Frame) this.getParent(), true);
        about.setLocationRelativeTo(this);
        about.setVisible(true);
    }//GEN-LAST:event_aboutButtonMouseClicked

    // Open Contact JDialog
    private void contactButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contactButtonMouseClicked
        Contact contact = new Contact((java.awt.Frame) this.getParent(), true);
        contact.setLocationRelativeTo(this);
        contact.setVisible(true);
    }//GEN-LAST:event_contactButtonMouseClicked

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
                LandingPage dialog = new LandingPage(new javax.swing.JFrame(), true);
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
    private javax.swing.JPanel Background;
    private javax.swing.JLabel Desc1;
    private javax.swing.JLabel Desc2;
    private javax.swing.JLabel LostAndFoundLabel;
    private javax.swing.JLabel MGPic;
    private javax.swing.JLabel UNPLabel;
    private javax.swing.JLabel UNPPic;
    private javax.swing.JLabel UNiFIndLabel;
    private javax.swing.JLabel aboutButton;
    private javax.swing.JLabel contactButton;
    private javax.swing.JButton getStartedButton;
    private javax.swing.JCheckBoxMenuItem jCheckBoxMenuItem1;
    private javax.swing.JButton signInButton;
    // End of variables declaration//GEN-END:variables
}
