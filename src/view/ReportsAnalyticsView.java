/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import service.EventManager;

public class ReportsAnalyticsView extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ReportsAnalyticsView.class.getName());

    public ReportsAnalyticsView() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblTotalRevenue = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lblTotalAttendees = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblCapacityStatus = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtReportSummary = new javax.swing.JTextArea();
        btnGenerate = new javax.swing.JButton();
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
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Serif", 3, 48)); // NOI18N
        jLabel1.setText("Event Analytics & Financial Reports");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 20, 760, 68));

        jLabel2.setBackground(new java.awt.Color(255, 204, 204));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel2.setText("Total Revenue:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(56, 110, 142, 57));

        lblTotalRevenue.setBackground(new java.awt.Color(255, 204, 204));
        lblTotalRevenue.setText("$0.00");
        getContentPane().add(lblTotalRevenue, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 113, 114, 57));

        jLabel3.setBackground(new java.awt.Color(255, 204, 204));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel3.setText("Total Attendees:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(56, 193, -1, 46));

        lblTotalAttendees.setBackground(new java.awt.Color(255, 204, 204));
        lblTotalAttendees.setText("0");
        getContentPane().add(lblTotalAttendees, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 176, 114, 63));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel4.setText("Capacity Status:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(56, 268, 142, 62));

        lblCapacityStatus.setBackground(new java.awt.Color(255, 204, 204));
        lblCapacityStatus.setText("0%");
        getContentPane().add(lblCapacityStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 271, 170, 62));

        txtReportSummary.setEditable(false);
        txtReportSummary.setBackground(new java.awt.Color(233, 208, 209));
        txtReportSummary.setColumns(20);
        txtReportSummary.setRows(5);
        jScrollPane1.setViewportView(txtReportSummary);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(453, 120, 410, 300));

        btnGenerate.setBackground(new java.awt.Color(255, 153, 153));
        btnGenerate.setText("Generate / Refresh Report");
        btnGenerate.addActionListener(this::btnGenerateActionPerformed);
        getContentPane().add(btnGenerate, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 360, -1, -1));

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

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1170, 110, -1, 470));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/back2.png"))); // NOI18N
        jLabel6.setText("jLabel6");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(-64, -178, 4040, 5580));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGenerateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerateActionPerformed
        java.util.Locale.setDefault(java.util.Locale.US);
        EventManager manager = EventManager.getInstance();

        int totalAttendees = manager.getTotalTicketCount();
        double totalRevenue = manager.getTotalRevenue();
        int maxHallCapacity = manager.getTotalVenueCapacity();
        int totalEvents = manager.getEventCount();

        double occupancyRate = ((double) totalAttendees / maxHallCapacity) * 100.0;
        double averagePrice = totalAttendees > 0 ? (totalRevenue / totalAttendees) : 0.0;

        lblTotalRevenue.setText("$" + String.format("%.2f", totalRevenue));
        lblTotalAttendees.setText(totalAttendees + " Registered");
        lblCapacityStatus.setText(String.format("%.1f", occupancyRate) + "% Capacity Occupied");

        StringBuilder report = new StringBuilder();
        report.append("===================================================\n");
        report.append("       EVENT MANAGEMENT SYSTEM - EXECUTIVE REPORT\n");
        report.append("===================================================\n");
        report.append("Generated On: ").append(java.time.LocalDate.now()).append("\n");
        report.append("Active Events (Doubly Linked List): ").append(totalEvents).append("\n");
        report.append("Total Venues Capacity: ").append(maxHallCapacity).append("\n\n");
        report.append("------------- FINANCIAL SUMMARY -------------\n");
        report.append("Total Revenue Collected: $").append(String.format("%.2f", totalRevenue)).append("\n");
        report.append("Average Ticket Price: $").append(String.format("%.2f", averagePrice)).append("\n\n");
        report.append("------------- ATTENDANCE ANALYTICS -------------\n");
        report.append("Registered Attendees: ").append(totalAttendees).append("\n");
        report.append("Available Remaining Seats: ").append(Math.max(0, maxHallCapacity - totalAttendees)).append("\n");
        report.append("Venue Occupancy Status: ").append(String.format("%.1f", occupancyRate)).append("%\n");
        report.append("Risk Level: ").append(occupancyRate > 85 ? "HIGH (Almost Full)" : "NORMAL").append("\n");
        report.append("===================================================\n");

        txtReportSummary.setText(report.toString());
    }//GEN-LAST:event_btnGenerateActionPerformed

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

        java.awt.EventQueue.invokeLater(() -> new ReportsAnalyticsView().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGenerate;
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
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCapacityStatus;
    private javax.swing.JLabel lblTotalAttendees;
    private javax.swing.JLabel lblTotalRevenue;
    private javax.swing.JTextArea txtReportSummary;
    // End of variables declaration//GEN-END:variables
}