/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Venue;
import service.EventManager;

public class VenueManagementView extends javax.swing.JFrame {

    private DefaultTableModel tableModel;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VenueManagementView.class.getName());

    public VenueManagementView() {
        initComponents();
        this.setLocationRelativeTo(null);

        initTable();
        setupDataStructureButtons();
        loadVenueData();
    }

    private void initTable() {
        tableModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableModel.addColumn("Venue ID");
        tableModel.addColumn("Venue Name");
        tableModel.addColumn("Capacity");
        tableModel.addColumn("Location");
        tblVenues.setModel(tableModel);

        tblVenues.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = tblVenues.getSelectedRow();
                if (row >= 0) {
                    txtVenueId.setText(tableModel.getValueAt(row, 0).toString());
                    txtVenueName.setText(tableModel.getValueAt(row, 1).toString());
                    txtCapacity.setText(tableModel.getValueAt(row, 2).toString());
                    txtLocation.setText(tableModel.getValueAt(row, 3).toString());
                }
            }
        });
    }

    private void setupDataStructureButtons() {
        JButton btnSearch = new JButton("Search Venue");
        btnSearch.setBackground(new Color(255, 153, 153));
        btnSearch.addActionListener(e -> searchVenueAction());
        getContentPane().add(btnSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 415, 120, 25));
        getContentPane().setComponentZOrder(btnSearch, 0);

        JButton btnUpdate = new JButton("Update Venue");
        btnUpdate.setBackground(new Color(255, 153, 153));
        btnUpdate.addActionListener(e -> updateVenueAction());
        getContentPane().add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 415, 120, 25));
        getContentPane().setComponentZOrder(btnUpdate, 0);

        JButton btnDelete = new JButton("Delete Venue");
        btnDelete.setBackground(new Color(255, 153, 153));
        btnDelete.addActionListener(e -> deleteVenueAction());
        getContentPane().add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 415, 120, 25));
        getContentPane().setComponentZOrder(btnDelete, 0);

        revalidate();
        repaint();
    }

    private void loadVenueData() {
        tableModel.setRowCount(0);
        for (Venue v : EventManager.getInstance().getAllVenues()) {
            tableModel.addRow(new Object[]{
                    v.getVenueId(),
                    v.getName(),
                    v.getCapacity(),
                    v.getLocation()
            });
        }
        tableModel.fireTableDataChanged();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtLocation = new javax.swing.JTextField();
        txtCapacity = new javax.swing.JTextField();
        txtVenueName = new javax.swing.JTextField();
        txtVenueId = new javax.swing.JTextField();
        btnAddVenue = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblVenues = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Imprint MT Shadow", 3, 48)); // NOI18N
        jLabel1.setText("Venue & Facility Management");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 10, 700, 84));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel2.setText("Venue ID:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(26, 122, 170, 58));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel3.setText("Venue Name:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(26, 187, 170, 70));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel4.setText("Capacity:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(26, 263, 170, 59));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel5.setText("Location / Building:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(26, 328, -1, 60));

        txtLocation.setBackground(new java.awt.Color(255, 204, 204));
        getContentPane().add(txtLocation, new org.netbeans.lib.awtextra.AbsoluteConstraints(257, 331, 152, 60));

        txtCapacity.setBackground(new java.awt.Color(255, 204, 204));
        getContentPane().add(txtCapacity, new org.netbeans.lib.awtextra.AbsoluteConstraints(257, 270, 152, 50));

        txtVenueName.setBackground(new java.awt.Color(255, 204, 204));
        getContentPane().add(txtVenueName, new org.netbeans.lib.awtextra.AbsoluteConstraints(257, 200, 152, 50));

        txtVenueId.setBackground(new java.awt.Color(255, 204, 204));
        getContentPane().add(txtVenueId, new org.netbeans.lib.awtextra.AbsoluteConstraints(257, 128, 152, 53));

        btnAddVenue.setBackground(new java.awt.Color(255, 153, 153));
        btnAddVenue.setText("Add Venue");
        btnAddVenue.addActionListener(this::btnAddVenueActionPerformed);
        getContentPane().add(btnAddVenue, new org.netbeans.lib.awtextra.AbsoluteConstraints(418, 415, -1, -1));

        btnClear.setBackground(new java.awt.Color(255, 153, 153));
        btnClear.setText("Clear");
        btnClear.addActionListener(this::btnClearActionPerformed);
        getContentPane().add(btnClear, new org.netbeans.lib.awtextra.AbsoluteConstraints(533, 415, -1, -1));

        tblVenues.setBackground(new java.awt.Color(233, 208, 209));
        tblVenues.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null, null},
                        {null, null, null, null},
                        {null, null, null, null},
                        {null, null, null, null}
                },
                new String [] {
                        "Title 1", "Title 2", "Title 3", "Title 4"
                }
        ));
        jScrollPane1.setViewportView(tblVenues);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 465, 841, 240));

        jPanel1.setLayout(new java.awt.GridLayout(9, 1, 0, 8));

        jButton1.setBackground(new java.awt.Color(255, 153, 153));
        jButton1.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton1.setText("Home");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel1.add(jButton1);

        jButton2.setBackground(new java.awt.Color(255, 153, 153));
        jButton2.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton2.setText("Manage Events");
        jButton2.addActionListener(this::jButton2ActionPerformed);
        jPanel1.add(jButton2);

        jButton3.setBackground(new java.awt.Color(255, 153, 153));
        jButton3.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton3.setText("Registration & Tickets");
        jButton3.addActionListener(this::jButton3ActionPerformed);
        jPanel1.add(jButton3);

        jButton4.setBackground(new java.awt.Color(255, 153, 153));
        jButton4.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton4.setText("Sessions & Speakers");
        jButton4.addActionListener(this::jButton4ActionPerformed);
        jPanel1.add(jButton4);

        jButton5.setBackground(new java.awt.Color(255, 153, 153));
        jButton5.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton5.setText("Venues & Halls");
        jButton5.addActionListener(this::jButton5ActionPerformed);
        jPanel1.add(jButton5);

        jButton6.setBackground(new java.awt.Color(255, 153, 153));
        jButton6.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton6.setText("Analytics & Reports");
        jButton6.addActionListener(this::jButton6ActionPerformed);
        jPanel1.add(jButton6);

        jButton7.setBackground(new java.awt.Color(255, 153, 153));
        jButton7.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton7.setText("Print Badges & Passes");
        jButton7.addActionListener(this::jButton7ActionPerformed);
        jPanel1.add(jButton7);

        jButton9.setBackground(new java.awt.Color(255, 153, 153));
        jButton9.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton9.setText("Logout");
        jButton9.addActionListener(this::jButton9ActionPerformed);
        jPanel1.add(jButton9);

        jButton8.setBackground(new java.awt.Color(255, 153, 153));
        jButton8.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton8.setText("Exit");
        jButton8.addActionListener(this::jButton8ActionPerformed);
        jPanel1.add(jButton8);

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1150, 90, -1, 340));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/back2.png"))); // NOI18N
        jLabel7.setText("jLabel7");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(-24, 0, 4030, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        clearFields();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnAddVenueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddVenueActionPerformed
        try {
            if (txtVenueId.getText().trim().isEmpty() ||
                    txtVenueName.getText().trim().isEmpty() ||
                    txtCapacity.getText().trim().isEmpty() ||
                    txtLocation.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all venue details!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int venueId = Integer.parseInt(txtVenueId.getText().trim());
            String venueName = txtVenueName.getText().trim();
            int capacity = Integer.parseInt(txtCapacity.getText().trim());
            String location = txtLocation.getText().trim();

            Venue venue = new Venue(venueId, venueName, capacity, location);
            if (!EventManager.getInstance().addVenue(venue)) {
                JOptionPane.showMessageDialog(this, "Venue ID already exists!", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                return;
            }

            loadVenueData();
            JOptionPane.showMessageDialog(this, "Venue Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Venue ID and Capacity must be valid numbers!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddVenueActionPerformed

    private void searchVenueAction() {
        String input = txtVenueId.getText().trim();
        if (input.isEmpty()) {
            input = JOptionPane.showInputDialog(this, "Enter Venue ID to search:");
            if (input == null || input.trim().isEmpty()) {
                return;
            }
        }
        try {
            int venueId = Integer.parseInt(input.trim());
            Venue found = EventManager.getInstance().findVenueById(venueId);
            if (found != null) {
                txtVenueId.setText(String.valueOf(found.getVenueId()));
                txtVenueName.setText(found.getName());
                txtCapacity.setText(String.valueOf(found.getCapacity()));
                txtLocation.setText(found.getLocation());

                JOptionPane.showMessageDialog(this,
                        "Venue Found:\nID: " + found.getVenueId() +
                                "\nName: " + found.getName() +
                                "\nCapacity: " + found.getCapacity() +
                                "\nLocation: " + found.getLocation(),
                        "Search Result", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Venue not found!", "Search Result", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Venue ID must be a valid number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateVenueAction() {
        try {
            if (txtVenueId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter or select a Venue ID to update!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int venueId = Integer.parseInt(txtVenueId.getText().trim());
            String name = txtVenueName.getText().trim();
            int capacity = txtCapacity.getText().trim().isEmpty() ? -1 : Integer.parseInt(txtCapacity.getText().trim());
            String location = txtLocation.getText().trim();

            if (EventManager.getInstance().updateVenue(venueId, name, capacity, location)) {
                loadVenueData();
                JOptionPane.showMessageDialog(this, "Venue updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Venue ID not found!", "Update Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Venue ID and Capacity must be valid numbers!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteVenueAction() {
        String input = txtVenueId.getText().trim();
        if (input.isEmpty()) {
            input = JOptionPane.showInputDialog(this, "Enter Venue ID to delete:");
            if (input == null || input.trim().isEmpty()) {
                return;
            }
        }
        try {
            int venueId = Integer.parseInt(input.trim());
            if (EventManager.getInstance().deleteVenue(venueId)) {
                loadVenueData();
                JOptionPane.showMessageDialog(this, "Venue deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Venue ID not found!", "Delete Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Venue ID must be a valid number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        txtVenueId.setText("");
        txtVenueName.setText("");
        txtCapacity.setText("");
        txtLocation.setText("");
        tblVenues.clearSelection();
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        this.dispose();
        new MainMenu().setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        this.dispose();
        new EventDashboard().setVisible(true);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        this.dispose();
        new RegistrationView().setVisible(true);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        this.dispose();
        new SpeakerSessionView().setVisible(true);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        this.dispose();
        new VenueManagementView().setVisible(true);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        this.dispose();
        new ReportsAnalyticsView().setVisible(true);
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        this.dispose();
        new TicketBadgeView().setVisible(true);
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        this.dispose();
        new LoginView().setVisible(true);
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jButton8ActionPerformed

    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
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

        java.awt.EventQueue.invokeLater(() -> new VenueManagementView().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddVenue;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblVenues;
    private javax.swing.JTextField txtCapacity;
    private javax.swing.JTextField txtLocation;
    private javax.swing.JTextField txtVenueId;
    private javax.swing.JTextField txtVenueName;
    // End of variables declaration//GEN-END:variables
}