/* Name: Briones, Kristian Drei A   Grade & Section: BSCS-2A 
 * File Title: MainStudent   
 * File Function: Displays Student Home Page of the program */
package unifind;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class MainStudent extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainStudent.class.getName());

    // Variables
    private int studentID;

    public MainStudent(int studentId) {
        this.studentID = studentId; // store the current student id
        initComponents();

        // Load Inventory
        loadInventoryData();

        // Load the current student's reports
        loadMyReports();

        // Inventory Filters
        searchBar.addActionListener(evt -> filterInventoryTable());
        statusFilter.addActionListener(evt -> filterInventoryTable());
        dateAddedFilter.addActionListener(evt -> filterInventoryTable());

        // Personal Reports filters
        PRsearchBar.addActionListener(evt -> filterMyReports());
        PRstatusFilter.addActionListener(evt -> filterMyReports());
        PRdateAddedFilter.addActionListener(evt -> filterMyReports());
    }

    public MainStudent() {
        this(0); 
    }

    // // Load data from the database (iteminventory table) into the Pending Inventory Table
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
        String timeOrder = dateAddedFilter.getSelectedItem().toString();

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
    private void loadMyReports() {
        DefaultTableModel model = (DefaultTableModel) MyReportsTable.getModel();
        model.setRowCount(0); // clear previous data

        String sql = "SELECT ReportID, ItemName, ItemDesc, DateLost, PlaceLost, ReportStatus " +
             "FROM studentreports WHERE StudentID = ?";

        try (Connection con = DataBaseConnector.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, studentID);  // <-- use studentId here
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("ReportID"),
                    rs.getString("ItemName"),
                    rs.getString("ItemDesc"),
                    rs.getDate("DateLost"),
                    rs.getString("PlaceLost"),
                    rs.getString("ReportStatus") 
                };
                model.addRow(row);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading your reports: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // Filter reports data (search bar, combo boxes(date, status))
    private void filterMyReports() {
        String query = PRsearchBar.getText().trim().toLowerCase();
        String status = PRstatusFilter.getSelectedItem().toString();
        String timeOrder = PRdateAddedFilter.getSelectedItem().toString();

        DefaultTableModel model = (DefaultTableModel) MyReportsTable.getModel();
        model.setRowCount(0); // Clear existing rows

        String sql = "SELECT ReportID, ItemName, ItemDesc, DateLost, PlaceLost, ReportStatus " +
                     "FROM studentreports WHERE StudentID = ? AND " +
                     "(LOWER(ItemName) LIKE ? OR LOWER(ItemDesc) LIKE ? OR LOWER(PlaceLost) LIKE ?)";

        if (!status.equals("Status")) {  // Filter by status only if selected
            sql += " AND ReportStatus = ?";
        }

        // Order by date
        if (timeOrder.equals("Latest")) {
            sql += " ORDER BY DateLost DESC";
        } else if (timeOrder.equals("Oldest")) {
            sql += " ORDER BY DateLost ASC";
        }

        try (Connection con = DataBaseConnector.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            int paramIndex = 1;
            pst.setInt(paramIndex++, studentID);  // current student

            String likeQuery = "%" + query + "%";
            pst.setString(paramIndex++, likeQuery); // ItemName
            pst.setString(paramIndex++, likeQuery); // ItemDesc
            pst.setString(paramIndex++, likeQuery); // PlaceLost

            if (!status.equals("Status")) {
                pst.setString(paramIndex++, status);  // report status filter
            }

            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Object[] row = {
                        rs.getInt("ReportID"),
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
            JOptionPane.showMessageDialog(this, "Error filtering reports: " + e.getMessage());
            e.printStackTrace();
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
        dateAddedFilter = new javax.swing.JComboBox<>();
        searchBar = new javax.swing.JTextField();
        sortByLabel1 = new javax.swing.JLabel();
        Pending_Reports = new javax.swing.JPanel();
        TablePane1 = new javax.swing.JScrollPane();
        MyReportsTable = new javax.swing.JTable();
        PRstatusFilter = new javax.swing.JComboBox<>();
        PRsearchLabel = new javax.swing.JLabel();
        PRdateAddedFilter = new javax.swing.JComboBox<>();
        PRsortByLabel = new javax.swing.JLabel();
        PRsearchBar = new javax.swing.JTextField();
        PReditReport = new javax.swing.JButton();
        PRaddReport = new javax.swing.JButton();
        UniFindLabel = new javax.swing.JLabel();
        UniFIndLogo = new javax.swing.JLabel();
        logoutButton = new javax.swing.JLabel();
        helpButton = new javax.swing.JLabel();
        contactButton = new javax.swing.JLabel();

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
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TablePane.setViewportView(InventoryTable);
        if (InventoryTable.getColumnModel().getColumnCount() > 0) {
            InventoryTable.getColumnModel().getColumn(0).setPreferredWidth(10);
        }

        Inventory.add(TablePane, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 980, 390));

        statusFilter.setBackground(new java.awt.Color(204, 204, 204));
        statusFilter.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        statusFilter.setForeground(new java.awt.Color(0, 0, 0));
        statusFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Status", "Lost", "Found", "Retrieved", " " }));
        Inventory.add(statusFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 20, 120, 40));

        searchLabel.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        searchLabel.setForeground(new java.awt.Color(0, 0, 0));
        searchLabel.setText("Search:");
        Inventory.add(searchLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        dateAddedFilter.setBackground(new java.awt.Color(204, 204, 204));
        dateAddedFilter.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        dateAddedFilter.setForeground(new java.awt.Color(0, 0, 0));
        dateAddedFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Date Added", "Latest", "Oldest", " " }));
        Inventory.add(dateAddedFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 20, 120, 40));

        searchBar.setBackground(new java.awt.Color(204, 204, 204));
        Inventory.add(searchBar, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, 390, 40));

        sortByLabel1.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        sortByLabel1.setForeground(new java.awt.Color(0, 0, 0));
        sortByLabel1.setText("Sort By:");
        Inventory.add(sortByLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 30, -1, -1));

        TabbeddPane.addTab("Inventory", Inventory);

        Pending_Reports.setBackground(new java.awt.Color(255, 255, 255));
        Pending_Reports.setPreferredSize(new java.awt.Dimension(1000, 460));
        Pending_Reports.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        MyReportsTable.setBackground(new java.awt.Color(204, 204, 204));
        MyReportsTable.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        MyReportsTable.setForeground(new java.awt.Color(0, 0, 0));
        MyReportsTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Report ID", "Item Name", "Item Description", "Date Lost", "Place Lost", "Report Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TablePane1.setViewportView(MyReportsTable);
        if (MyReportsTable.getColumnModel().getColumnCount() > 0) {
            MyReportsTable.getColumnModel().getColumn(0).setPreferredWidth(10);
        }

        Pending_Reports.add(TablePane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 980, 390));

        PRstatusFilter.setBackground(new java.awt.Color(204, 204, 204));
        PRstatusFilter.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        PRstatusFilter.setForeground(new java.awt.Color(0, 0, 0));
        PRstatusFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Status", "Pending", "Approved", "Rejected", " ", " " }));
        Pending_Reports.add(PRstatusFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 20, 120, 40));

        PRsearchLabel.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        PRsearchLabel.setForeground(new java.awt.Color(0, 0, 0));
        PRsearchLabel.setText("Search:");
        Pending_Reports.add(PRsearchLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        PRdateAddedFilter.setBackground(new java.awt.Color(204, 204, 204));
        PRdateAddedFilter.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        PRdateAddedFilter.setForeground(new java.awt.Color(0, 0, 0));
        PRdateAddedFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Date Added", "Latest", "Oldest", " " }));
        Pending_Reports.add(PRdateAddedFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 20, 120, 40));

        PRsortByLabel.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        PRsortByLabel.setForeground(new java.awt.Color(0, 0, 0));
        PRsortByLabel.setText("Sort By:");
        Pending_Reports.add(PRsortByLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 30, -1, -1));

        PRsearchBar.setBackground(new java.awt.Color(204, 204, 204));
        Pending_Reports.add(PRsearchBar, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, 330, 40));

        PReditReport.setBackground(new java.awt.Color(67, 76, 230));
        PReditReport.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        PReditReport.setForeground(new java.awt.Color(255, 255, 255));
        PReditReport.setText("Edit Report");
        PReditReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PReditReportActionPerformed(evt);
            }
        });
        Pending_Reports.add(PReditReport, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 20, 115, 40));

        PRaddReport.setBackground(new java.awt.Color(67, 76, 230));
        PRaddReport.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        PRaddReport.setForeground(new java.awt.Color(255, 255, 255));
        PRaddReport.setText("Add Report");
        PRaddReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PRaddReportActionPerformed(evt);
            }
        });
        Pending_Reports.add(PRaddReport, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 20, 115, 40));

        TabbeddPane.addTab("Personal Reports", Pending_Reports);

        jPanel3.add(TabbeddPane, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 74, 1000, 510));

        UniFindLabel.setFont(new java.awt.Font("Arial Black", 1, 18)); // NOI18N
        UniFindLabel.setForeground(new java.awt.Color(255, 255, 255));
        UniFindLabel.setText("UniFind");
        jPanel3.add(UniFindLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 30, -1, 20));

        UniFIndLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/MG Small.png"))); // NOI18N
        jPanel3.add(UniFIndLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        logoutButton.setFont(new java.awt.Font("Arial Black", 1, 16)); // NOI18N
        logoutButton.setForeground(new java.awt.Color(255, 255, 255));
        logoutButton.setText("Logout");
        logoutButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        logoutButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logoutButtonMouseClicked(evt);
            }
        });
        jPanel3.add(logoutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 40, 70, 20));

        helpButton.setFont(new java.awt.Font("Arial Black", 1, 16)); // NOI18N
        helpButton.setForeground(new java.awt.Color(255, 255, 255));
        helpButton.setText("Help");
        helpButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        helpButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                helpButtonMouseClicked(evt);
            }
        });
        jPanel3.add(helpButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 40, 50, 20));

        contactButton.setFont(new java.awt.Font("Arial Black", 1, 16)); // NOI18N
        contactButton.setForeground(new java.awt.Color(255, 255, 255));
        contactButton.setText("Contact");
        contactButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contactButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                contactButtonMouseClicked(evt);
            }
        });
        jPanel3.add(contactButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 40, 80, 20));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 580));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // To EditReport JDialog
    private void PReditReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PReditReportActionPerformed
        int selectedRow = MyReportsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a report to edit.");
            return;
        }

        int reportID = (int) MyReportsTable.getValueAt(selectedRow, 0);

        EditReport editDialog = new EditReport(this, true, studentID, reportID);
        editDialog.setLocationRelativeTo(this);
        editDialog.setVisible(true);

        loadMyReports(); // refresh table after editing
    }//GEN-LAST:event_PReditReportActionPerformed

    // To AddReport JDialog
    private void PRaddReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PRaddReportActionPerformed
        AddReport ar = new AddReport(this, true, studentID);
        ar.setVisible(true);
        loadMyReports(); 
    }//GEN-LAST:event_PRaddReportActionPerformed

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

    // Open HelpStudenty JDialog
    private void helpButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_helpButtonMouseClicked
        HelpStudent hs = new HelpStudent((java.awt.Frame) this.getParent(), true);
        hs.setLocationRelativeTo(this); 
        hs.setVisible(true);
    }//GEN-LAST:event_helpButtonMouseClicked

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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MainStudent().setVisible(true));  
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Inventory;
    private javax.swing.JTable InventoryTable;
    private javax.swing.JTable MyReportsTable;
    private javax.swing.JButton PRaddReport;
    private javax.swing.JComboBox<String> PRdateAddedFilter;
    private javax.swing.JButton PReditReport;
    private javax.swing.JTextField PRsearchBar;
    private javax.swing.JLabel PRsearchLabel;
    private javax.swing.JLabel PRsortByLabel;
    private javax.swing.JComboBox<String> PRstatusFilter;
    private javax.swing.JPanel Pending_Reports;
    private javax.swing.JTabbedPane TabbeddPane;
    private javax.swing.JScrollPane TablePane;
    private javax.swing.JScrollPane TablePane1;
    private javax.swing.JLabel UniFIndLogo;
    private javax.swing.JLabel UniFindLabel;
    private javax.swing.JLabel contactButton;
    private javax.swing.JComboBox<String> dateAddedFilter;
    private javax.swing.JLabel helpButton;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel logoutButton;
    private javax.swing.JTextField searchBar;
    private javax.swing.JLabel searchLabel;
    private javax.swing.JLabel sortByLabel1;
    private javax.swing.JComboBox<String> statusFilter;
    // End of variables declaration//GEN-END:variables
}
