package university.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public class Marks extends JFrame implements ActionListener, ItemListener {
    
    String rollno;
    JButton cancel;
    JComboBox<String> semesterDropdown;
    JLabel sub1, sub2, sub3, sub4, sub5, lblrollno;
    
    // Updated constructor to accept initial semester
    Marks(String rollno, String initialSem) {
        this.rollno = rollno;
        
        setSize(500, 600);
        setLocationRelativeTo(null); 
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel heading = new JLabel("Asia Pacific University");
        heading.setBounds(100, 10, 500, 25);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);
        
        JLabel subheading = new JLabel("Result of Examinations");
        subheading.setBounds(100, 50, 500, 20);
        subheading.setFont(new Font("Tahoma", Font.BOLD, 18));
        add(subheading);

        JLabel lblSelect = new JLabel("Select Semester:");
        lblSelect.setBounds(60, 100, 150, 20);
        lblSelect.setFont(new Font("Tahoma", Font.BOLD, 14));
        add(lblSelect);

        String[] semesters = {"1", "2", "3", "4", "5", "6", "7", "8"};
        semesterDropdown = new JComboBox<>(semesters);
        semesterDropdown.setBounds(220, 100, 100, 20);
        semesterDropdown.setSelectedItem(initialSem); // Sync selection
        semesterDropdown.addItemListener(this);
        add(semesterDropdown);
        
        lblrollno = new JLabel("Student ID: " + rollno);
        lblrollno.setBounds(60, 140, 500, 20);
        lblrollno.setFont(new Font("Tahoma", Font.ITALIC, 16));
        add(lblrollno);
        
        sub1 = new JLabel(); sub1.setBounds(80, 200, 400, 20);
        sub2 = new JLabel(); sub2.setBounds(80, 230, 400, 20);
        sub3 = new JLabel(); sub3.setBounds(80, 260, 400, 20);
        sub4 = new JLabel(); sub4.setBounds(80, 290, 400, 20);
        sub5 = new JLabel(); sub5.setBounds(80, 320, 400, 20);
        
        Font subFont = new Font("Tahoma", Font.PLAIN, 16);
        sub1.setFont(subFont); sub2.setFont(subFont); sub3.setFont(subFont);
        sub4.setFont(subFont); sub5.setFont(subFont);
        
        add(sub1); add(sub2); add(sub3); add(sub4); add(sub5);

        loadMarks(initialSem); 
        
        cancel = new JButton("Back");
        cancel.setBounds(180, 500, 120, 25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);
        
        setVisible(true);
    }

    public void loadMarks(String selectedSemester) {
        boolean dataFound = false;
        try {
            sub1.setText("---"); sub2.setText("---"); sub3.setText("---");
            sub4.setText("---"); sub5.setText("---");

            // 1. Load Subjects
            try (BufferedReader brSub = new BufferedReader(new FileReader("subjects.txt"))) {
                String line;
                while ((line = brSub.readLine()) != null) {
                    String[] data = line.split("\\|");
                    if (data[0].equals(rollno) && data[1].equals(selectedSemester)) {
                        sub1.setText(data[2]); sub2.setText(data[3]); 
                        sub3.setText(data[4]); sub4.setText(data[5]); sub5.setText(data[6]);
                        dataFound = true;
                        break;
                    }
                }
            }

            // 2. Load Marks and Append
            if (dataFound) {
                try (BufferedReader brMarks = new BufferedReader(new FileReader("marks.txt"))) {
                    String line;
                    while ((line = brMarks.readLine()) != null) {
                        String[] data = line.split("\\|");
                        if (data[0].equals(rollno) && data[1].equals(selectedSemester)) {
                            sub1.setText(sub1.getText() + " : " + data[2]);
                            sub2.setText(sub2.getText() + " : " + data[3]);
                            sub3.setText(sub3.getText() + " : " + data[4]);
                            sub4.setText(sub4.getText() + " : " + data[5]);
                            sub5.setText(sub5.getText() + " : " + data[6]);
                            break;
                        }
                    }
                }
            } else {
                sub1.setText("No records found for this semester.");
            }
        } catch (Exception e) {
            sub1.setText("Error loading result data.");
        }
    }

    public void itemStateChanged(ItemEvent ie) {
        if (ie.getStateChange() == ItemEvent.SELECTED) {
            loadMarks((String) semesterDropdown.getSelectedItem());
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
        this.dispose();
        new ExaminationDetails(); // Go back to selection screen
    }
}