/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;

/**
 *
 * @author D E L L
 */
/*public class allDonorDetails {
    
}*/
import java.sql.*;
import javax.swing.*;
import net.proteanit.sql.DbUtils;

public class allDonorDetails extends javax.swing.JFrame {

    public allDonorDetails() {
        initComponents();
    }

    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jSeparator2 = new javax.swing.JSeparator();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(340, 130));
        setUndecorated(true);
        setLayout(null);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 36));
        jLabel1.setText("All Donor Details");
        jLabel1.setBounds(191, 13, 400, 40);
        add(jLabel1);

        jSeparator1.setBounds(12, 64, 676, 10);
        add(jSeparator1);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String[] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);
        jScrollPane1.setBounds(12, 81, 676, 351);
        add(jScrollPane1);

        jSeparator2.setBounds(12, 439, 676, 10);
        add(jSeparator2);

        jButton1.setFont(new java.awt.Font("Tahoma", 1, 14));
        jButton1.setIcon(new javax.swing.ImageIcon("C:/Users/janan/Downloads/BBMS ICON/BBMS ICON/print.png"));
        jButton1.setText("Print");
        jButton1.setBounds(12, 462, 120, 30);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                try {
                    jTable1.print(JTable.PrintMode.NORMAL);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e);
                }
            }
        });
        add(jButton1);

        jButton2.setFont(new java.awt.Font("Tahoma", 1, 14));
        jButton2.setIcon(new javax.swing.ImageIcon(""));
        jButton2.setText("Close");
        jButton2.setBounds(593, 462, 100, 30);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                setVisible(false);
            }
        });
        add(jButton2);

        jLabel2.setIcon(new javax.swing.ImageIcon("C:/Users/janan/Downloads/BBMS ICON/BBMS ICON/all page background image.png"));
        jLabel2.setBounds(0, 0, 700, 500);
        add(jLabel2);

        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                try {
                    Connection con = Project.ConnectionProvider.getCon();
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("select * from donor");
                    jTable1.setAutoResizeMode(jTable1.AUTO_RESIZE_OFF);
                    jTable1.setModel(DbUtils.resultSetToTableModel(rs));
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e);
                }
            }
        });

        setSize(700, 520);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new allDonorDetails().setVisible(true);
        });
    }

    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTable jTable1;
}
