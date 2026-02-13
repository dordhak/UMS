package university.management.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDetails extends JFrame implements ActionListener {

    Choice cUsername;
    JTable table;
    JButton search, add, update, cancel, deleteBtn;
    DefaultTableModel model;
    String[] columnNames = {"Username", "Password", "Name", "Gender", "Email", "Phone", "Age"};
    
    StudentDetails() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setTitle("Student Management System");
        
        JLabel heading = new JLabel("Search by Username");
        heading.setBounds(20, 20, 150, 20);
        add(heading);
        
        cUsername = new Choice();
        cUsername.setBounds(180, 20, 150, 20);
        add(cUsername);
        
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);
        loadData(""); 

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 100, 900, 560);
        add(jsp);
        
        search = new JButton("Search");
        search.setBounds(20, 70, 80, 20);
        search.addActionListener(this);
        add(search);
        
        add = new JButton("Add");
        add.setBounds(120, 70, 80, 20);
        add.addActionListener(this);
        add(add);
        
        update = new JButton("Update");
        update.setBounds(220, 70, 80, 20);
        update.addActionListener(this);
        add(update);
        
        deleteBtn = new JButton("Delete Selected");
        deleteBtn.setBounds(320, 70, 150, 20);
        deleteBtn.setBackground(Color.RED);
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.addActionListener(this);
        add(deleteBtn);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(490, 70, 80, 20);
        cancel.addActionListener(this);
        add(cancel);
        
        setSize(900, 700);
        setLocation(300, 100);
        setVisible(true);
    }
    
    private void loadData(String filterUsername) {
        model.setRowCount(0);
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                if (filterUsername.isEmpty()) {
                    cUsername.add(data[0]);
                    model.addRow(data);
                } else if (data[0].equals(filterUsername)) {
                    model.addRow(data);
                }
            }
        } catch (Exception e) { System.out.println("students.txt not found."); }
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            loadData(cUsername.getSelectedItem());
        } else if (ae.getSource() == add) {
            setVisible(false);
            new AddStudent();
        } else if (ae.getSource() == update) {
            setVisible(false);
            new UpdateStudent();
        } else if (ae.getSource() == deleteBtn) {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a student from the table.");
                return;
            }
            String id = table.getValueAt(row, 0).toString();
            if (JOptionPane.showConfirmDialog(this, "Delete " + id + "?") == JOptionPane.YES_OPTION) {
                performTableDelete(id, "students.txt", row);
            }
        } else {
            setVisible(false);
        }
    }

    private void performTableDelete(String id, String filename, int row) {
        List<String> remaining = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.split("\\|")[0].equals(id)) remaining.add(line);
            }
            br.close();

            BufferedWriter bw = new BufferedWriter(new FileWriter(filename));
            for (String s : remaining) { bw.write(s); bw.newLine(); }
            bw.close();

            model.removeRow(row);
            JOptionPane.showMessageDialog(this, "Record Deleted Successfully");
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void main(String[] args) { new StudentDetails(); }
}