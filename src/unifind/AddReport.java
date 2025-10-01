/* Name: Briones, Kristian Drei A   Grade & Section: BSCS-2A 
 * File Title: AddReport            
 * File Function: Lets the Student add a report into the studentreports table */
package unifind;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class AddReport extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AddReport.class.getName());

    private int studentID;
    
    public AddReport(java.awt.Frame parent, boolean modal) {
        super(parent, modal);      
        initComponents();
        populateComboBoxes();
        this.studentID = -1;  // Default invalid ID
    }

    public AddReport(java.awt.Frame parent, boolean modal, int currentStudentId) {
        super(parent, modal);
        initComponents();
        populateComboBoxes();
        this.studentID = currentStudentId; // Store Current Student ID
    }

    // Populate Date Combo Boxes
    private void populateComboBoxes() {
        // Month
        monthCb.removeAllItems();
        monthCb.addItem("Month");
        String[] months = {"January","February","March","April","May","June",
                           "July","August","September","October","November","December"};
        for (String m : months) {
            monthCb.addItem(m);
        }

        // Date
        dateCb.removeAllItems();
        dateCb.addItem("Date");
        for (int d = 1; d <= 31; d++) {
            dateCb.addItem(String.valueOf(d));
        }

        // Year
        yearCb.removeAllItems();
        yearCb.addItem("Year");
        int currentYear = java.time.Year.now().getValue();
        for (int y = 2000; y <= currentYear; y++) {
            yearCb.addItem(String.valueOf(y));
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        addReportBG = new javax.swing.JPanel();
        itemInformationLabel = new javax.swing.JLabel();
        itemnameLabl = new javax.swing.JLabel();
        itemNameTxt = new javax.swing.JTextField();
        placeLostLabel = new javax.swing.JLabel();
        placeLostTxt = new javax.swing.JTextField();
        confirmButton = new javax.swing.JButton();
        itemDescTxt = new javax.swing.JTextField();
        itemDescLabel = new javax.swing.JLabel();
        yearCb = new javax.swing.JComboBox<>();
        dateCb = new javax.swing.JComboBox<>();
        dateLostLabel = new javax.swing.JLabel();
        monthCb = new javax.swing.JComboBox<>();
        cancelButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        addReportBG.setBackground(new java.awt.Color(255, 255, 255));
        addReportBG.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        itemInformationLabel.setFont(new java.awt.Font("Arial", 1, 28)); // NOI18N
        itemInformationLabel.setForeground(new java.awt.Color(0, 0, 0));
        itemInformationLabel.setText("Lost Item Information");
        addReportBG.add(itemInformationLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, 290, -1));

        itemnameLabl.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        itemnameLabl.setForeground(new java.awt.Color(0, 0, 0));
        itemnameLabl.setText("Item Name:");
        addReportBG.add(itemnameLabl, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, -1, -1));

        itemNameTxt.setBackground(new java.awt.Color(255, 255, 255));
        itemNameTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        itemNameTxt.setForeground(new java.awt.Color(0, 0, 0));
        itemNameTxt.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        itemNameTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        addReportBG.add(itemNameTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 120, 310, 40));

        placeLostLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        placeLostLabel.setForeground(new java.awt.Color(0, 0, 0));
        placeLostLabel.setText("Place Lost");
        addReportBG.add(placeLostLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 260, -1, -1));

        placeLostTxt.setBackground(new java.awt.Color(255, 255, 255));
        placeLostTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        placeLostTxt.setForeground(new java.awt.Color(0, 0, 0));
        placeLostTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        addReportBG.add(placeLostTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 280, 310, 40));

        confirmButton.setBackground(new java.awt.Color(0, 153, 102));
        confirmButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        confirmButton.setForeground(new java.awt.Color(255, 255, 255));
        confirmButton.setText("Confirm");
        confirmButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        confirmButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                confirmButtonActionPerformed(evt);
            }
        });
        addReportBG.add(confirmButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 430, 100, 40));

        itemDescTxt.setBackground(new java.awt.Color(255, 255, 255));
        itemDescTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        itemDescTxt.setForeground(new java.awt.Color(0, 0, 0));
        itemDescTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        addReportBG.add(itemDescTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 200, 310, 40));

        itemDescLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        itemDescLabel.setForeground(new java.awt.Color(0, 0, 0));
        itemDescLabel.setText("Item Description:");
        addReportBG.add(itemDescLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 180, -1, -1));

        yearCb.setBackground(new java.awt.Color(204, 204, 204));
        yearCb.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        yearCb.setForeground(new java.awt.Color(0, 0, 0));
        addReportBG.add(yearCb, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 360, 90, 40));

        dateCb.setBackground(new java.awt.Color(204, 204, 204));
        dateCb.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        dateCb.setForeground(new java.awt.Color(0, 0, 0));
        addReportBG.add(dateCb, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 360, 90, 40));

        dateLostLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        dateLostLabel.setForeground(new java.awt.Color(0, 0, 0));
        dateLostLabel.setText("Date Lost:");
        addReportBG.add(dateLostLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 340, -1, -1));

        monthCb.setBackground(new java.awt.Color(204, 204, 204));
        monthCb.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        monthCb.setForeground(new java.awt.Color(0, 0, 0));
        addReportBG.add(monthCb, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 360, 90, 40));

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
        addReportBG.add(cancelButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 430, 100, 40));

        getContentPane().add(addReportBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 410, 510));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Confirm Button Action
    private void confirmButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confirmButtonActionPerformed
        String itemName = itemNameTxt.getText().trim();
        String description = itemDescTxt.getText().trim();
        String placeLost = placeLostTxt.getText().trim();

        String status = "Lost";

        // Validate mandatory fields
        if (itemName.isEmpty() || description.isEmpty() || placeLost.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill Item Name, Description, and Place Lost.");
            itemNameTxt.requestFocus();
            return;
        }

        // Handle Date Lost
        String dateLost = null;
        if (!monthCb.getSelectedItem().toString().equals("Month") &&
            !dateCb.getSelectedItem().toString().equals("Date") &&
            !yearCb.getSelectedItem().toString().equals("Year")) {

            int year = Integer.parseInt(yearCb.getSelectedItem().toString());
            int month = monthCb.getSelectedIndex(); 
            int day = Integer.parseInt(dateCb.getSelectedItem().toString());

            dateLost = String.format("%d-%02d-%02d", year, month, day);
        }

        // Connect to DB
        try (Connection con = DataBaseConnector.getConnection()) {
            String sql = "INSERT INTO studentreports " +
                         "(ItemName, ItemDesc, PlaceLost, DateLost, ItemStatus, ReportStatus, StudentID) " +
                         "VALUES (?, ?, ?, ?, ?, 'Pending', ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, itemName);
            pst.setString(2, description);
            pst.setString(3, placeLost);

            if (dateLost != null) pst.setDate(4, java.sql.Date.valueOf(dateLost));
            else pst.setNull(4, java.sql.Types.DATE);

            pst.setString(5, status);  // "Lost"
            pst.setInt(6, studentID);   // StudentID

            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Report submitted successfully.");
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error: report not submitted.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }
    }//GEN-LAST:event_confirmButtonActionPerformed

    //Close AddReport JDialog
    private void cancelButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelButtonActionPerformed
        this.dispose(); 
    }//GEN-LAST:event_cancelButtonActionPerformed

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
                AddReport dialog = new AddReport(new javax.swing.JFrame(), true);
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
    private javax.swing.JPanel addReportBG;
    private javax.swing.JButton cancelButton;
    private javax.swing.JButton confirmButton;
    private javax.swing.JComboBox<String> dateCb;
    private javax.swing.JLabel dateLostLabel;
    private javax.swing.JLabel itemDescLabel;
    private javax.swing.JTextField itemDescTxt;
    private javax.swing.JLabel itemInformationLabel;
    private javax.swing.JTextField itemNameTxt;
    private javax.swing.JLabel itemnameLabl;
    private javax.swing.JComboBox<String> monthCb;
    private javax.swing.JLabel placeLostLabel;
    private javax.swing.JTextField placeLostTxt;
    private javax.swing.JComboBox<String> yearCb;
    // End of variables declaration//GEN-END:variables
}
