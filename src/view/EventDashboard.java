/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Event;
import model.Venue;
import service.EventManager;

public class EventDashboard extends javax.swing.JFrame {

    private EventManager manager;
    private DefaultTableModel tableModel;
    private boolean isReversed = false;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EventDashboard.class.getName());

    public EventDashboard() {
        initComponents();
        this.setLocationRelativeTo(null);
        manager = EventManager.getInstance();
        initTable();
        loadEventsToTable();
    }

    private void initTable() {
        tableModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableModel.addColumn("Event ID");
        tableModel.addColumn("Title");
        tableModel.addColumn("Category");
        tableModel.addColumn("Start Date");
        tblEvents.setModel(tableModel);

        tblEvents.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = tblEvents.getSelectedRow();
                if (row >= 0) {
                    txtEventId.setText(tableModel.getValueAt(row, 0).toString());
                    txtTitle.setText(tableModel.getValueAt(row, 1).toString());
                    txtCategory.setText(tableModel.getValueAt(row, 2).toString());
                    txtStartDate.setText(tableModel.getValueAt(row, 3).toString());
                }
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtEventId = new javax.swing.JTextField();
        txtTitle = new javax.swing.JTextField();
        txtCategory = new javax.swing.JTextField();
        txtStartDate = new javax.swing.JTextField();
        btnAddEvent1 = new javax.swing.JButton();
        btnSearch = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnReverse = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblEvents = new javax.swing.JTable();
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
        jLabel8 = new javax.swing.JLabel();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane3.setViewportView(jTable2);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 255, 204));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(255, 204, 204));
        jLabel1.setFont(new java.awt.Font("Wide Latin", 3, 24)); // NOI18N
        jLabel1.setText("           Event Management Dashboard");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 10, 748, 68));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel2.setText("Event ID:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(28, 95, 90, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel3.setText("Title:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 70, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel4.setText("Category:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(28, 181, 90, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel5.setText("Start Date:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(28, 218, 100, -1));

        txtEventId.setBackground(new java.awt.Color(255, 204, 204));
        txtEventId.addActionListener(this::txtEventIdActionPerformed);
        getContentPane().add(txtEventId, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 92, 748, -1));

        txtTitle.setBackground(new java.awt.Color(255, 204, 204));
        txtTitle.addActionListener(this::txtTitleActionPerformed);
        getContentPane().add(txtTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 135, 748, -1));

        txtCategory.setBackground(new java.awt.Color(255, 204, 204));
        getContentPane().add(txtCategory, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 178, 748, -1));

        txtStartDate.setBackground(new java.awt.Color(255, 204, 204));
        getContentPane().add(txtStartDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 218, 748, -1));

        btnAddEvent1.setBackground(new java.awt.Color(255, 153, 153));
        btnAddEvent1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAddEvent1.setText("Add Event");
        btnAddEvent1.addActionListener(this::btnAddEvent1ActionPerformed);
        getContentPane().add(btnAddEvent1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, 120, 32));

        btnSearch.setBackground(new java.awt.Color(255, 153, 153));
        btnSearch.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSearch.setText("Search Event");
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        getContentPane().add(btnSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(165, 260, 125, 32));

        btnUpdate.setBackground(new java.awt.Color(255, 153, 153));
        btnUpdate.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnUpdate.setText("Update Event");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        getContentPane().add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(305, 260, 125, 32));

        btnDelete.setBackground(new java.awt.Color(255, 153, 153));
        btnDelete.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDelete.setText("Delete Event");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        getContentPane().add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(445, 260, 125, 32));

        btnReverse.setBackground(new java.awt.Color(255, 153, 153));
        btnReverse.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnReverse.setText("Reverse Order");
        btnReverse.addActionListener(this::btnReverseActionPerformed);
        getContentPane().add(btnReverse, new org.netbeans.lib.awtextra.AbsoluteConstraints(585, 260, 145, 32));

        btnClear.setBackground(new java.awt.Color(255, 153, 153));
        btnClear.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnClear.setText("Clear");
        btnClear.addActionListener(this::btnClearActionPerformed);
        getContentPane().add(btnClear, new org.netbeans.lib.awtextra.AbsoluteConstraints(745, 260, 100, 32));

        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 10, -1, -1));

        jScrollPane4.setBackground(new java.awt.Color(233, 208, 209));

        tblEvents.setBackground(new java.awt.Color(233, 208, 209));
        tblEvents.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane4.setViewportView(tblEvents);

        getContentPane().add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, 870, -1));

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

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1120, 90, -1, 400));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/back2.png"))); // NOI18N
        jLabel8.setText("jLabel8");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -250, 4000, 5470));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtEventIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEventIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEventIdActionPerformed

    private void txtTitleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTitleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTitleActionPerformed

    private void btnAddEvent1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddEvent1ActionPerformed
        try {
            if (txtEventId.getText().trim().isEmpty() || txtTitle.getText().trim().isEmpty() ||
                    txtCategory.getText().trim().isEmpty() || txtStartDate.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int id = Integer.parseInt(txtEventId.getText().trim());
            String title = txtTitle.getText().trim();
            String category = txtCategory.getText().trim();
            String startDate = txtStartDate.getText().trim();

            Venue defaultVenue = manager.findVenueById(1);
            if (defaultVenue == null) {
                defaultVenue = new Venue(1, "Main Hall", 150, "Building A");
            }

            Event newEvent = new Event(id, title, category, startDate, startDate, defaultVenue);
            if (!manager.addEvent(newEvent)) {
                JOptionPane.showMessageDialog(this, "Event ID already exists!", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                return;
            }

            loadEventsToTable();
            JOptionPane.showMessageDialog(this, "Event added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Event ID must be a valid number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddEvent1ActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        String input = txtEventId.getText().trim();
        if (input.isEmpty()) {
            input = JOptionPane.showInputDialog(this, "Enter Event ID to search:");
            if (input == null || input.trim().isEmpty()) {
                return;
            }
        }
        try {
            int id = Integer.parseInt(input.trim());
            Event found = manager.findEventById(id);
            if (found != null) {
                txtEventId.setText(String.valueOf(found.getEventId()));
                txtTitle.setText(found.getTitle());
                txtCategory.setText(found.getCategory());
                txtStartDate.setText(found.getStartDate());
                JOptionPane.showMessageDialog(this,
                        "Event Found:\nID: " + found.getEventId() +
                                "\nTitle: " + found.getTitle() +
                                "\nCategory: " + found.getCategory() +
                                "\nStart Date: " + found.getStartDate(),
                        "Search Result", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Event not found!", "Search Result", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Event ID must be a valid number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (txtEventId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter or select an Event ID to update!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = Integer.parseInt(txtEventId.getText().trim());
            boolean updated = manager.updateEvent(
                    id,
                    txtTitle.getText().trim(),
                    txtCategory.getText().trim(),
                    txtStartDate.getText().trim(),
                    txtStartDate.getText().trim()
            );
            if (updated) {
                loadEventsToTable();
                JOptionPane.showMessageDialog(this, "Event updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Event ID not found!", "Update Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Event ID must be a valid number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (txtEventId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter or select an Event ID to delete!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = Integer.parseInt(txtEventId.getText().trim());
            if (manager.deleteEvent(id)) {
                loadEventsToTable();
                JOptionPane.showMessageDialog(this, "Event deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Event ID not found!", "Delete Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Event ID must be a valid number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnReverseActionPerformed(java.awt.event.ActionEvent evt) {
        isReversed = !isReversed;
        btnReverse.setText(isReversed ? "Normal Order" : "Reverse Order");
        loadEventsToTable();
    }

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        clearFields();
    }//GEN-LAST:event_btnClearActionPerformed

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

        java.awt.EventQueue.invokeLater(() -> new EventDashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddEvent1;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnReverse;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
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
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable tblEvents;
    private javax.swing.JTextField txtCategory;
    private javax.swing.JTextField txtEventId;
    private javax.swing.JTextField txtStartDate;
    private javax.swing.JTextField txtTitle;
    // End of variables declaration//GEN-END:variables

    public void loadEventsToTable() {
        tableModel.setRowCount(0);
        Event[] events = isReversed ? manager.getAllEventsReverse() : manager.getAllEvents();
        for (Event e : events) {
            tableModel.addRow(new Object[]{
                    e.getEventId(),
                    e.getTitle(),
                    e.getCategory(),
                    e.getStartDate()
            });
        }
    }

    private void clearFields() {
        txtEventId.setText("");
        txtTitle.setText("");
        txtCategory.setText("");
        txtStartDate.setText("");
        tblEvents.clearSelection();
    }
}