import javax.swing.table.TableModel;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author abdhu
 */
public class SummaryFrame extends javax.swing.JFrame {
    
    private final TableModel model;

    public SummaryFrame(javax.swing.table.TableModel tableModel) {
        initComponents();
        this.model = tableModel;
        calculateStats();
    }

    private SummaryFrame() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
private void calculateStats() {
    int totalEmp = model.getRowCount();
    double totalPayroll = 0;
    int itCount = 0;
    int hrCount = 0;
    int accCount = 0;

    System.out.println("DEBUG: Starting calculation for " + totalEmp + " rows.");

    for (int i = 0; i < totalEmp; i++) {
        try {
            Object salaryObj = model.getValueAt(i, 2); 
            if (salaryObj != null) {
                String salaryStr = salaryObj.toString().trim();
                double salary = Double.parseDouble(salaryStr);
                totalPayroll += salary;
                System.out.println("Row " + i + " Salary found: " + salary);
            }
            
            Object deptObj = model.getValueAt(i, 3);
            if (deptObj != null) {
                String dept = deptObj.toString().trim();
                if (dept.equalsIgnoreCase("IT")) itCount++;
                else if (dept.equalsIgnoreCase("HR")) hrCount++;
                else if (dept.equalsIgnoreCase("Accounts")) accCount++;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error at row " + i + ": " + e.getMessage());
        }
    }

    double average = (totalEmp > 0) ? (totalPayroll / totalEmp) : 0;
    
    lblTotalCount.setText("" + totalEmp);
    lblTotalPayroll.setText(String.format("%.2f", totalPayroll));
    lblAverage.setText(String.format("%.2f", average));
    lblITCount.setText("" + itCount);
    lblHRCount.setText("" + hrCount);
    lblAccCount.setText("" + accCount);
    
    System.out.println("DEBUG: Final Payroll: " + totalPayroll);
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnClose = new javax.swing.JButton();
        btnUpdateStats = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        lblTotalCount = new javax.swing.JLabel();
        lblTotalPayroll = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblAverage = new javax.swing.JLabel();
        lblITCount = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblHRCount = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        lblAccCount = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(0, 119, 198));
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(67, 98, 130));
        jPanel1.setLayout(null);

        btnClose.setBackground(new java.awt.Color(255, 204, 204));
        btnClose.setText("Close");
        btnClose.addActionListener(this::btnCloseActionPerformed);
        jPanel1.add(btnClose);
        btnClose.setBounds(1140, 580, 100, 30);

        btnUpdateStats.setBackground(new java.awt.Color(255, 204, 204));
        btnUpdateStats.setText("Refresh");
        btnUpdateStats.addActionListener(this::btnUpdateStatsActionPerformed);
        jPanel1.add(btnUpdateStats);
        btnUpdateStats.setBounds(1030, 580, 90, 30);

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 204));
        jLabel1.setText("Business Inteligance Summary");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(270, 10, 600, 48);

        lblTotalCount.setText("0");
        jPanel1.add(lblTotalCount);
        lblTotalCount.setBounds(540, 140, 50, 16);

        lblTotalPayroll.setText("0");
        jPanel1.add(lblTotalPayroll);
        lblTotalPayroll.setBounds(540, 210, 140, 16);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(204, 204, 204));
        jLabel3.setText("Payroll Sum");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(210, 200, 160, 25);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 204));
        jLabel2.setText("Total Employee Count");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(200, 130, 220, 25);

        lblAverage.setText("0");
        jPanel1.add(lblAverage);
        lblAverage.setBounds(540, 290, 78, 16);

        lblITCount.setText("0");
        jPanel1.add(lblITCount);
        lblITCount.setBounds(540, 370, 15, 20);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(204, 204, 204));
        jLabel5.setText("IT Department");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(210, 370, 150, 25);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(204, 204, 204));
        jLabel4.setText("Average");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(210, 280, 110, 25);

        lblHRCount.setText("0");
        jPanel1.add(lblHRCount);
        lblHRCount.setBounds(540, 460, 15, 16);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(204, 204, 204));
        jLabel6.setText("HR Department");
        jPanel1.add(jLabel6);
        jLabel6.setBounds(210, 450, 160, 25);

        jLabel7.setBackground(new java.awt.Color(204, 204, 204));
        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(204, 204, 204));
        jLabel7.setText("Accounts Department");
        jPanel1.add(jLabel7);
        jLabel7.setBounds(210, 530, 200, 25);

        lblAccCount.setText("0");
        jPanel1.add(lblAccCount);
        lblAccCount.setBounds(540, 540, 7, 16);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 1320, 700);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnUpdateStatsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateStatsActionPerformed
        if (this.model != null) {
        calculateStats();         
        this.revalidate();
        this.repaint();
        
        System.out.println("Refresh successful at: " + new java.util.Date());
    }
    }//GEN-LAST:event_btnUpdateStatsActionPerformed

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnCloseActionPerformed

    public static void main(String args[]) {
        
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new SummaryFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnUpdateStats;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblAccCount;
    private javax.swing.JLabel lblAverage;
    private javax.swing.JLabel lblHRCount;
    private javax.swing.JLabel lblITCount;
    private javax.swing.JLabel lblTotalCount;
    private javax.swing.JLabel lblTotalPayroll;
    // End of variables declaration//GEN-END:variables
}
