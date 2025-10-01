/* Name: Briones, Kristian Drei A   Grade & Section: BSCS-2A 
 * File Title: SignUp
 * File Function: Displays SignUp form of the program */
package unifind;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SignUp extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SignUp.class.getName());

    private char defaultEchoChar;
    
    public SignUp(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        // disable Sign Up until Terms are accepted
        signUpButton.setEnabled(false);

        // enable button when checkbox is checked
        tncCheckBox.addActionListener(e -> {
            signUpButton.setEnabled(tncCheckBox.isSelected());
        });
        
        defaultEchoChar = passwordTxt.getEchoChar();

        // listener for show/hide
        showPass.addActionListener(evt -> {
            if (showPass.isSelected()) {
                passwordTxt.setEchoChar((char) 0); // show password
            } else {
                passwordTxt.setEchoChar(defaultEchoChar); // hide 
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel5 = new javax.swing.JPanel();
        signupBGPanel = new javax.swing.JPanel();
        HelloLabel = new javax.swing.JLabel();
        WCLabel = new javax.swing.JLabel();
        UniFindLabel = new javax.swing.JLabel();
        UniFindPic = new javax.swing.JLabel();
        UniFindDesc1 = new javax.swing.JLabel();
        cancelButton = new javax.swing.JButton();
        showPass = new javax.swing.JCheckBox();
        UniFindDesc2 = new javax.swing.JLabel();
        CreateAccountLabel = new javax.swing.JLabel();
        usernameTxt = new javax.swing.JTextField();
        usernameLabel = new javax.swing.JLabel();
        passwordLabel = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        emailTxt = new javax.swing.JTextField();
        SignInButton = new javax.swing.JButton();
        signUpButton = new javax.swing.JButton();
        tncCheckBox = new javax.swing.JCheckBox();
        tncButton = new javax.swing.JLabel();
        passwordTxt = new javax.swing.JPasswordField();
        signupWhiteBG = new javax.swing.JPanel();

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        signupBGPanel.setBackground(new java.awt.Color(67, 76, 230));
        signupBGPanel.setForeground(new java.awt.Color(0, 0, 0));
        signupBGPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        HelloLabel.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        HelloLabel.setForeground(new java.awt.Color(255, 255, 255));
        HelloLabel.setText("Hello,");
        signupBGPanel.add(HelloLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 68, -1, 14));

        WCLabel.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        WCLabel.setForeground(new java.awt.Color(255, 255, 255));
        WCLabel.setText("welcome to!");
        signupBGPanel.add(WCLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(112, 88, -1, 20));

        UniFindLabel.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        UniFindLabel.setForeground(new java.awt.Color(255, 255, 255));
        UniFindLabel.setText("UniFind");
        signupBGPanel.add(UniFindLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(135, 285, -1, -1));

        UniFindPic.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/MG Medium.png"))); // NOI18N
        signupBGPanel.add(UniFindPic, new org.netbeans.lib.awtextra.AbsoluteConstraints(129, 171, -1, -1));

        UniFindDesc1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        UniFindDesc1.setForeground(new java.awt.Color(255, 255, 255));
        UniFindDesc1.setText("Stay connected to your belongings with UniFind.");
        signupBGPanel.add(UniFindDesc1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 380, -1, -1));

        cancelButton.setBackground(new java.awt.Color(67, 76, 230));
        cancelButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cancelButton.setForeground(new java.awt.Color(255, 255, 255));
        cancelButton.setText("Cancel");
        cancelButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cancelButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelButtonActionPerformed(evt);
            }
        });
        signupBGPanel.add(cancelButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 470, 100, 40));

        showPass.setBackground(new java.awt.Color(255, 255, 255));
        showPass.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        showPass.setForeground(new java.awt.Color(153, 153, 153));
        showPass.setText("Show Password?");
        signupBGPanel.add(showPass, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 420, 120, 20));

        UniFindDesc2.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        UniFindDesc2.setForeground(new java.awt.Color(255, 255, 255));
        UniFindDesc2.setText("Already have an Account? Sign In to your account instead!");
        signupBGPanel.add(UniFindDesc2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 400, 300, -1));

        CreateAccountLabel.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        CreateAccountLabel.setForeground(new java.awt.Color(0, 0, 0));
        CreateAccountLabel.setText("Create your Account");
        signupBGPanel.add(CreateAccountLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(515, 80, 240, -1));

        usernameTxt.setBackground(new java.awt.Color(255, 255, 255));
        usernameTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        usernameTxt.setForeground(new java.awt.Color(0, 0, 0));
        usernameTxt.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        usernameTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        usernameTxt.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        signupBGPanel.add(usernameTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 180, 310, 40));

        usernameLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        usernameLabel.setForeground(new java.awt.Color(0, 0, 0));
        usernameLabel.setText("Username:");
        signupBGPanel.add(usernameLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 160, -1, -1));

        passwordLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        passwordLabel.setForeground(new java.awt.Color(0, 0, 0));
        passwordLabel.setText("Password:");
        signupBGPanel.add(passwordLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 240, -1, -1));

        emailLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        emailLabel.setForeground(new java.awt.Color(0, 0, 0));
        emailLabel.setText("Email:");
        signupBGPanel.add(emailLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 320, -1, -1));

        emailTxt.setBackground(new java.awt.Color(255, 255, 255));
        emailTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        emailTxt.setForeground(new java.awt.Color(0, 0, 0));
        emailTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        emailTxt.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        signupBGPanel.add(emailTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 340, 310, 40));

        SignInButton.setBackground(new java.awt.Color(255, 255, 255));
        SignInButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        SignInButton.setForeground(new java.awt.Color(67, 76, 230));
        SignInButton.setText("Sign In");
        SignInButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SignInButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SignInButtonActionPerformed(evt);
            }
        });
        signupBGPanel.add(SignInButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(134, 471, 100, 40));

        signUpButton.setBackground(new java.awt.Color(67, 76, 230));
        signUpButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        signUpButton.setForeground(new java.awt.Color(255, 255, 255));
        signUpButton.setText("Sign Up");
        signUpButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        signUpButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signUpButtonActionPerformed(evt);
            }
        });
        signupBGPanel.add(signUpButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 470, 100, 40));

        tncCheckBox.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        tncCheckBox.setForeground(new java.awt.Color(153, 153, 153));
        tncCheckBox.setText("By Signing Up I  Agree with the");
        tncCheckBox.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tncCheckBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tncCheckBoxActionPerformed(evt);
            }
        });
        signupBGPanel.add(tncCheckBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 400, 190, -1));

        tncButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        tncButton.setForeground(new java.awt.Color(67, 76, 230));
        tncButton.setText("Terms & Conditions");
        tncButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tncButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tncButtonMouseClicked(evt);
            }
        });
        signupBGPanel.add(tncButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(664, 400, 110, 20));

        passwordTxt.setBackground(new java.awt.Color(255, 255, 255));
        passwordTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        passwordTxt.setForeground(new java.awt.Color(0, 0, 0));
        passwordTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        signupBGPanel.add(passwordTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 260, 310, 40));

        signupWhiteBG.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout signupWhiteBGLayout = new javax.swing.GroupLayout(signupWhiteBG);
        signupWhiteBG.setLayout(signupWhiteBGLayout);
        signupWhiteBGLayout.setHorizontalGroup(
            signupWhiteBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 530, Short.MAX_VALUE)
        );
        signupWhiteBGLayout.setVerticalGroup(
            signupWhiteBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 580, Short.MAX_VALUE)
        );

        signupBGPanel.add(signupWhiteBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 0, 530, 580));

        getContentPane().add(signupBGPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 900, 580));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Return to LandingPage
    private void cancelButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelButtonActionPerformed
        LandingPage lp = new LandingPage((java.awt.Frame) this.getParent(), true);
        this.dispose();
        lp.setVisible(true);
    }//GEN-LAST:event_cancelButtonActionPerformed

    // To SignIn Page
    private void SignInButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SignInButtonActionPerformed
        Login login = new Login((java.awt.Frame) this.getParent(), true);
        this.dispose();
        login.setVisible(true);
    }//GEN-LAST:event_SignInButtonActionPerformed

    // SignUp
    private void signUpButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signUpButtonActionPerformed
        String username = usernameTxt.getText();
        char[] pwdChars = passwordTxt.getPassword();
        String pwd = new String(pwdChars);  
        String email = emailTxt.getText();

        if (username.isEmpty() || pwd.isEmpty() || email.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }
        if (!tncCheckBox.isSelected()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please agree to Terms & Conditions.");
            return;
        }

        try (Connection conn = DataBaseConnector.getConnection()) {
            if (conn == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Unable to connect to the database.");
                return;
            }

            String sql = "INSERT INTO studentinfo (username, password, email) VALUES (?, ?, ?)";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, username);
                pst.setString(2, pwd);
                pst.setString(3, email);

                int rows = pst.executeUpdate();
                if (rows > 0) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Registration successful!");
                    this.dispose();
                    new Login((java.awt.Frame) this.getParent(), true).setVisible(true);
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "Registration failed.");
                }
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }//GEN-LAST:event_signUpButtonActionPerformed

    // Open Terms&Conditions JDialog
    private void tncButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tncButtonMouseClicked
        TermsAndConditions tnc = new TermsAndConditions((java.awt.Frame) this.getParent(), true);
        tnc.setLocationRelativeTo(this); // center on Login
        tnc.setVisible(true);
    }//GEN-LAST:event_tncButtonMouseClicked

    // TNC Checkbox Checker
    private void tncCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tncCheckBoxActionPerformed
        if (!tncCheckBox.isSelected()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please agree to Terms & Conditions.");
            return;
            }
    }//GEN-LAST:event_tncCheckBoxActionPerformed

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
                SignUp dialog = new SignUp(new javax.swing.JFrame(), true);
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
    private javax.swing.JLabel CreateAccountLabel;
    private javax.swing.JLabel HelloLabel;
    private javax.swing.JButton SignInButton;
    private javax.swing.JLabel UniFindDesc1;
    private javax.swing.JLabel UniFindDesc2;
    private javax.swing.JLabel UniFindLabel;
    private javax.swing.JLabel UniFindPic;
    private javax.swing.JLabel WCLabel;
    private javax.swing.JButton cancelButton;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JTextField emailTxt;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JPasswordField passwordTxt;
    private javax.swing.JCheckBox showPass;
    private javax.swing.JButton signUpButton;
    private javax.swing.JPanel signupBGPanel;
    private javax.swing.JPanel signupWhiteBG;
    private javax.swing.JLabel tncButton;
    private javax.swing.JCheckBox tncCheckBox;
    private javax.swing.JLabel usernameLabel;
    private javax.swing.JTextField usernameTxt;
    // End of variables declaration//GEN-END:variables
}
