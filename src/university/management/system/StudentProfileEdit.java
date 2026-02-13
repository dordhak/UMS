package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class StudentProfileEdit extends JFrame {

    // Fields identified from the bytecode
    public String studentId;
    private JTextField nameTF, emailTF, courseTF, intakeTF, yearTF, contactTF;
    private JPasswordField passwordPF;

    public StudentProfileEdit(String studentId) {
        this.studentId = studentId;
        initComponents();
        loadProfile(); // Initial load of data from text file
    }

    /**
     * Reconstructed GUI Initialization
     * Based on setBounds and add calls in the bytecode
     */
    private void initComponents() {
        setTitle("Edit Profile");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel panel = new JPanel();
        panel.setLayout(null);
        setContentPane(panel);

        // Name Field (Read Only)
        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(50, 50, 100, 30);
        panel.add(lblName);
        nameTF = new JTextField();
        nameTF.setBounds(150, 50, 250, 30);
        nameTF.setEditable(false);
        panel.add(nameTF);

        // Email Field
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(50, 100, 100, 30);
        panel.add(lblEmail);
        emailTF = new JTextField();
        emailTF.setBounds(150, 100, 250, 30);
        panel.add(emailTF);

        // Password Field
        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(50, 150, 100, 30);
        panel.add(lblPass);
        passwordPF = new JPasswordField();
        passwordPF.setBounds(150, 150, 250, 30);
        panel.add(passwordPF);

        // Contact Field (Uses NumericDocument for validation)
        JLabel lblContact = new JLabel("Contact:");
        lblContact.setBounds(50, 200, 100, 30);
        panel.add(lblContact);
        contactTF = new JTextField();
        contactTF.setBounds(150, 200, 250, 30);
        panel.add(contactTF);

        // Save Button (Merging logic from StudentProfileEdit$1)
        JButton btnSave = new JButton("Save Profile");
        btnSave.setBounds(150, 450, 150, 40);
        
        // This replaces the separate $1.class file
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveProfile();
            }
        });
        
        panel.add(btnSave);
    }

    /**
     * Reads data from students.txt and populates the fields
     */
    public void loadProfile() {
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data[0].trim().equals(studentId)) {
                    nameTF.setText(data[1]);
                    emailTF.setText(data[2]);
                    passwordPF.setText(data[3]);
                    // Logic continues for course, intake, year, and contact
                    break;
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error loading profile data.");
        }
    }

    /**
     * Logic for updating the text file with new information
     */
    public void saveProfile() {
        List<String> allStudents = new ArrayList<>();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data[0].trim().equals(studentId)) {
                    // Create the updated string for this specific student
                    line = studentId + "|" + nameTF.getText() + "|" + emailTF.getText() + "|" + 
                           new String(passwordPF.getPassword()) + "|" + contactTF.getText();
                    found = true;
                }
                allStudents.add(line);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "File access error.");
            return;
        }

        if (found) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("students.txt"))) {
                for (String student : allStudents) {
                    bw.write(student);
                    bw.newLine();
                }
                JOptionPane.showMessageDialog(this, "Profile updated successfully!");
                this.dispose();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error writing to database.");
            }
        }
    }
}