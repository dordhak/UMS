package university.management.system;

import javax.swing.*;
import java.io.*;

public class AL_AddModule extends javax.swing.JFrame {
    private javax.swing.JTextField txtCode;
    private javax.swing.JTextField txtName;

    public AL_AddModule() {
        initComponents();
        setTitle("Add Module");
        setSize(500, 320);
        setLayout(null);
        setLocationRelativeTo(null);

        javax.swing.JLabel lblCode = new javax.swing.JLabel("Module Code:");
        lblCode.setBounds(40, 40, 120, 25);
        add(lblCode);

        txtCode = new javax.swing.JTextField();
        txtCode.setBounds(170, 40, 250, 25);
        add(txtCode);

        javax.swing.JLabel lblName = new javax.swing.JLabel("Module Name:");
        lblName.setBounds(40, 80, 120, 25);
        add(lblName);

        txtName = new javax.swing.JTextField();
        txtName.setBounds(170, 80, 250, 25);
        add(txtName);

        javax.swing.JButton btnSave = new javax.swing.JButton("Save");
        btnSave.setBounds(170, 130, 100, 30);
        add(btnSave);

        javax.swing.JButton btnClose = new javax.swing.JButton("Close");
        btnClose.setBounds(320, 130, 100, 30);
        add(btnClose);

        btnClose.addActionListener(e -> dispose());

        btnSave.addActionListener(e -> {
            String code = txtCode.getText().trim();
            String name = txtName.getText().trim();

            if (code.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill in all fields.");
                return;
            }

            // Sync: Write to BOTH files
            String[] files = {"src/modules/modules.txt", "src/modules/subjects.txt"};
            try {
                for (String path : files) {
                    try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(path, true)))) {
                        out.println(code + "|" + name);
                    }
                }
                JOptionPane.showMessageDialog(null, "Module saved and synced to both files!");
                txtCode.setText("");
                txtName.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGap(0, 400, Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGap(0, 300, Short.MAX_VALUE));
        pack();
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new AL_AddModule().setVisible(true));
    }
}