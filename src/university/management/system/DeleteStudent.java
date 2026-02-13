package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class DeleteStudent extends JFrame implements ActionListener {

    Choice cRollNo;
    JButton delete, back;
    JLabel labelname, labelphone, labelemail;

    DeleteStudent() {
        setSize(600, 400);
        setLocation(500, 200);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Remove Student");
        heading.setBounds(50, 20, 200, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel lblrollno = new JLabel("Select Roll Number");
        lblrollno.setBounds(50, 100, 150, 20);
        add(lblrollno);

        cRollNo = new Choice();
        cRollNo.setBounds(200, 100, 150, 20);
        add(cRollNo);

        // Populate Choice from File
        try (BufferedReader br = new BufferedReader(new FileReader(Conn.STUDENT_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length > 2) {
                    cRollNo.add(data[2]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Display Labels for confirmation
        JLabel lblname = new JLabel("Name:");
        lblname.setBounds(50, 150, 100, 20);
        add(lblname);

        labelname = new JLabel();
        labelname.setBounds(200, 150, 200, 20);
        add(labelname);

        JLabel lblphone = new JLabel("Phone:");
        lblphone.setBounds(50, 200, 100, 20);
        add(lblphone);

        labelphone = new JLabel();
        labelphone.setBounds(200, 200, 200, 20);
        add(labelphone);

        // Initial label update
        updateLabels();

        // Listener to update labels when Roll No selection changes
        cRollNo.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                updateLabels();
            }
        });

        delete = new JButton("Delete");
        delete.setBounds(80, 300, 100, 30);
        delete.setBackground(Color.BLACK);
        delete.setForeground(Color.WHITE);
        delete.addActionListener(this);
        add(delete);

        back = new JButton("Back");
        back.setBounds(220, 300, 100, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setVisible(true);
    }

    // Helper to show data before deleting
    private void updateLabels() {
        try (BufferedReader br = new BufferedReader(new FileReader(Conn.STUDENT_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data[2].equals(cRollNo.getSelectedItem())) {
                    labelname.setText(data[0]);
                    labelphone.setText(data[5]);
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == delete) {
            deleteFromFile(cRollNo.getSelectedItem());
        } else {
            setVisible(false);
        }
    }

    private void deleteFromFile(String rollNo) {
        File inputFile = new File(Conn.STUDENT_FILE);
        File tempFile = new File("temp_student.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|");
                if (!data[2].equals(rollNo)) {
                    writer.write(line + System.lineSeparator());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (inputFile.delete()) {
            tempFile.renameTo(inputFile);
            JOptionPane.showMessageDialog(null, "Student Deleted Successfully");
            setVisible(false);
            new StudentDetails(); // Refresh parent view
        }
    }

    public static void main(String[] args) {
        new DeleteStudent();
    }
}