/* Name: Briones, Kristian Drei A   Grade & Section: BSCS-2A 
 * File Title: Login        
 * File Function: Displays Login form of the program */
package unifind;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Login extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Login.class.getName());

    private char defaultEchoChar;
    
    public Login(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        // Save the original echo char of passwordTxt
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

        loginBGPanel = new javax.swing.JPanel();
        passwordTxt = new javax.swing.JPasswordField();
        helloLabel = new javax.swing.JLabel();
        wcLabel = new javax.swing.JLabel();
        UniFindLabel = new javax.swing.JLabel();
        UniFindDesc1 = new javax.swing.JLabel();
        UniFindDesc2 = new javax.swing.JLabel();
        signInLabel = new javax.swing.JLabel();
        usernameTxt = new javax.swing.JTextField();
        usernameLabel = new javax.swing.JLabel();
        forgotPassButton = new javax.swing.JLabel();
        signUpButton = new javax.swing.JButton();
        passwordLabel = new javax.swing.JLabel();
        signInButton = new javax.swing.JButton();
        cancelButton = new javax.swing.JButton();
        showPass = new javax.swing.JCheckBox();
        UniFindPic1 = new javax.swing.JLabel();
        loginWhiteBG = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        loginBGPanel.setBackground(new java.awt.Color(67, 76, 230));
        loginBGPanel.setForeground(new java.awt.Color(0, 0, 0));
        loginBGPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        passwordTxt.setBackground(new java.awt.Color(255, 255, 255));
        passwordTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        passwordTxt.setForeground(new java.awt.Color(0, 0, 0));
        passwordTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        loginBGPanel.add(passwordTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 310, 310, 40));

        helloLabel.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        helloLabel.setForeground(new java.awt.Color(255, 255, 255));
        helloLabel.setText("Hello,");
        loginBGPanel.add(helloLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 68, -1, 14));

        wcLabel.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        wcLabel.setForeground(new java.awt.Color(255, 255, 255));
        wcLabel.setText("welcome back to!");
        loginBGPanel.add(wcLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 90, 200, 20));

        UniFindLabel.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        UniFindLabel.setForeground(new java.awt.Color(255, 255, 255));
        UniFindLabel.setText("UniFind");
        loginBGPanel.add(UniFindLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(135, 285, -1, -1));

        UniFindDesc1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        UniFindDesc1.setForeground(new java.awt.Color(255, 255, 255));
        UniFindDesc1.setText("Stay connected to your belongings with UniFind.");
        loginBGPanel.add(UniFindDesc1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 380, -1, -1));

        UniFindDesc2.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        UniFindDesc2.setForeground(new java.awt.Color(255, 255, 255));
        UniFindDesc2.setText("Don't have an Account? Click the Sign Up button below!");
        loginBGPanel.add(UniFindDesc2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 400, -1, -1));

        signInLabel.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        signInLabel.setForeground(new java.awt.Color(0, 0, 0));
        signInLabel.setText("Sign Into your Account");
        loginBGPanel.add(signInLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 130, 270, -1));

        usernameTxt.setBackground(new java.awt.Color(255, 255, 255));
        usernameTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        usernameTxt.setForeground(new java.awt.Color(0, 0, 0));
        usernameTxt.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        usernameTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        loginBGPanel.add(usernameTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 230, 310, 40));

        usernameLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        usernameLabel.setForeground(new java.awt.Color(0, 0, 0));
        usernameLabel.setText("Username:");
        loginBGPanel.add(usernameLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 210, -1, -1));

        forgotPassButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        forgotPassButton.setForeground(new java.awt.Color(153, 153, 153));
        forgotPassButton.setText("Forgot Password?");
        forgotPassButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        forgotPassButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                forgotPassButtonMouseClicked(evt);
            }
        });
        loginBGPanel.add(forgotPassButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 360, 100, 20));

        signUpButton.setBackground(new java.awt.Color(255, 255, 255));
        signUpButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        signUpButton.setForeground(new java.awt.Color(67, 76, 230));
        signUpButton.setText("Sign Up");
        signUpButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        signUpButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signUpButtonActionPerformed(evt);
            }
        });
        loginBGPanel.add(signUpButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(134, 471, 100, 40));

        passwordLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        passwordLabel.setForeground(new java.awt.Color(0, 0, 0));
        passwordLabel.setText("Password:");
        loginBGPanel.add(passwordLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 290, -1, -1));

        signInButton.setBackground(new java.awt.Color(67, 76, 230));
        signInButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        signInButton.setForeground(new java.awt.Color(255, 255, 255));
        signInButton.setText("Sign In");
        signInButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        signInButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signInButtonActionPerformed(evt);
            }
        });
        loginBGPanel.add(signInButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 410, 100, 40));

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
        loginBGPanel.add(cancelButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 410, 100, 40));

        showPass.setBackground(new java.awt.Color(255, 255, 255));
        showPass.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        showPass.setForeground(new java.awt.Color(153, 153, 153));
        showPass.setText("Show Password?");
        loginBGPanel.add(showPass, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 360, 120, 20));

        UniFindPic1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/MG Medium.png"))); // NOI18N
        loginBGPanel.add(UniFindPic1, new org.netbeans.lib.awtextra.AbsoluteConstraints(129, 171, -1, -1));

        loginWhiteBG.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout loginWhiteBGLayout = new javax.swing.GroupLayout(loginWhiteBG);
        loginWhiteBG.setLayout(loginWhiteBGLayout);
        loginWhiteBGLayout.setHorizontalGroup(
            loginWhiteBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 530, Short.MAX_VALUE)
        );
        loginWhiteBGLayout.setVerticalGroup(
            loginWhiteBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 580, Short.MAX_VALUE)
        );

        loginBGPanel.add(loginWhiteBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 0, 530, 580));

        getContentPane().add(loginBGPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 575));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // To SignUp Page
    private void signUpButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signUpButtonActionPerformed
        SignUp signup = new SignUp((java.awt.Frame) this.getParent(), true);
        this.dispose();
        signup.setVisible(true);
    }//GEN-LAST:event_signUpButtonActionPerformed

    // Login
    private void signInButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signInButtonActionPerformed
        String username = usernameTxt.getText();
        String password = new String(passwordTxt.getPassword());

        // Hardcoded admin login
        if (username.equals("admin") && password.equals("admin123")) {
            JOptionPane.showMessageDialog(this, "Welcome Admin!");
            MainAdmin admin = new MainAdmin();
            this.dispose();
            admin.setVisible(true);
            return;
        }

        // Check database for student users
        try (Connection con = DataBaseConnector.getConnection()) {
            String checkSql = "SELECT * FROM studentinfo WHERE username = ? AND password = ?";
            PreparedStatement pst = con.prepareStatement(checkSql);
            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                int studentID = rs.getInt("StudentID"); 
                JOptionPane.showMessageDialog(this, "Login Success. Welcome " + username);

                // Pass studentId to MainStudent
                MainStudent studentMain = new MainStudent(studentID);
                this.dispose();
                studentMain.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Login Failed. Invalid username or password.");
                usernameTxt.setText("");
                passwordTxt.setText("");
            }

            rs.close();
            pst.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }
    }//GEN-LAST:event_signInButtonActionPerformed

    // Return to GetStarted
    private void cancelButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelButtonActionPerformed
        LandingPage lp = new LandingPage((java.awt.Frame) this.getParent(), true);
        this.dispose();
        lp.setVisible(true);
    }//GEN-LAST:event_cancelButtonActionPerformed

    private void forgotPassButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_forgotPassButtonMouseClicked
        ForgotPassword fp = new ForgotPassword((java.awt.Frame) this.getParent(), true);
        fp.setLocationRelativeTo(this); 
        fp.setVisible(true);
    }//GEN-LAST:event_forgotPassButtonMouseClicked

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
                Login dialog = new Login(new javax.swing.JFrame(), true);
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
    private javax.swing.JLabel UniFindDesc1;
    private javax.swing.JLabel UniFindDesc2;
    private javax.swing.JLabel UniFindLabel;
    private javax.swing.JLabel UniFindPic1;
    private javax.swing.JButton cancelButton;
    private javax.swing.JLabel forgotPassButton;
    private javax.swing.JLabel helloLabel;
    private javax.swing.JPanel loginBGPanel;
    private javax.swing.JPanel loginWhiteBG;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JPasswordField passwordTxt;
    private javax.swing.JCheckBox showPass;
    private javax.swing.JButton signInButton;
    private javax.swing.JLabel signInLabel;
    private javax.swing.JButton signUpButton;
    private javax.swing.JLabel usernameLabel;
    private javax.swing.JTextField usernameTxt;
    private javax.swing.JLabel wcLabel;
    // End of variables declaration//GEN-END:variables

}
