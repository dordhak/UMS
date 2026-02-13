package university.management.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherDetails extends JFrame implements ActionListener {

    Choice cUsername;
    JTable table;
    JButton search, add, update, cancel, deleteBtn;
    DefaultTableModel model;
    String[] columnNames = {"Username", "Password", "Name", "Gender", "Email", "Phone", "Age"};
    
    TeacherDetails() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setTitle("Teacher Management System");
        
        JLabel heading = new JLabel("Search by Username");
        heading.setBounds(20, 20, 150, 20);
        add(heading);
        
        cUsername = new Choice();
        cUsername.setBounds(180, 20, 150, 20);
        add(cUsername);
        
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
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
        try (BufferedReader br = new BufferedReader(new FileReader("teachers.txt"))) {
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
        } catch (Exception e) { System.out.println("teachers.txt not found."); }
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            loadData(cUsername.getSelectedItem());
        } else if (ae.getSource() == add) {
            setVisible(false);
            new AddTeacher();
        } else if (ae.getSource() == update) {
            setVisible(false);
            new UpdateTeacher();
        } else if (ae.getSource() == deleteBtn) {
            int[] selectedRows = table.getSelectedRows();
            if (selectedRows.length == 0) {
                JOptionPane.showMessageDialog(this, "Please select rows to delete.");
                return;
            }

            if (JOptionPane.showConfirmDialog(this, "Delete " + selectedRows.length + " teacher(s)?") == JOptionPane.YES_OPTION) {
                List<String> ids = new ArrayList<>();
                for (int row : selectedRows) ids.add(table.getValueAt(row, 0).toString());
                performMultipleDelete(ids, "teachers.txt", selectedRows);
            }
        } else {
            setVisible(false);
        }
    }

    private void performMultipleDelete(List<String> ids, String filename, int[] selectedRows) {
        List<String> remaining = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;
            while ((line = br.readLine()) != null) {
                if (!ids.contains(line.split("\\|")[0])) remaining.add(line);
            }
            br.close();

            BufferedWriter bw = new BufferedWriter(new FileWriter(filename));
            for (String s : remaining) { bw.write(s); bw.newLine(); }
            bw.close();

            for (int i = selectedRows.length - 1; i >= 0; i--) model.removeRow(selectedRows[i]);
            JOptionPane.showMessageDialog(this, ids.size() + " Teacher(s) Deleted Successfully");
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void main(String[] args) { new TeacherDetails(); }
}