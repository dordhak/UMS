package university.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
import java.io.*;

public class ExaminationDetails extends JFrame implements ActionListener {

    JTextField search;
    JComboBox<String> semesterSelect;
    JButton submit, cancel;
    JTable table;
    DefaultTableModel model;
    String[] columnNames = {"ID/User", "Password", "Name", "Gender", "Email", "Phone", "Age"};

    ExaminationDetails() {
        setSize(1000, 475);
        setLocationRelativeTo(null); 
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setTitle("Examination Management - Asia Pacific University");
        
        JLabel heading = new JLabel("Check Results Portal");
        heading.setBounds(80, 15, 600, 50);
        heading.setFont(new Font("Tahoma", Font.BOLD, 24));
        add(heading);

        JLabel lblSemester = new JLabel("Select Semester:");
        lblSemester.setBounds(80, 70, 120, 20);
        add(lblSemester);

        String[] semesters = {
            "--- Select Semester ---", "Semester 1", "Semester 2", 
            "Semester 3", "Semester 4", "Semester 5", 
            "Semester 6", "Semester 7", "Semester 8"
        };
        semesterSelect = new JComboBox<>(semesters);
        semesterSelect.setBounds(210, 70, 200, 20);
        add(semesterSelect);
        
        search = new JTextField();
        search.setBounds(80, 100, 200, 30);
        search.setToolTipText("Enter Student ID");
        search.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(search);
        
        submit = new JButton("View Result");
        submit.setBounds(300, 100, 120, 30);
        submit.setBackground(new Color(3, 59, 90));
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);
        
        cancel = new JButton("Back");
        cancel.setBounds(440, 100, 120, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);
        
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);
        table.setRowHeight(25);
        
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(20, 150, 940, 270);
        add(jsp);
        
        loadStudentData();
        
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent me) {
                int row = table.getSelectedRow();
                if(row != -1) {
                    search.setText(table.getValueAt(row, 0).toString());
                }
            }
        });
        
        setVisible(true);
    }

    private void loadStudentData() {
        model.setRowCount(0);
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                model.addRow(line.split("\\|"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "students.txt not found!");
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String id = search.getText().trim();
            String sem = (String) semesterSelect.getSelectedItem();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select a student ID.");
            } else if (sem.equals("--- Select Semester ---")) {
                JOptionPane.showMessageDialog(this, "Please select a semester.");
            } else {
                // Ensure ViewResults class exists and takes (String, String)
                new ViewResults(id, sem).setVisible(true);
            }
        } else {
            dispose();
        }
    }

    public static void main(String[] args) {
        new ExaminationDetails();
    }
}