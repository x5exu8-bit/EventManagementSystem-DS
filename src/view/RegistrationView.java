/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import exception.CapacityExceededException;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Attendee;
import model.Event;
import model.Ticket;
import model.Venue;
import service.EventManager;

public class RegistrationView extends javax.swing.JFrame {

    private DefaultTableModel tableModel;
    private int selectedTicketId = -1;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RegistrationView.class.getName());

    public RegistrationView() {
        initComponents();
        this.setLocationRelativeTo(null);
        initTable();
        loadTableData();
    }

    private void initTable() {
        tableModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableModel.addColumn("Ticket ID");
        tableModel.addColumn("Attendee ID");
        tableModel.addColumn("Attendee Name");
        tableModel.addColumn("Ticket Type");
        tableModel.addColumn("Price ($)");
        tblTickets.setModel(tableModel);

        tblTickets.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = tblTickets.getSelectedRow();
                if (row >= 0) {
                    selectedTicketId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                    txtAttendeeId.setText(tableModel.getValueAt(row, 1).toString());
                    txtName.setText(tableModel.getValueAt(row, 2).toString());
                    cmbTicketType.setSelectedItem(tableModel.getValueAt(row, 3).toString());
                    txtPrice.setText(tableModel.getValueAt(row, 4).toString());
                }
            }
        });
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
        for (Ticket t : EventManager.getInstance().getAllTickets()) {
            int attendeeId = (t.getRegistration() != null && t.getRegistration().getAttendee() != null)
                    ? t.getRegistration().getAttendee().getId() : 0;
            String attendeeName = (t.getRegistration() != null && t.getRegistration().getAttendee() != null)
                    ? t.getRegistration().getAttendee().getFullName() : "N/A";
            tableModel.addRow(new Object[]{
                    t.getTicketId(),
                    attendeeId,
                    attendeeName,
                    t.getTicketType(),
                    t.getPrice()
            });
        }
        tableModel.fireTableDataChanged();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txtAttendeeId = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cmbTicketType = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtPrice = new javax.swing.JTextField();
        btnBook = new javax.swing.JButton();
        btnSearch = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblTickets = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();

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

        jButton1.setText("jButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 102, 204));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(255, 204, 204));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel1.setText("Attendee ID:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 140, 160, 51));

        txtAttendeeId.setBackground(new java.awt.Color(255, 204, 204));
        getContentPane().add(txtAttendeeId, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 140, 129, 51));

        jLabel2.setBackground(new java.awt.Color(255, 204, 204));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel2.setText("Full Name:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, 160, 54));

        txtName.setBackground(new java.awt.Color(255, 204, 204));
        getContentPane().add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 210, 129, 54));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel3.setText("Ticket Type:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 280, 160, 57));

        cmbTicketType.setBackground(new java.awt.Color(255, 204, 204));
        cmbTicketType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "VIP", "Standard" }));
        getContentPane().add(cmbTicketType, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 280, 129, 57));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel4.setText("Price ($):");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 350, 160, 57));

        txtPrice.setBackground(new java.awt.Color(255, 204, 204));
        txtPrice.setText("25.0");
        getContentPane().add(txtPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 350, 129, 57));

        btnBook.setBackground(new java.awt.Color(255, 153, 153));
        btnBook.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBook.setText("Book Ticket");
        btnBook.addActionListener(this::btnBookActionPerformed);
        getContentPane().add(btnBook, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 435, 150, 44));

        btnSearch.setBackground(new java.awt.Color(255, 153, 153));
        btnSearch.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSearch.setText("Search Ticket");
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        getContentPane().add(btnSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(195, 435, 150, 44));

        btnUpdate.setBackground(new java.awt.Color(255, 153, 153));
        btnUpdate.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnUpdate.setText("Update Ticket");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        getContentPane().add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 435, 150, 44));

        btnDelete.setBackground(new java.awt.Color(255, 153, 153));
        btnDelete.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDelete.setText("Delete Ticket");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        getContentPane().add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(525, 435, 150, 44));

        btnClear.setBackground(new java.awt.Color(255, 153, 153));
        btnClear.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnClear.setText("Clear");
        btnClear.addActionListener(this::btnClearActionPerformed);
        getContentPane().add(btnClear, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 435, 150, 44));

        tblTickets.setBackground(new java.awt.Color(233, 208, 209));
        tblTickets.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tblTickets);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 510, 819, 200));

        jLabel5.setFont(new java.awt.Font("Imprint MT Shadow", 3, 48)); // NOI18N
        jLabel5.setText("Attendee Registration & Ticket Booking");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 0, 880, 80));

        jPanel1.setLayout(new java.awt.GridLayout(9, 1, 0, 8));

        jButton3.setBackground(new java.awt.Color(255, 153, 153));
        jButton3.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton3.setText("Home");
        jButton3.addActionListener(this::jButton3ActionPerformed);
        jPanel1.add(jButton3);

        jButton4.setBackground(new java.awt.Color(255, 153, 153));
        jButton4.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton4.setText("Manage Events");
        jButton4.addActionListener(this::jButton4ActionPerformed);
        jPanel1.add(jButton4);

        jButton5.setBackground(new java.awt.Color(255, 153, 153));
        jButton5.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton5.setText("Registration & Tickets");
        jButton5.addActionListener(this::jButton5ActionPerformed);
        jPanel1.add(jButton5);

        jButton6.setBackground(new java.awt.Color(255, 153, 153));
        jButton6.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton6.setText("Sessions & Speakers");
        jButton6.addActionListener(this::jButton6ActionPerformed);
        jPanel1.add(jButton6);

        jButton7.setBackground(new java.awt.Color(255, 153, 153));
        jButton7.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton7.setText("Venues & Halls");
        jButton7.addActionListener(this::jButton7ActionPerformed);
        jPanel1.add(jButton7);

        jButton8.setBackground(new java.awt.Color(255, 153, 153));
        jButton8.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton8.setText("Analytics & Reports");
        jButton8.addActionListener(this::jButton8ActionPerformed);
        jPanel1.add(jButton8);

        jButton9.setBackground(new java.awt.Color(255, 153, 153));
        jButton9.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton9.setText("Print Badges & Passes");
        jButton9.addActionListener(this::jButton9ActionPerformed);
        jPanel1.add(jButton9);

        jButton10.setBackground(new java.awt.Color(255, 153, 153));
        jButton10.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton10.setText("Logout");
        jButton10.addActionListener(this::jButton10ActionPerformed);
        jPanel1.add(jButton10);

        jButton11.setBackground(new java.awt.Color(255, 153, 153));
        jButton11.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton11.setText("Exit");
        jButton11.addActionListener(this::jButton11ActionPerformed);
        jPanel1.add(jButton11);

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1240, 110, 190, 430));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/back2.png"))); // NOI18N
        jLabel7.setText("jLabel7");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(-40, -270, 3370, 5720));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        clearFields();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBookActionPerformed
        try {
            if (txtAttendeeId.getText().trim().isEmpty() ||
                    txtName.getText().trim().isEmpty() ||
                    txtPrice.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int attendeeId = Integer.parseInt(txtAttendeeId.getText().trim());
            String fullName = txtName.getText().trim();
            String ticketType = cmbTicketType.getSelectedItem().toString().trim();
            if (ticketType.isEmpty()) {
                ticketType = "Standard";
            }
            double price = Double.parseDouble(txtPrice.getText().trim());

            String[] nameParts = fullName.split(" ", 2);
            String firstName = nameParts[0];
            String lastName = (nameParts.length > 1) ? nameParts[1] : "";

            Attendee attendee = new Attendee(attendeeId, firstName, lastName, "N/A", "N/A", "Attendee");
            EventManager manager = EventManager.getInstance();

            Event targetEvent = manager.findEventById(101);
            if (targetEvent == null) {
                Event[] allEvents = manager.getAllEvents();
                targetEvent = (allEvents.length > 0)
                        ? allEvents[0]
                        : new Event(101, "AI Tech Conference", "Tech", "2026-10-15", "2026-10-16", new Venue(1, "Main Hall", 150, "Building A"));
            }

            int nextId = manager.generateNextId();
            manager.registerAttendeeToEvent(nextId, nextId, "2026-09-10", ticketType, price, attendee, targetEvent);

            loadTableData();
            JOptionPane.showMessageDialog(this, "Ticket Booked Successfully! Ticket ID: " + nextId, "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Attendee ID and Price must be valid numbers!", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (CapacityExceededException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Registration Denied", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnBookActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        String input = JOptionPane.showInputDialog(this, "Enter Ticket ID or Attendee ID to search:");
        if (input == null || input.trim().isEmpty()) {
            return;
        }
        try {
            int searchId = Integer.parseInt(input.trim());
            EventManager manager = EventManager.getInstance();
            Ticket found = manager.findTicketById(searchId);

            if (found == null) {
                for (Ticket t : manager.getAllTickets()) {
                    if (t.getRegistration() != null && t.getRegistration().getAttendee() != null
                            && t.getRegistration().getAttendee().getId() == searchId) {
                        found = t;
                        break;
                    }
                }
            }

            if (found != null) {
                selectedTicketId = found.getTicketId();
                int attendeeId = (found.getRegistration() != null && found.getRegistration().getAttendee() != null)
                        ? found.getRegistration().getAttendee().getId() : 0;
                String attendeeName = (found.getRegistration() != null && found.getRegistration().getAttendee() != null)
                        ? found.getRegistration().getAttendee().getFullName() : "N/A";

                txtAttendeeId.setText(String.valueOf(attendeeId));
                txtName.setText(attendeeName);
                cmbTicketType.setSelectedItem(found.getTicketType());
                txtPrice.setText(String.valueOf(found.getPrice()));

                JOptionPane.showMessageDialog(this,
                        "Ticket Found:\nTicket ID: " + found.getTicketId() +
                                "\nAttendee ID: " + attendeeId +
                                "\nAttendee: " + attendeeName +
                                "\nType: " + found.getTicketType() +
                                "\nPrice: $" + found.getPrice(),
                        "Search Result", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Ticket not found!", "Search Result", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID must be a valid number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {
        int ticketId = selectedTicketId;
        if (ticketId == -1) {
            String input = JOptionPane.showInputDialog(this, "Select a row or enter Ticket ID to update:");
            if (input == null || input.trim().isEmpty()) {
                return;
            }
            try {
                ticketId = Integer.parseInt(input.trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ticket ID must be a valid number!", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        try {
            String fullName = txtName.getText().trim();
            String ticketType = cmbTicketType.getSelectedItem().toString().trim();
            double price = txtPrice.getText().trim().isEmpty() ? -1 : Double.parseDouble(txtPrice.getText().trim());

            if (EventManager.getInstance().updateTicket(ticketId, fullName, ticketType, price)) {
                loadTableData();
                JOptionPane.showMessageDialog(this, "Ticket #" + ticketId + " updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Ticket ID not found!", "Update Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Price must be a valid number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        int ticketId = selectedTicketId;
        if (ticketId == -1) {
            String input = JOptionPane.showInputDialog(this, "Select a row or enter Ticket ID to delete:");
            if (input == null || input.trim().isEmpty()) {
                return;
            }
            try {
                ticketId = Integer.parseInt(input.trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ticket ID must be a valid number!", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        if (EventManager.getInstance().deleteTicket(ticketId)) {
            loadTableData();
            JOptionPane.showMessageDialog(this, "Ticket #" + ticketId + " deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Ticket ID not found!", "Delete Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        selectedTicketId = -1;
        txtAttendeeId.setText("");
        txtName.setText("");
        txtPrice.setText("25.0");
        cmbTicketType.setSelectedIndex(0);
        tblTickets.clearSelection();
    }

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        this.dispose();
        new MainMenu().setVisible(true);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        this.dispose();
        new EventDashboard().setVisible(true);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        this.dispose();
        new RegistrationView().setVisible(true);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        this.dispose();
        new SpeakerSessionView().setVisible(true);
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        this.dispose();
        new VenueManagementView().setVisible(true);
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        this.dispose();
        new ReportsAnalyticsView().setVisible(true);
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        this.dispose();
        new TicketBadgeView().setVisible(true);
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        this.dispose();
        new LoginView().setVisible(true);
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jButton11ActionPerformed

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

        java.awt.EventQueue.invokeLater(() -> new RegistrationView().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBook;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cmbTicketType;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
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
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tblTickets;
    private javax.swing.JTextField txtAttendeeId;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtPrice;
    // End of variables declaration//GEN-END:variables
}