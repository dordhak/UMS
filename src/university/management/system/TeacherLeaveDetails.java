package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;
import java.io.*;
import javax.swing.table.DefaultTableModel;

public class TeacherLeaveDetails extends JFrame implements ActionListener {

    Choice cEmpId;
    JTable table;
    JButton search, print, cancel;
    
    TeacherLeaveDetails() {
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Search by Employee Id");
        heading.setBounds(20, 20, 150, 20);
        add(heading);
        
        cEmpId = new Choice();
        cEmpId.setBounds(180, 20, 150, 20);
        add(cEmpId);
        
// Replace Choice population block
try (BufferedReader br = new BufferedReader(new FileReader("teachers.txt"))) {
    String line;
    while ((line = br.readLine()) != null) {
        String[] data = line.split("\\|");
        cEmpId.add(data[2]); // Assuming index 2 is empId
    }
} catch (Exception e) { e.printStackTrace(); }

// Replace Table population block
String[] columnNames = {"Employee ID", "Date", "Duration"};
DefaultTableModel model = new DefaultTableModel(columnNames, 0);
table = new JTable(model);

try (BufferedReader br = new BufferedReader(new FileReader("teacherleave.txt"))) {
    String line;
    while ((line = br.readLine()) != null) {
        String[] data = line.split("\\|");
        model.addRow(data);
    }
} catch (Exception e) { e.printStackTrace(); }
        
        table = new JTable();
        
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
        String selectedId = cEmpId.getSelectedItem();
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); // Clear current table data

        try (BufferedReader br = new BufferedReader(new FileReader("teacherleave.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                // Only add the row if the ID matches the selection
                if (data[0].equals(selectedId)) {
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
        new TeacherLeaveDetails();
    }
}
