/* Name: Briones, Kristian Drei A   Grade & Section: BSCS-2A 
 * File Title: EditReport              
 * File Function: Lets the Student edit an Report inside the studentreports table */
package unifind;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.ResultSet;


public class EditReport extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EditReport.class.getName());

    //VAriables
    private int reportID;
    private int studentID; 

    public EditReport(java.awt.Frame parent, boolean modal, int studentID, int reportID) {
        super(parent, modal);
        initComponents();
        this.reportID = reportID;
        this.studentID = studentID;
        populateComboBoxes(); 
        loadReportData();     
    }
       
    // Populate Combo Boxes
    private void populateComboBoxes() {
        // Month
        monthCb.addItem("Month");
        String[] months = {"January","February","March","April","May","June",
                           "July","August","September","October","November","December"};
        for (String m : months) {
            monthCb.addItem(m);
        }

        // Date
        dateCb.addItem("Date");
        for (int d = 1; d <= 31; d++) {
            dateCb.addItem(String.valueOf(d));
        }

        // Year
        yearCb.addItem("Year");
        int currentYear = java.time.Year.now().getValue();
        for (int y = 2000; y <= currentYear; y++) {
            yearCb.addItem(String.valueOf(y));
        }
    }
    
    // Load Report Data
    private void loadReportData() {
        String sql = "SELECT ItemName, ItemDesc, PlaceLost, DateLost FROM studentreports WHERE ReportID = ? AND StudentID = ?";
        try (Connection con = DataBaseConnector.getConnection();
        PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, reportID);
            pst.setInt(2, studentID);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    itemNameTxt.setText(rs.getString("ItemName"));
                    itemDescTxt.setText(rs.getString("ItemDesc"));
                    placeLostTxt.setText(rs.getString("PlaceLost"));

                    java.sql.Date lostDate = rs.getDate("DateLost");
                    if (lostDate != null) {
                        java.util.Calendar cal = java.util.Calendar.getInstance();
                        cal.setTime(lostDate);

                        yearCb.setSelectedItem(String.valueOf(cal.get(java.util.Calendar.YEAR)));
                        monthCb.setSelectedIndex(cal.get(java.util.Calendar.MONTH) + 1); // +1 because first item is "Month"
                        dateCb.setSelectedItem(String.valueOf(cal.get(java.util.Calendar.DAY_OF_MONTH)));
                    } else {
                        yearCb.setSelectedIndex(0);   // "Year"
                        monthCb.setSelectedIndex(0);  // "Month"
                        dateCb.setSelectedIndex(0);   // "Date"
                    }
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading report: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        itemInformationLabel = new javax.swing.JLabel();
        itemnameLabl = new javax.swing.JLabel();
        itemNameTxt = new javax.swing.JTextField();
        placeLostLabel = new javax.swing.JLabel();
        placeLostTxt = new javax.swing.JTextField();
        confirmButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        itemDescTxt = new javax.swing.JTextField();
        itemDescLabel = new javax.swing.JLabel();
        yearCb = new javax.swing.JComboBox<>();
        dateCb = new javax.swing.JComboBox<>();
        dateLostLabel = new javax.swing.JLabel();
        monthCb = new javax.swing.JComboBox<>();
        cancelButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        itemInformationLabel.setFont(new java.awt.Font("Arial", 1, 28)); // NOI18N
        itemInformationLabel.setForeground(new java.awt.Color(0, 0, 0));
        itemInformationLabel.setText("Edit Item Information");
        jPanel2.add(itemInformationLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, 290, -1));

        itemnameLabl.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        itemnameLabl.setForeground(new java.awt.Color(0, 0, 0));
        itemnameLabl.setText("Item Name:");
        jPanel2.add(itemnameLabl, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, -1, -1));

        itemNameTxt.setBackground(new java.awt.Color(255, 255, 255));
        itemNameTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        itemNameTxt.setForeground(new java.awt.Color(0, 0, 0));
        itemNameTxt.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        itemNameTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        jPanel2.add(itemNameTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 120, 310, 40));

        placeLostLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        placeLostLabel.setForeground(new java.awt.Color(0, 0, 0));
        placeLostLabel.setText("Place Lost");
        jPanel2.add(placeLostLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 260, -1, -1));

        placeLostTxt.setBackground(new java.awt.Color(255, 255, 255));
        placeLostTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        placeLostTxt.setForeground(new java.awt.Color(0, 0, 0));
        placeLostTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        jPanel2.add(placeLostTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 280, 310, 40));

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
        jPanel2.add(confirmButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 430, 90, 40));

        deleteButton.setBackground(new java.awt.Color(153, 0, 0));
        deleteButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        deleteButton.setForeground(new java.awt.Color(255, 255, 255));
        deleteButton.setText("Delete");
        deleteButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });
        jPanel2.add(deleteButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 430, 90, 40));

        itemDescTxt.setBackground(new java.awt.Color(255, 255, 255));
        itemDescTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        itemDescTxt.setForeground(new java.awt.Color(0, 0, 0));
        itemDescTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        jPanel2.add(itemDescTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 200, 310, 40));

        itemDescLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        itemDescLabel.setForeground(new java.awt.Color(0, 0, 0));
        itemDescLabel.setText("Item Description:");
        jPanel2.add(itemDescLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 180, -1, -1));

        yearCb.setBackground(new java.awt.Color(204, 204, 204));
        yearCb.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        yearCb.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(yearCb, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 360, 90, 40));

        dateCb.setBackground(new java.awt.Color(204, 204, 204));
        dateCb.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        dateCb.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(dateCb, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 360, 90, 40));

        dateLostLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        dateLostLabel.setForeground(new java.awt.Color(0, 0, 0));
        dateLostLabel.setText("Date Lost:");
        jPanel2.add(dateLostLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 340, -1, -1));

        monthCb.setBackground(new java.awt.Color(204, 204, 204));
        monthCb.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        monthCb.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(monthCb, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 360, 90, 40));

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
        jPanel2.add(cancelButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 430, 90, 40));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 410, 510));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void confirmButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confirmButtonActionPerformed
        String itemName = itemNameTxt.getText().trim();
        String description = itemDescTxt.getText().trim();
        String placeLost = placeLostTxt.getText().trim();

        // Validate required fields
        if (itemName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields properly.");
            return;
        }

        // Build DateLost from combo boxes if selected
        String dateLost = null;
        if (!monthCb.getSelectedItem().toString().equals("Month") &&
            !dateCb.getSelectedItem().toString().equals("Date") &&
            !yearCb.getSelectedItem().toString().equals("Year")) {

            int monthIndex = monthCb.getSelectedIndex(); // January = 1
            dateLost = String.format("%s-%02d-%02d",
                                     yearCb.getSelectedItem().toString(),
                                     monthIndex,
                                     Integer.parseInt(dateCb.getSelectedItem().toString()));
        }

        try (Connection con = DataBaseConnector.getConnection()) {
            String sql = "UPDATE studentreports SET ItemName = ?, ItemDesc = ?, PlaceLost = ?, DateLost = ? WHERE ReportID = ? AND StudentID = ?";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, itemName);
            pst.setString(2, description);
            pst.setString(3, placeLost);
            if (dateLost != null) pst.setDate(4, java.sql.Date.valueOf(dateLost));
            else pst.setNull(4, java.sql.Types.DATE);
            pst.setInt(5, reportID);
            pst.setInt(6, studentID);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Report updated successfully.");
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error: report not updated.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_confirmButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this report?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection con = DataBaseConnector.getConnection()) {
                String sql = "DELETE FROM studentreports WHERE ReportID = ? AND StudentID = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, reportID);
                pst.setInt(2, studentID);

                int rows = pst.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Report deleted successfully.");
                    this.dispose(); // Close dialog after deletion
                } else {
                    JOptionPane.showMessageDialog(this, "Error: report not deleted.");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_deleteButtonActionPerformed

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

        java.awt.EventQueue.invokeLater(() -> {
            int studentID = 1;  
            int reportID = 1;   

            EditReport dialog = new EditReport(new javax.swing.JFrame(), true, studentID, reportID);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cancelButton;
    private javax.swing.JButton confirmButton;
    private javax.swing.JComboBox<String> dateCb;
    private javax.swing.JLabel dateLostLabel;
    private javax.swing.JButton deleteButton;
    private javax.swing.JLabel itemDescLabel;
    private javax.swing.JTextField itemDescTxt;
    private javax.swing.JLabel itemInformationLabel;
    private javax.swing.JTextField itemNameTxt;
    private javax.swing.JLabel itemnameLabl;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JComboBox<String> monthCb;
    private javax.swing.JLabel placeLostLabel;
    private javax.swing.JTextField placeLostTxt;
    private javax.swing.JComboBox<String> yearCb;
    // End of variables declaration//GEN-END:variables
}
