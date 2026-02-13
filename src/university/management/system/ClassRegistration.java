package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class ClassRegistration extends JFrame implements ActionListener {

    private String studentId;
    private JComboBox<String>[] subCombos;
    private JComboBox<String> semesterCombo;
    private JButton submit, cancel;

    private String[] subjectList = {
        "-- Select Subject --", "Java Programming", "Python", "Data Structures", 
        "Mathematics", "Operating Systems", "Networking", "Database Systems", 
        "Software Engineering", "Artificial Intelligence", "Cyber Security"
    };

    public ClassRegistration(String studentId) {
        this.studentId = studentId;

        setTitle("Subject Registration - " + studentId);
        setSize(500, 550);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Register/Update Subjects");
        heading.setBounds(100, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel lblSem = new JLabel("Select Semester:");
        lblSem.setBounds(50, 80, 150, 25);
        add(lblSem);

        String[] semesters = {"Semester 1", "Semester 2", "Semester 3", "Semester 4"};
        semesterCombo = new JComboBox<>(semesters);
        semesterCombo.setBounds(200, 80, 220, 25);
        semesterCombo.setBackground(Color.WHITE);
        add(semesterCombo);

        subCombos = new JComboBox[5];
        for (int i = 0; i < 5; i++) {
            JLabel lbl = new JLabel("Subject " + (i + 1) + ":");
            lbl.setBounds(50, 130 + (i * 45), 150, 25);
            add(lbl);

            subCombos[i] = new JComboBox<>(subjectList);
            subCombos[i].setBounds(200, 130 + (i * 45), 220, 25);
            subCombos[i].setBackground(Color.WHITE);
            add(subCombos[i]);
        }

        submit = new JButton("Register/Update");
        submit.setBounds(80, 420, 150, 30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Back");
        cancel.setBounds(250, 420, 120, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String semester = (String) semesterCombo.getSelectedItem();
            
            // 1. Data Collection & Validation
            StringBuilder newEntry = new StringBuilder(studentId + "|" + semester);
            for (int i = 0; i < 5; i++) {
                String subject = (String) subCombos[i].getSelectedItem();
                if (subject.equals("-- Select Subject --")) {
                    JOptionPane.showMessageDialog(this, "Please select all 5 subjects.");
                    return;
                }
                newEntry.append("|").append(subject);
            }

            // 2. Override Logic: Read file and replace matching line
            ArrayList<String> allRecords = new ArrayList<>();
            boolean updated = false;

            try {
                File file = new File("subjects.txt");
                if (file.exists()) {
                    BufferedReader br = new BufferedReader(new FileReader(file));
                    String line;
                    while ((line = br.readLine()) != null) {
                        String[] data = line.split("\\|");
                        // Check if this line is the one we want to override
                        if (data.length >= 2 && data[0].trim().equalsIgnoreCase(studentId) && 
                            data[1].trim().equalsIgnoreCase(semester)) {
                            
                            allRecords.add(newEntry.toString()); // Add the new version
                            updated = true;
                        } else {
                            allRecords.add(line); // Keep existing record as is
                        }
                    }
                    br.close();
                }

                // If it wasn't an update, it's a new registration
                if (!updated) {
                    allRecords.add(newEntry.toString());
                }

                // 3. Write everything back to the file
                BufferedWriter bw = new BufferedWriter(new FileWriter("subjects.txt"));
                for (String record : allRecords) {
                    bw.write(record);
                    bw.newLine();
                }
                bw.close();

                String successMsg = updated ? "Updated successfully!" : "Registered successfully!";
                JOptionPane.showMessageDialog(this, successMsg);
                this.dispose();

            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "File Error: " + e.getMessage());
            }

        } else if (ae.getSource() == cancel) {
            this.dispose();
        }
    }
}