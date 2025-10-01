/* Name: Briones, Kristian Drei A   Grade & Section: BSCS-2A 
 * File Title: EditItem              
 * File Function: Lets the Admin edit an Item inside the iteminventory table */
package unifind;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class EditItem extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EditItem.class.getName());

    //Variables
    private String itemId; // Class variable
    public boolean isUpdated = false; // Inside EditItem

    public EditItem(java.awt.Frame parent, boolean modal, String itemId, String currentStatus) {
        super(parent, modal);
        initComponents();
        populateComboBoxes();
        this.itemId = itemId;
        loadItemData(itemId, currentStatus); // Pass status
    }
    
    //Populate Combo Boxes
    private void populateComboBoxes() {
        // Lost - Month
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

        // Located - Month
        monthCb1.addItem("Month");
        for (String m : months) {
            monthCb1.addItem(m);
        }

        // Date
        dateCb1.addItem("Date");
        for (int d = 1; d <= 31; d++) {
            dateCb1.addItem(String.valueOf(d));
        }

        // Year
        yearCb1.addItem("Year");
        for (int y = 2000; y <= currentYear; y++) {
            yearCb1.addItem(String.valueOf(y));
        }

        // ---------------- Status ----------------
        statusCb.addItem("Lost");
        statusCb.addItem("Found");
        statusCb.addItem("Retrieved");
    }
    
    // Load Table Data 
    private void loadItemData(String itemId, String currentStatus) {
        String sql = "SELECT ItemName, ItemDesc, PlaceLocated, ItemStatus, DateLost, PlaceLost, DateLocated FROM iteminventory WHERE ItemID=?";

        try (Connection con = DataBaseConnector.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, itemId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                itemNameTxt.setText(rs.getString("ItemName"));
                itemDescTxt.setText(rs.getString("ItemDesc"));
                placeLocTxt.setText(rs.getString("PlaceLocated"));
                placeLostTxt.setText(rs.getString("PlaceLost"));

                // Populate Date Lost
                java.sql.Date dateLost = rs.getDate("DateLost");
                if (dateLost != null) {
                    java.util.Calendar calLost = java.util.Calendar.getInstance();
                    calLost.setTime(dateLost);

                    dateCb.setSelectedItem(String.valueOf(calLost.get(java.util.Calendar.DAY_OF_MONTH)));
                    monthCb.setSelectedIndex(calLost.get(java.util.Calendar.MONTH) + 1);
                    yearCb.setSelectedItem(String.valueOf(calLost.get(java.util.Calendar.YEAR)));
                }

                // Populate Place Located
                placeLocTxt.setText(rs.getString("PlaceLocated"));

                // Populate Date Located
                java.sql.Date dateLocated = rs.getDate("DateLocated");
                if (dateLocated != null) {
                    java.util.Calendar calLocated = java.util.Calendar.getInstance();
                    calLocated.setTime(dateLocated);

                    dateCb1.setSelectedItem(String.valueOf(calLocated.get(java.util.Calendar.DAY_OF_MONTH)));
                    monthCb1.setSelectedIndex(calLocated.get(java.util.Calendar.MONTH) + 1); 
                    yearCb1.setSelectedItem(String.valueOf(calLocated.get(java.util.Calendar.YEAR)));
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading item data: " + e.getMessage());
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
        itemStatusLabel = new javax.swing.JLabel();
        yearCb = new javax.swing.JComboBox<>();
        statusCb = new javax.swing.JComboBox<>();
        dateCb = new javax.swing.JComboBox<>();
        dateLostLabel = new javax.swing.JLabel();
        monthCb = new javax.swing.JComboBox<>();
        placeLocLabel = new javax.swing.JLabel();
        placeLocTxt = new javax.swing.JTextField();
        dateLocLabel = new javax.swing.JLabel();
        monthCb1 = new javax.swing.JComboBox<>();
        dateCb1 = new javax.swing.JComboBox<>();
        yearCb1 = new javax.swing.JComboBox<>();
        cancelButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        itemInformationLabel.setFont(new java.awt.Font("Arial", 1, 28)); // NOI18N
        itemInformationLabel.setForeground(new java.awt.Color(0, 0, 0));
        itemInformationLabel.setText("Edit Item Information");
        jPanel2.add(itemInformationLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 40, -1, -1));

        itemnameLabl.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        itemnameLabl.setForeground(new java.awt.Color(0, 0, 0));
        itemnameLabl.setText("Item Name:");
        jPanel2.add(itemnameLabl, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 90, -1, -1));

        itemNameTxt.setBackground(new java.awt.Color(255, 255, 255));
        itemNameTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        itemNameTxt.setForeground(new java.awt.Color(0, 0, 0));
        itemNameTxt.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        itemNameTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        jPanel2.add(itemNameTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 110, 310, 40));

        placeLostLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        placeLostLabel.setForeground(new java.awt.Color(0, 0, 0));
        placeLostLabel.setText("Place Lost");
        jPanel2.add(placeLostLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 170, -1, -1));

        placeLostTxt.setBackground(new java.awt.Color(255, 255, 255));
        placeLostTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        placeLostTxt.setForeground(new java.awt.Color(0, 0, 0));
        placeLostTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        jPanel2.add(placeLostTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 190, 310, 40));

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
        jPanel2.add(confirmButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 420, 110, 40));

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
        jPanel2.add(deleteButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 420, 110, 40));

        itemDescTxt.setBackground(new java.awt.Color(255, 255, 255));
        itemDescTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        itemDescTxt.setForeground(new java.awt.Color(0, 0, 0));
        itemDescTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        jPanel2.add(itemDescTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 110, 310, 40));

        itemDescLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        itemDescLabel.setForeground(new java.awt.Color(0, 0, 0));
        itemDescLabel.setText("Item Description:");
        jPanel2.add(itemDescLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 90, -1, -1));

        itemStatusLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        itemStatusLabel.setForeground(new java.awt.Color(0, 0, 0));
        itemStatusLabel.setText("Item Status:");
        jPanel2.add(itemStatusLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 340, -1, -1));

        yearCb.setBackground(new java.awt.Color(204, 204, 204));
        yearCb.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        yearCb.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(yearCb, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 280, 90, 40));

        statusCb.setBackground(new java.awt.Color(204, 204, 204));
        statusCb.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        statusCb.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(statusCb, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 360, 310, 40));

        dateCb.setBackground(new java.awt.Color(204, 204, 204));
        dateCb.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        dateCb.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(dateCb, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 280, 90, 40));

        dateLostLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        dateLostLabel.setForeground(new java.awt.Color(0, 0, 0));
        dateLostLabel.setText("Date Lost:");
        jPanel2.add(dateLostLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 260, -1, -1));

        monthCb.setBackground(new java.awt.Color(204, 204, 204));
        monthCb.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        monthCb.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(monthCb, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 280, 90, 40));

        placeLocLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        placeLocLabel.setForeground(new java.awt.Color(0, 0, 0));
        placeLocLabel.setText("Place Located");
        jPanel2.add(placeLocLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 170, -1, -1));

        placeLocTxt.setBackground(new java.awt.Color(255, 255, 255));
        placeLocTxt.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        placeLocTxt.setForeground(new java.awt.Color(0, 0, 0));
        placeLocTxt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 76, 230), 2, true));
        jPanel2.add(placeLocTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 190, 310, 40));

        dateLocLabel.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        dateLocLabel.setForeground(new java.awt.Color(0, 0, 0));
        dateLocLabel.setText("Date Located:");
        jPanel2.add(dateLocLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 260, -1, -1));

        monthCb1.setBackground(new java.awt.Color(204, 204, 204));
        monthCb1.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        monthCb1.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(monthCb1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 280, 90, 40));

        dateCb1.setBackground(new java.awt.Color(204, 204, 204));
        dateCb1.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        dateCb1.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(dateCb1, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 280, 90, 40));

        yearCb1.setBackground(new java.awt.Color(204, 204, 204));
        yearCb1.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        yearCb1.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(yearCb1, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 280, 90, 40));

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
        jPanel2.add(cancelButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 420, 110, 40));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 750, 500));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void confirmButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confirmButtonActionPerformed
        String itemName = itemNameTxt.getText().trim();
        String description = itemDescTxt.getText().trim();
        String placeLost = placeLostTxt.getText().trim();
        String placeLocated = placeLocTxt.getText().trim();
        String status = statusCb.getSelectedItem().toString();

        // Validate mandatory fields
        if (itemName.isEmpty() || status.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields properly.");
            return;
        }

        // Date Lost 
        String dateLost = null;
        if (!monthCb.getSelectedItem().toString().equals("Month") &&
            !dateCb.getSelectedItem().toString().equals("Date") &&
            !yearCb.getSelectedItem().toString().equals("Year")) {

            int monthIndex = monthCb.getSelectedIndex(); // 1 = January
            dateLost = String.format("%s-%02d-%02d", 
                yearCb.getSelectedItem().toString(),
                monthIndex,
                Integer.parseInt(dateCb.getSelectedItem().toString()));
        } else if (!(monthCb.getSelectedItem().equals("Month") &&
                     dateCb.getSelectedItem().equals("Date") &&
                     yearCb.getSelectedItem().equals("Year"))) {
            JOptionPane.showMessageDialog(this, "Please complete Date Lost or leave it blank.");
            return;
        }

        // Date Located 
        String dateLocated = null;
        if (!monthCb1.getSelectedItem().toString().equals("Month") &&
            !dateCb1.getSelectedItem().toString().equals("Date") &&
            !yearCb1.getSelectedItem().toString().equals("Year")) {

            int monthIndex2 = monthCb1.getSelectedIndex(); // 1 = January
            dateLocated = String.format("%s-%02d-%02d", 
                yearCb1.getSelectedItem().toString(),
                monthIndex2,
                Integer.parseInt(dateCb1.getSelectedItem().toString()));
        } else if (!(monthCb1.getSelectedItem().equals("Month") &&
                     dateCb1.getSelectedItem().equals("Date") &&
                     yearCb1.getSelectedItem().equals("Year"))) {
            JOptionPane.showMessageDialog(this, "Please complete Date Located or leave it blank.");
            return;
        }

        boolean hasLost = !placeLost.isEmpty() || dateLost != null;
        boolean hasLocated = !placeLocated.isEmpty() || dateLocated != null;

        if (!hasLost && !hasLocated) {
            JOptionPane.showMessageDialog(this, "Please provide at least Lost or Located details (date/place).");
            return;
        }

        // Database Update 
        try (Connection con = DataBaseConnector.getConnection()) {
            String sql = "UPDATE iteminventory " +
                         "SET ItemName=?, ItemDesc=?, PlaceLost=?, DateLost=?, PlaceLocated=?, DateLocated=?, ItemStatus=? " +
                         "WHERE ItemID=?";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, itemName);
            pst.setString(2, description);

            // Place Lost + Date Lost
            pst.setString(3, placeLost.isEmpty() ? null : placeLost);
            if (dateLost != null) {
                pst.setDate(4, java.sql.Date.valueOf(dateLost));
            } else {
                pst.setNull(4, java.sql.Types.DATE);
            }

            // Place Located + Date Located
            pst.setString(5, placeLocated.isEmpty() ? null : placeLocated);
            if (dateLocated != null) {
                pst.setDate(6, java.sql.Date.valueOf(dateLocated));
            } else {
                pst.setNull(6, java.sql.Types.DATE);
            }

            pst.setString(7, status);
            pst.setString(8, itemId);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Item successfully updated.");
                isUpdated = true; // for refreshing the main table
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error: item not updated.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }
    }//GEN-LAST:event_confirmButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this, 
        "Are you sure you want to delete this item?", 
        "Confirm Delete", 
        JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection con = DataBaseConnector.getConnection()) {
                String sql = "DELETE FROM iteminventory WHERE ItemID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, itemId);

                int rows = pst.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Item successfully deleted.");
                    isUpdated = true; // so main table refreshes
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Error: item not deleted.");
                }

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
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

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                EditItem dialog = new EditItem(new javax.swing.JFrame(), true, "1", "Found");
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
    private javax.swing.JButton cancelButton;
    private javax.swing.JButton confirmButton;
    private javax.swing.JComboBox<String> dateCb;
    private javax.swing.JComboBox<String> dateCb1;
    private javax.swing.JLabel dateLocLabel;
    private javax.swing.JLabel dateLostLabel;
    private javax.swing.JButton deleteButton;
    private javax.swing.JLabel itemDescLabel;
    private javax.swing.JTextField itemDescTxt;
    private javax.swing.JLabel itemInformationLabel;
    private javax.swing.JTextField itemNameTxt;
    private javax.swing.JLabel itemStatusLabel;
    private javax.swing.JLabel itemnameLabl;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JComboBox<String> monthCb;
    private javax.swing.JComboBox<String> monthCb1;
    private javax.swing.JLabel placeLocLabel;
    private javax.swing.JTextField placeLocTxt;
    private javax.swing.JLabel placeLostLabel;
    private javax.swing.JTextField placeLostTxt;
    private javax.swing.JComboBox<String> statusCb;
    private javax.swing.JComboBox<String> yearCb;
    private javax.swing.JComboBox<String> yearCb1;
    // End of variables declaration//GEN-END:variables
}
