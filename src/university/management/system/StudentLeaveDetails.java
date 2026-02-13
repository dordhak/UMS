package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;
import java.io.*;
import javax.swing.table.DefaultTableModel;

public class StudentLeaveDetails extends JFrame implements ActionListener {

    Choice crollno;
    JTable table;
    JButton search, print, update, add, cancel;
    
    StudentLeaveDetails() {
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Search by Roll Number");
        heading.setBounds(20, 20, 150, 20);
        add(heading);
        
        crollno = new Choice();
        crollno.setBounds(180, 20, 150, 20);
        add(crollno);
        
// Replace the crollno population block
try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
    String line;
    while ((line = br.readLine()) != null) {
        String[] data = line.split("\\|");
        crollno.add(data[2]); // Roll No
    }
} catch (Exception e) { e.printStackTrace(); }

// Replace the table population block
String[] columnNames = {"Roll Number", "Date", "Duration"};
DefaultTableModel model = new DefaultTableModel(columnNames, 0);
table = new JTable(model);

try (BufferedReader br = new BufferedReader(new FileReader("studentleave.txt"))) {
    String line;
    while ((line = br.readLine()) != null) {
        String[] data = line.split("\\|");
        model.addRow(data);
    }
} catch (Exception e) { e.printStackTrace(); }
        
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 100, 900, 600);
        add(jsp);
        
        search = new JButton("Search");
        search.setBounds(20, 70, 80, 20);
        search.addActionListener(this);
        add(search);
        
        print = new JButton("Print");
        print.setBounds(120, 70, 80, 20);
        print.addActionListener(this);
        add(print);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(220, 70, 80, 20);
        cancel.addActionListener(this);
        add(cancel);
        
        setSize(900, 700);
        setLocation(300, 100);
        setVisible(true);
    }
    
public void actionPerformed(ActionEvent ae) {
    if (ae.getSource() == search) {
        String selectedRoll = crollno.getSelectedItem();
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); // Clear current table data

        try (BufferedReader br = new BufferedReader(new FileReader("studentleave.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data[0].equals(selectedRoll)) {
                    model.addRow(data);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        
    } else if (ae.getSource() == print) {
        try {
            table.print();
        } catch (Exception e) { e.printStackTrace(); }
    } else {
        setVisible(false);
    }
}

    public static void main(String[] args) {
        new StudentLeaveDetails();
    }
}
