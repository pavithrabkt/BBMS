/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;

import javax.swing.*;
import java.awt.event.*;
public class Home extends javax.swing.JFrame {
    public Home() {
        initComponents();
    }

    private void initComponents() {
        jLabel1 = new JLabel();
        jMenuBar1 = new JMenuBar();
        jMenu1 = new JMenu();
        jMenuItem1 = new JMenuItem();
        jSeparator1 = new JPopupMenu.Separator();
        jMenuItem2 = new JMenuItem();
        jSeparator2 = new JPopupMenu.Separator();
        jMenuItem3 = new JMenuItem();
        jMenu2 = new JMenu();
        jMenuItem4 = new JMenuItem();
        jMenuItem5 = new JMenuItem();
        jMenu3 = new JMenu();
        jMenuItem6 = new JMenuItem();
        jSeparator3 = new JPopupMenu.Separator();
        jMenuItem7 = new JMenuItem();
        jSeparator4 = new JPopupMenu.Separator();
        jMenuItem8 = new JMenuItem();
        jMenu4 = new JMenu();
        jMenuItem9 = new JMenuItem();
        jMenu5 = new JMenu();
        jMenuItem10 = new JMenuItem();
        jSeparator5 = new JPopupMenu.Separator();
        jMenuItem11 = new JMenuItem();

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setLayout(null);

        jLabel1.setIcon(new ImageIcon("C:\\Users\\D E L L\\Documents\\NetBeansProjects\\BBMS\\src\\Project\\images\\home.JPEG"));
        jLabel1.setBounds(0, -120, 1590, 1020);
        add(jLabel1);

        jMenu1.setText("Donor");
        jMenuItem1.setText("Add New");
        jMenuItem1.addActionListener(e -> new addNewDonor2().setVisible(true));
        jMenu1.add(jMenuItem1);
        jMenu1.add(jSeparator1);

        jMenuItem2.setText("Update Details");
        jMenuItem2.addActionListener(e -> new updateDetailsDonor().setVisible(true));
        jMenu1.add(jMenuItem2);
        jMenu1.add(jSeparator2);

        jMenuItem3.setText("All Donor Details");
        jMenuItem3.addActionListener(e -> new allDonorDetails().setVisible(true));
        jMenu1.add(jMenuItem3);
        jMenuBar1.add(jMenu1);

        jMenu2.setText("Search Blood Donor");
        jMenuItem4.setText("Location");
        jMenuItem4.addActionListener(e -> new searchBloodDonorLocation().setVisible(true));
        jMenu2.add(jMenuItem4);
        jMenuItem5.setText("Blood Group");
        jMenuItem5.addActionListener(e -> new searchBloodDonorBloodGroup().setVisible(true));
        jMenu2.add(jMenuItem5);
        jMenuBar1.add(jMenu2);

        jMenu3.setText("Stock");
        jMenuItem6.setText("Increase");
        jMenuItem6.addActionListener(e -> new stockIncrease().setVisible(true));
        jMenu3.add(jMenuItem6);
        jMenu3.add(jSeparator3);

        jMenuItem7.setText("Decrease");
        jMenuItem7.addActionListener(e -> new stockDecrease().setVisible(true));
        jMenu3.add(jMenuItem7);
        jMenu3.add(jSeparator4);

        jMenuItem8.setText("Details");
        jMenuItem8.addActionListener(e -> new stockDetails().setVisible(true));
        jMenu3.add(jMenuItem8);
        jMenuBar1.add(jMenu3);

        jMenu4.setText("Delete Donor");
        jMenuItem9.setText("Delete Donor");
        jMenuItem9.addActionListener(e -> new deleteDonor().setVisible(true));
        jMenu4.add(jMenuItem9);
        jMenuBar1.add(jMenu4);

        jMenu5.setText("Exit");
        jMenuItem10.setText("Logout");
        jMenuItem10.addActionListener(e -> {
            int a = JOptionPane.showConfirmDialog(null, "Do you want to logout?", "Select", JOptionPane.YES_NO_OPTION);
            if (a == 0) {
                setVisible(false);
                new Login().setVisible(true);
            }
        });
        jMenu5.add(jMenuItem10);
        jMenu5.add(jSeparator5);

        jMenuItem11.setText("Exit Application");
        jMenuItem11.addActionListener(e -> {
            int a = JOptionPane.showConfirmDialog(null, "Do you want to close application", "Select", JOptionPane.YES_NO_OPTION);
            if (a == 0) System.exit(0);
        });
        jMenu5.add(jMenuItem11);
        jMenuBar1.add(jMenu5);

        setJMenuBar(jMenuBar1);
        setSize(1600, 900);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Home().setVisible(true));
    }

    // Variables
    private JLabel jLabel1;
    private JMenu jMenu1, jMenu2, jMenu3, jMenu4, jMenu5;
    private JMenuBar jMenuBar1;
    private JMenuItem jMenuItem1, jMenuItem2, jMenuItem3, jMenuItem4, jMenuItem5,
                      jMenuItem6, jMenuItem7, jMenuItem8, jMenuItem9, jMenuItem10, jMenuItem11;
    private JPopupMenu.Separator jSeparator1, jSeparator2, jSeparator3, jSeparator4, jSeparator5;
}
