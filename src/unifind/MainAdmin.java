/* Name: Briones, Kristian Drei A   Grade & Section: BSCS-2A 
 * File Title: MainAdmin    
 * File Function: Displays Admin Home Page of the program */
package unifind;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class MainAdmin extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainAdmin.class.getName());

    public MainAdmin() {
        initComponents();
        
        //Load Inventory
        loadInventoryData();
        loadPendingReportsData();
        
        // Inventory Filters
        searchBar.addActionListener(evt -> filterInventoryTable());
        statusFilter.addActionListener(evt -> filterInventoryTable());
        timeAddedFilter.addActionListener(evt -> filterInventoryTable());
        
        // PR Filters
        PRsearchBar.addActionListener(evt -> filterPendingReportsTable());
        PRstatusFilter.addActionListener(evt -> filterPendingReportsTable());
        PRtimeAddedFilter.addActionListener(evt -> filterPendingReportsTable());
    }
    
    // Load data from the database (iteminventory table) into the Inventory Table
    private void loadInventoryData() {
        try (Connection con = DataBaseConnector.getConnection()) {
            String sql = "SELECT ItemID, ItemName, ItemDesc, DateLost, DateLocated, " +
                         "PlaceLost, PlaceLocated, ItemStatus FROM ItemInventory";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) InventoryTable.getModel();
            model.setRowCount(0); // clear old data

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("ItemID"),
                    rs.getString("ItemName"),
                    rs.getString("ItemDesc"),
                    rs.getString("DateLost"),
                    rs.getString("DateLocated"),
                    rs.getString("PlaceLost"),
                    rs.getString("PlaceLocated"),
                    rs.getString("ItemStatus")
                };
                model.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading inventory: " + e.getMessage());
        }
    }

    // Filter inventory data (search bar, combo boxes(date, status))
    private void filterInventoryTable() {
        String query = searchBar.getText().trim().toLowerCase();
        String status = statusFilter.getSelectedItem().toString();
        String timeOrder = timeAddedFilter.getSelectedItem().toString();

        DefaultTableModel model = (DefaultTableModel) InventoryTable.getModel();
        model.setRowCount(0); // Clear existing rows

        // Base SQL
        String sql = "SELECT ItemID, ItemName, ItemDesc, DateLost, DateLocated, PlaceLost, PlaceLocated, ItemStatus " +
                     "FROM iteminventory WHERE " +
                     "(LOWER(ItemName) LIKE ? OR LOWER(ItemDesc) LIKE ? OR LOWER(PlaceLost) LIKE ? OR LOWER(PlaceLocated) LIKE ?)";

        // Add status filter if not default
        if (!status.equals("Status")) {
            sql += " AND ItemStatus = ?";
        }

        // Add order by for time added
        if (timeOrder.equals("Latest")) {
            sql += " ORDER BY DateLocated DESC";
        } else if (timeOrder.equals("Oldest")) {
            sql += " ORDER BY DateLocated ASC";
        }

        try (Connection con = DataBaseConnector.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            int paramIndex = 1;
            String likeQuery = "%" + query + "%";

            // Search params (4x LIKE)
            pst.setString(paramIndex++, likeQuery); // ItemName
            pst.setString(paramIndex++, likeQuery); // ItemDesc
            pst.setString(paramIndex++, likeQuery); // PlaceLost
            pst.setString(paramIndex++, likeQuery); // PlaceLocated

            // Status filter if applied
            if (!status.equals("Status")) {
                pst.setString(paramIndex++, status);
            }

            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Object[] row = {
                        rs.getInt("ItemID"),
                        rs.getString("ItemName"),
                        rs.getString("ItemDesc"),
                        rs.getDate("DateLost"),
                        rs.getDate("DateLocated"),
                        rs.getString("PlaceLost"),
                        rs.getString("PlaceLocated"),
                        rs.getString("ItemStatus")
                    };
                    model.addRow(row);
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error filtering inventory: " + e.getMessage());
            logger.severe("Error filtering inventory: " + e.getMessage());
        }
    }
    
    // Load data from the database (studentreports table) into the Pending Reports Table
    private void loadPendingReportsData() {
        try (Connection con = DataBaseConnector.getConnection()) {
            String sql = "SELECT ReportID, StudentID, ItemName, ItemDesc, DateLost, PlaceLost, ReportStatus FROM StudentReports";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) PRInventoryTable.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("ReportID"),
                    rs.getString("StudentID"),
                    rs.getString("ItemName"),
                    rs.getString("ItemDesc"),
                    rs.getDate("DateLost"),
                    rs.getString("PlaceLost"),
                    rs.getString("ReportStatus")
                };
                model.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading pending reports: " + e.getMessage());
            logger.severe("Error loading pending reports: " + e.getMessage());
        }
    }
    
    // Filter reports data (search bar, combo boxes(date, status))
    private void filterPendingReportsTable() {
        String query = PRsearchBar.getText().trim().toLowerCase();
        String status = PRstatusFilter.getSelectedItem().toString();
        String timeOrder = PRtimeAddedFilter.getSelectedItem().toString();

        DefaultTableModel model = (DefaultTableModel) PRInventoryTable.getModel();
        model.setRowCount(0); // Clear existing rows

        String sql = "SELECT ReportID, StudentID, ItemName, ItemDesc, DateLost, PlaceLost, ReportStatus " +
                     "FROM StudentReports WHERE " +
                     "(LOWER(StudentID) LIKE ? OR LOWER(ItemName) LIKE ? OR LOWER(ItemDesc) LIKE ? OR LOWER(PlaceLost) LIKE ?)";

        if (!status.equals("Status")) {
            sql += " AND ReportStatus = ?";
        }

        if (timeOrder.equals("Latest")) {
            sql += " ORDER BY DateLost DESC";
        } else if (timeOrder.equals("Oldest")) {
            sql += " ORDER BY DateLost ASC";
        }

        try (Connection con = DataBaseConnector.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            int paramIndex = 1;
            String likeQuery = "%" + query + "%";

            // Search params
            pst.setString(paramIndex++, likeQuery); // StudentID
            pst.setString(paramIndex++, likeQuery); // ItemName
            pst.setString(paramIndex++, likeQuery); // ItemDesc
            pst.setString(paramIndex++, likeQuery); // PlaceLost

            if (!status.equals("Status")) {
                pst.setString(paramIndex++, status);
            }

            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Object[] row = {
                        rs.getInt("ReportID"),
                        rs.getString("StudentID"),
                        rs.getString("ItemName"),
                        rs.getString("ItemDesc"),
                        rs.getDate("DateLost"),
                        rs.getString("PlaceLost"),
                        rs.getString("ReportStatus")
                    };
                    model.addRow(row);
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error filtering pending reports: " + e.getMessage());
            logger.severe("Error filtering pending reports: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        TabbeddPane = new javax.swing.JTabbedPane();
        Inventory = new javax.swing.JPanel();
        TablePane = new javax.swing.JScrollPane();
        InventoryTable = new javax.swing.JTable();
        statusFilter = new javax.swing.JComboBox<>();
        searchLabel = new javax.swing.JLabel();
        timeAddedFilter = new javax.swing.JComboBox<>();
        sortByLabel = new javax.swing.JLabel();
        searchBar = new javax.swing.JTextField();
        editItem = new javax.swing.JButton();
        addItem = new javax.swing.JButton();
        Pending_Reports = new javax.swing.JPanel();
        TablePane1 = new javax.swing.JScrollPane();
        PRInventoryTable = new javax.swing.JTable();
        PRstatusFilter = new javax.swing.JComboBox<>();
        PRsearchLabel = new javax.swing.JLabel();
        PRtimeAddedFilter = new javax.swing.JComboBox<>();
        PRsortByLabel = new javax.swing.JLabel();
        PRsearchBar = new javax.swing.JTextField();
        PRrejectItem = new javax.swing.JButton();
        PRapproveItem = new javax.swing.JButton();
        UniFindLabel = new javax.swing.JLabel();
        UniFIndLogo = new javax.swing.JLabel();
        helpButton = new javax.swing.JLabel();
        logoutButton = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(67, 76, 230));
        jPanel3.setForeground(new java.awt.Color(51, 51, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TabbeddPane.setForeground(new java.awt.Color(153, 153, 153));
        TabbeddPane.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N

        Inventory.setBackground(new java.awt.Color(255, 255, 255));
        Inventory.setPreferredSize(new java.awt.Dimension(1000, 460));
        Inventory.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        InventoryTable.setBackground(new java.awt.Color(204, 204, 204));
        InventoryTable.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        InventoryTable.setForeground(new java.awt.Color(0, 0, 0));
        InventoryTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item ID", "Item Name", "Item Description", "Date Lost", "Date Located", "Place Lost", "PLace Located", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                true, true, true, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TablePane.setViewportView(InventoryTable);
        if (InventoryTable.getColumnModel().getColumnCount() > 0) {
            InventoryTable.getColumnModel().getColumn(0).setPreferredWidth(5);
        }

        Inventory.add(TablePane, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 980, 390));

        statusFilter.setBackground(new java.awt.Color(204, 204, 204));
        statusFilter.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        statusFilter.setForeground(new java.awt.Color(0, 0, 0));
        statusFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Status", "Lost", "Found", "Retrieved", " " }));
        Inventory.add(statusFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 20, 120, 40));

        searchLabel.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        searchLabel.setForeground(new java.awt.Color(0, 0, 0));
        searchLabel.setText("Search:");
        Inventory.add(searchLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        timeAddedFilter.setBackground(new java.awt.Color(204, 204, 204));
        timeAddedFilter.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        timeAddedFilter.setForeground(new java.awt.Color(0, 0, 0));
        timeAddedFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Date Added", "Latest", "Oldest", " " }));
        Inventory.add(timeAddedFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 20, 120, 40));

        sortByLabel.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        sortByLabel.setForeground(new java.awt.Color(0, 0, 0));
        sortByLabel.setText("Sort By:");
        Inventory.add(sortByLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 30, -1, -1));

        searchBar.setBackground(new java.awt.Color(204, 204, 204));
        Inventory.add(searchBar, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, 330, 40));

        editItem.setBackground(new java.awt.Color(67, 76, 230));
        editItem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        editItem.setForeground(new java.awt.Color(255, 255, 255));
        editItem.setText("Edit Item");
        editItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editItemActionPerformed(evt);
            }
        });
        Inventory.add(editItem, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 20, 115, 40));

        addItem.setBackground(new java.awt.Color(67, 76, 230));
        addItem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        addItem.setForeground(new java.awt.Color(255, 255, 255));
        addItem.setText("Add Item");
        addItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addItemActionPerformed(evt);
            }
        });
        Inventory.add(addItem, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 20, 115, 40));

        TabbeddPane.addTab("Inventory", Inventory);

        Pending_Reports.setBackground(new java.awt.Color(255, 255, 255));
        Pending_Reports.setPreferredSize(new java.awt.Dimension(1000, 460));
        Pending_Reports.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        PRInventoryTable.setBackground(new java.awt.Color(204, 204, 204));
        PRInventoryTable.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        PRInventoryTable.setForeground(new java.awt.Color(0, 0, 0));
        PRInventoryTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Report ID", "Student ID", "Item Name", "Item Description", "Date Lost", "Place Lost", "Report Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TablePane1.setViewportView(PRInventoryTable);
        if (PRInventoryTable.getColumnModel().getColumnCount() > 0) {
            PRInventoryTable.getColumnModel().getColumn(0).setPreferredWidth(5);
            PRInventoryTable.getColumnModel().getColumn(1).setPreferredWidth(10);
        }

        Pending_Reports.add(TablePane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 980, 390));

        PRstatusFilter.setBackground(new java.awt.Color(204, 204, 204));
        PRstatusFilter.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        PRstatusFilter.setForeground(new java.awt.Color(0, 0, 0));
        PRstatusFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Status", "Pending", "Approved", "Rejected" }));
        Pending_Reports.add(PRstatusFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 20, 120, 40));

        PRsearchLabel.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        PRsearchLabel.setForeground(new java.awt.Color(0, 0, 0));
        PRsearchLabel.setText("Search:");
        Pending_Reports.add(PRsearchLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        PRtimeAddedFilter.setBackground(new java.awt.Color(204, 204, 204));
        PRtimeAddedFilter.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        PRtimeAddedFilter.setForeground(new java.awt.Color(0, 0, 0));
        PRtimeAddedFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Date Added", "Latest", "Oldest", " " }));
        Pending_Reports.add(PRtimeAddedFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 20, 120, 40));

        PRsortByLabel.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        PRsortByLabel.setForeground(new java.awt.Color(0, 0, 0));
        PRsortByLabel.setText("Sort By:");
        Pending_Reports.add(PRsortByLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 30, -1, -1));

        PRsearchBar.setBackground(new java.awt.Color(204, 204, 204));
        Pending_Reports.add(PRsearchBar, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, 330, 40));

        PRrejectItem.setBackground(new java.awt.Color(153, 0, 0));
        PRrejectItem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        PRrejectItem.setForeground(new java.awt.Color(255, 255, 255));
        PRrejectItem.setText("Reject");
        PRrejectItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PRrejectItemActionPerformed(evt);
            }
        });
        Pending_Reports.add(PRrejectItem, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 20, 115, 40));

        PRapproveItem.setBackground(new java.awt.Color(0, 153, 102));
        PRapproveItem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        PRapproveItem.setForeground(new java.awt.Color(255, 255, 255));
        PRapproveItem.setText("Approve");
        PRapproveItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PRapproveItemActionPerformed(evt);
            }
        });
        Pending_Reports.add(PRapproveItem, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 20, 115, 40));

        TabbeddPane.addTab("Pending Reports", Pending_Reports);

        jPanel3.add(TabbeddPane, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 74, 1000, 510));

        UniFindLabel.setFont(new java.awt.Font("Arial Black", 1, 18)); // NOI18N
        UniFindLabel.setForeground(new java.awt.Color(255, 255, 255));
        UniFindLabel.setText("UniFind");
        jPanel3.add(UniFindLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 30, -1, 20));

        UniFIndLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/MG Small.png"))); // NOI18N
        jPanel3.add(UniFIndLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        helpButton.setFont(new java.awt.Font("Arial Black", 1, 16)); // NOI18N
        helpButton.setForeground(new java.awt.Color(255, 255, 255));
        helpButton.setText("Help");
        helpButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        helpButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                helpButtonMouseClicked(evt);
            }
        });
        jPanel3.add(helpButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 40, 50, 20));

        logoutButton.setFont(new java.awt.Font("Arial Black", 1, 16)); // NOI18N
        logoutButton.setForeground(new java.awt.Color(255, 255, 255));
        logoutButton.setText("Logout");
        logoutButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        logoutButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logoutButtonMouseClicked(evt);
            }
        });
        jPanel3.add(logoutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(910, 40, 70, 20));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 580));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Open AddItem Jdialog
    private void addItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addItemActionPerformed
        AddItem ai = new AddItem(this, true);
        ai.setLocationRelativeTo(this);
        ai.setVisible(true);

        // Reset search bar and reload table
        searchBar.setText("");
        loadInventoryData();
    }//GEN-LAST:event_addItemActionPerformed

    // Open EditItem Jdialog
    private void editItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editItemActionPerformed
        int selectedRow = InventoryTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an item to edit.");
            return;
        }
        // Get values from the table
        String itemId = String.valueOf(InventoryTable.getValueAt(selectedRow, 0)); 
        String status = String.valueOf(InventoryTable.getValueAt(selectedRow, 5)); 

        // Open the EditItem dialog
        EditItem editDialog = new EditItem(this, true, itemId, status);
        editDialog.setLocationRelativeTo(this);
        editDialog.setVisible(true);

        // After closing the dialog, refresh the table
        loadInventoryData();
    }//GEN-LAST:event_editItemActionPerformed

    // Reject report
    private void PRrejectItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PRrejectItemActionPerformed
        int selectedRow = PRInventoryTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a report to reject.");
            return;
        }

        int reportID = (int) PRInventoryTable.getValueAt(selectedRow, 0);

        try (Connection con = DataBaseConnector.getConnection()) {
            String updateReport = "UPDATE StudentReports SET ReportStatus = 'Rejected' WHERE ReportID = ?";
            try (PreparedStatement pst = con.prepareStatement(updateReport)) {
                pst.setInt(1, reportID);
                pst.executeUpdate();
            }
            JOptionPane.showMessageDialog(this, "Report rejected.");
            loadPendingReportsData();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error rejecting report: " + e.getMessage());
            logger.severe("Error rejecting report: " + e.getMessage());
        }
    }//GEN-LAST:event_PRrejectItemActionPerformed

    // Approve report
    private void PRapproveItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PRapproveItemActionPerformed
        int selectedRow = PRInventoryTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a report to approve.");
            return;
        }

        int reportID = (int) PRInventoryTable.getValueAt(selectedRow, 0);
        String itemName = (String) PRInventoryTable.getValueAt(selectedRow, 2);
        String itemDesc = (String) PRInventoryTable.getValueAt(selectedRow, 3);
        java.sql.Date dateLost = (java.sql.Date) PRInventoryTable.getValueAt(selectedRow, 4);
        String placeLost = (String) PRInventoryTable.getValueAt(selectedRow, 5);

        try (Connection con = DataBaseConnector.getConnection()) {
            con.setAutoCommit(false);

            String insertInventory = "INSERT INTO ItemInventory " +
                                     "(ItemName, ItemDesc, DateLost, PlaceLost, DateLocated, ItemStatus) " +
                                     "VALUES (?, ?, ?, ?, NULL, ?)";
            try (PreparedStatement pst = con.prepareStatement(insertInventory)) {
                pst.setString(1, itemName);
                pst.setString(2, itemDesc);
                pst.setDate(3, dateLost);      
                pst.setString(4, placeLost);
                pst.setString(5, "Lost");      
                pst.executeUpdate();
            }

            // Update report status to Approved
            String updateReport = "UPDATE StudentReports SET ReportStatus = 'Approved' WHERE ReportID = ?";
            try (PreparedStatement pst = con.prepareStatement(updateReport)) {
                pst.setInt(1, reportID);
                pst.executeUpdate();
            }

            con.commit();
            JOptionPane.showMessageDialog(this, "Report approved and added to inventory.");
            loadPendingReportsData();
            loadInventoryData();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error approving report: " + e.getMessage());
            logger.severe("Error approving report: " + e.getMessage());
        }

    }//GEN-LAST:event_PRapproveItemActionPerformed

    // Open HelpAdmin JDialog
    private void helpButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_helpButtonMouseClicked
        HelpAdmin ha = new HelpAdmin((java.awt.Frame) this.getParent(), true);
        ha.setLocationRelativeTo(this); 
        ha.setVisible(true);
    }//GEN-LAST:event_helpButtonMouseClicked

    // Logout
    private void logoutButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutButtonMouseClicked
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to logout?",
            "Logout",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            // Close current window
            this.dispose();

            // Show Login again
            java.awt.EventQueue.invokeLater(() -> {
                Login login = new Login(null, true);
                login.setLocationRelativeTo(null);
                login.setVisible(true);
            });
        }
    }//GEN-LAST:event_logoutButtonMouseClicked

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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MainAdmin().setVisible(true));
        }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Inventory;
    private javax.swing.JTable InventoryTable;
    private javax.swing.JTable PRInventoryTable;
    private javax.swing.JButton PRapproveItem;
    private javax.swing.JButton PRrejectItem;
    private javax.swing.JTextField PRsearchBar;
    private javax.swing.JLabel PRsearchLabel;
    private javax.swing.JLabel PRsortByLabel;
    private javax.swing.JComboBox<String> PRstatusFilter;
    private javax.swing.JComboBox<String> PRtimeAddedFilter;
    private javax.swing.JPanel Pending_Reports;
    private javax.swing.JTabbedPane TabbeddPane;
    private javax.swing.JScrollPane TablePane;
    private javax.swing.JScrollPane TablePane1;
    private javax.swing.JLabel UniFIndLogo;
    private javax.swing.JLabel UniFindLabel;
    private javax.swing.JButton addItem;
    private javax.swing.JButton editItem;
    private javax.swing.JLabel helpButton;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel logoutButton;
    private javax.swing.JTextField searchBar;
    private javax.swing.JLabel searchLabel;
    private javax.swing.JLabel sortByLabel;
    private javax.swing.JComboBox<String> statusFilter;
    private javax.swing.JComboBox<String> timeAddedFilter;
    // End of variables declaration//GEN-END:variables
}
