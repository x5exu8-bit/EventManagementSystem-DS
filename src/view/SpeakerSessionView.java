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
import model.Session;
import model.Speaker;
import service.EventManager;

public class SpeakerSessionView extends javax.swing.JFrame {

    private DefaultTableModel tableModel;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SpeakerSessionView.class.getName());

    public SpeakerSessionView() {
        initComponents();
        this.setLocationRelativeTo(null);

        initTable();
        setupDataStructureButtons();
        loadSessionData();
    }

    private void initTable() {
        tableModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableModel.addColumn("Session ID");
        tableModel.addColumn("Session Title");
        tableModel.addColumn("Speaker Name");
        tableModel.addColumn("Specialization");
        tableModel.addColumn("Time / Duration");
        tblSessions.setModel(tableModel);

        tblSessions.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int viewRow = tblSessions.getSelectedRow();
                if (viewRow >= 0) {
                    int row = tblSessions.convertRowIndexToModel(viewRow);
                    txtSessionId.setText(tableModel.getValueAt(row, 0).toString());
                    txtSessionTitle.setText(tableModel.getValueAt(row, 1).toString());
                    txtSpeakerName.setText(tableModel.getValueAt(row, 2).toString());
                    txtSpecialization.setText(tableModel.getValueAt(row, 3).toString());
                    txtSessionTime.setText(tableModel.getValueAt(row, 4).toString());
                }
            }
        });
    }

    private void setupDataStructureButtons() {
        JButton btnSearch = new JButton("Search Session");
        btnSearch.setBackground(new Color(255, 153, 153));
        btnSearch.addActionListener(e -> searchSessionAction());
        getContentPane().add(btnSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(565, 510, 125, 25));
        getContentPane().setComponentZOrder(btnSearch, 0);

        JButton btnUpdate = new JButton("Update Session");
        btnUpdate.setBackground(new Color(255, 153, 153));
        btnUpdate.addActionListener(e -> updateSessionAction());
        getContentPane().add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 510, 125, 25));
        getContentPane().setComponentZOrder(btnUpdate, 0);

        JButton btnDelete = new JButton("Delete Session");
        btnDelete.setBackground(new Color(255, 153, 153));
        btnDelete.addActionListener(e -> deleteSessionAction());
        getContentPane().add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(835, 510, 125, 25));
        getContentPane().setComponentZOrder(btnDelete, 0);

        revalidate();
        repaint();
    }

    private void loadSessionData() {
        tableModel.setRowCount(0);
        for (Session s : EventManager.getInstance().getAllSessions()) {
            Speaker firstSpeaker = s.getFirstSpeaker();
            String speakerName = (firstSpeaker == null) ? "General Speaker" : firstSpeaker.getFullName();
            String specialization = (firstSpeaker == null) ? "General" : firstSpeaker.getSpecialization();
            String time = (s.getEndTime() == null || s.getEndTime().isEmpty())
                    ? s.getStartTime()
                    : s.getStartTime() + " - " + s.getEndTime();
            tableModel.addRow(new Object[]{
                    s.getSessionId(),
                    s.getTitle(),
                    speakerName,
                    specialization,
                    time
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
        txtSessionId = new javax.swing.JTextField();
        txtSessionTitle = new javax.swing.JTextField();
        txtSpeakerName = new javax.swing.JTextField();
        txtSpecialization = new javax.swing.JTextField();
        txtSessionTime = new javax.swing.JTextField();
        btnAddSession = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSessions = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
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

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel1.setText("Session ID:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 130, 150, 45));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel2.setText("Session Title:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 200, 150, 50));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel3.setText("Speaker Name:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 280, 150, 55));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel4.setText("Specialization:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 360, 150, 53));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel5.setText("Time / Duration:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 440, 150, 53));

        txtSessionId.setBackground(new java.awt.Color(255, 204, 204));
        getContentPane().add(txtSessionId, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 130, 161, 45));

        txtSessionTitle.setBackground(new java.awt.Color(255, 204, 204));
        getContentPane().add(txtSessionTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 200, 161, 50));

        txtSpeakerName.setBackground(new java.awt.Color(255, 204, 204));
        getContentPane().add(txtSpeakerName, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 280, 161, 51));

        txtSpecialization.setBackground(new java.awt.Color(255, 204, 204));
        getContentPane().add(txtSpecialization, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 360, 161, 53));

        txtSessionTime.setBackground(new java.awt.Color(255, 204, 204));
        txtSessionTime.setText("10:00 AM - 11:30 AM");
        txtSessionTime.addActionListener(this::txtSessionTimeActionPerformed);
        getContentPane().add(txtSessionTime, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 440, 161, 53));

        btnAddSession.setBackground(new java.awt.Color(255, 153, 153));
        btnAddSession.setText("Add Session");
        btnAddSession.addActionListener(this::btnAddSessionActionPerformed);
        getContentPane().add(btnAddSession, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 510, -1, -1));

        btnClear.setBackground(new java.awt.Color(255, 153, 153));
        btnClear.setText("Clear");
        btnClear.addActionListener(this::btnClearActionPerformed);
        getContentPane().add(btnClear, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 510, -1, -1));

        tblSessions.setAutoCreateRowSorter(true);
        tblSessions.setBackground(new java.awt.Color(233, 208, 209));
        tblSessions.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblSessions);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 560, 698, 210));

        jLabel6.setFont(new java.awt.Font("Imprint MT Shadow", 3, 48)); // NOI18N
        jLabel6.setText("Conference Agenda & Speaker Directory");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 10, 900, 90));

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

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1300, 110, -1, 350));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/back2.png"))); // NOI18N
        jLabel8.setText("jLabel8");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(-60, -290, 3890, 5690));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtSessionTimeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSessionTimeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSessionTimeActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        clearFields();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnAddSessionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddSessionActionPerformed
        try {
            if (txtSessionId.getText().trim().isEmpty() ||
                    txtSessionTitle.getText().trim().isEmpty() ||
                    txtSessionTime.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all required fields!", "Input Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int sessionId = Integer.parseInt(txtSessionId.getText().trim());
            String title = txtSessionTitle.getText().trim();
            String speakerName = txtSpeakerName.getText().trim();
            String specialization = txtSpecialization.getText().trim();
            String timeString = txtSessionTime.getText().trim();

            String startTime = timeString;
            String endTime = "";
            if (timeString.contains("-")) {
                String[] times = timeString.split("-", 2);
                startTime = times[0].trim();
                endTime = times[1].trim();
            }

            Session session = new Session(sessionId, title, startTime, endTime);
            if (!speakerName.isEmpty()) {
                String[] parts = speakerName.split(" ", 2);
                String first = parts[0];
                String last = parts.length > 1 ? parts[1] : "";
                session.addSpeaker(new Speaker(sessionId, first, last, "N/A", "N/A",
                        specialization.isEmpty() ? "General" : specialization));
            }

            if (!EventManager.getInstance().addSession(session)) {
                JOptionPane.showMessageDialog(this, "Session ID already exists!", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                return;
            }

            loadSessionData();
            JOptionPane.showMessageDialog(this, "Session Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Session ID must be a numeric number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddSessionActionPerformed

    private void searchSessionAction() {
        String input = txtSessionId.getText().trim();
        if (input.isEmpty()) {
            input = JOptionPane.showInputDialog(this, "Enter Session ID to search:");
            if (input == null || input.trim().isEmpty()) {
                return;
            }
        }
        try {
            int sessionId = Integer.parseInt(input.trim());
            Session found = EventManager.getInstance().findSessionById(sessionId);
            if (found != null) {
                Speaker first = found.getFirstSpeaker();
                String speakerName = (first == null) ? "General Speaker" : first.getFullName();
                String specialization = (first == null) ? "General" : first.getSpecialization();
                String time = (found.getEndTime() == null || found.getEndTime().isEmpty())
                        ? found.getStartTime()
                        : found.getStartTime() + " - " + found.getEndTime();

                txtSessionId.setText(String.valueOf(found.getSessionId()));
                txtSessionTitle.setText(found.getTitle());
                txtSpeakerName.setText(speakerName);
                txtSpecialization.setText(specialization);
                txtSessionTime.setText(time);

                JOptionPane.showMessageDialog(this,
                        "Session Found:\nID: " + found.getSessionId() +
                                "\nTitle: " + found.getTitle() +
                                "\nSpeaker: " + speakerName +
                                "\nTime: " + time,
                        "Search Result", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Session not found!", "Search Result", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Session ID must be a numeric number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateSessionAction() {
        try {
            if (txtSessionId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter or select a Session ID to update!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int sessionId = Integer.parseInt(txtSessionId.getText().trim());
            String title = txtSessionTitle.getText().trim();
            String speakerName = txtSpeakerName.getText().trim();
            String specialization = txtSpecialization.getText().trim();
            String timeString = txtSessionTime.getText().trim();

            String startTime = timeString;
            String endTime = "";
            if (timeString.contains("-")) {
                String[] times = timeString.split("-", 2);
                startTime = times[0].trim();
                endTime = times[1].trim();
            }

            if (EventManager.getInstance().updateSession(sessionId, title, speakerName, specialization, startTime, endTime)) {
                loadSessionData();
                JOptionPane.showMessageDialog(this, "Session updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Session ID not found!", "Update Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Session ID must be a numeric number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSessionAction() {
        String input = txtSessionId.getText().trim();
        if (input.isEmpty()) {
            input = JOptionPane.showInputDialog(this, "Enter Session ID to delete:");
            if (input == null || input.trim().isEmpty()) {
                return;
            }
        }
        try {
            int sessionId = Integer.parseInt(input.trim());
            if (EventManager.getInstance().deleteSession(sessionId)) {
                loadSessionData();
                JOptionPane.showMessageDialog(this, "Session deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Session ID not found!", "Delete Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Session ID must be a numeric number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        txtSessionId.setText("");
        txtSessionTitle.setText("");
        txtSpeakerName.setText("");
        txtSpecialization.setText("");
        txtSessionTime.setText("10:00 AM - 11:30 AM");
        tblSessions.clearSelection();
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

        java.awt.EventQueue.invokeLater(() -> new SpeakerSessionView().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddSession;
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
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblSessions;
    private javax.swing.JTextField txtSessionId;
    private javax.swing.JTextField txtSessionTime;
    private javax.swing.JTextField txtSessionTitle;
    private javax.swing.JTextField txtSpeakerName;
    private javax.swing.JTextField txtSpecialization;
    // End of variables declaration//GEN-END:variables
}