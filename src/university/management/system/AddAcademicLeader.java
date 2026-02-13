package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class AddAcademicLeader extends JFrame implements ActionListener {

    JTextField tfUsername, tfPassword, tfName, tfEmail, tfPhone, tfAge;
    JRadioButton rbMale, rbFemale;
    JButton submit, cancel;

    AddAcademicLeader() {
        setSize(500, 500);
        setLocation(450, 150);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("New Academic Leader Details");
        heading.setBounds(100, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        // Username
        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(50, 80, 100, 30);
        add(lblUsername);
        tfUsername = new JTextField();
        tfUsername.setBounds(200, 80, 200, 30);
        add(tfUsername);

        // Password
        JLabel lblPass = new JLabel("Password");
        lblPass.setBounds(50, 130, 100, 30);
        add(lblPass);
        tfPassword = new JTextField();
        tfPassword.setBounds(200, 130, 200, 30);
        add(tfPassword);

        // Name
        JLabel lblName = new JLabel("Name");
        lblName.setBounds(50, 180, 100, 30);
        add(lblName);
        tfName = new JTextField();
        tfName.setBounds(200, 180, 200, 30);
        add(tfName);

        // Gender
        JLabel lblGender = new JLabel("Gender");
        lblGender.setBounds(50, 230, 100, 30);
        add(lblGender);
        rbMale = new JRadioButton("Male");
        rbMale.setBounds(200, 230, 70, 30);
        rbMale.setBackground(Color.WHITE);
        rbFemale = new JRadioButton("Female");
        rbFemale.setBounds(280, 230, 80, 30);
        rbFemale.setBackground(Color.WHITE);
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMale);
        bg.add(rbFemale);
        add(rbMale);
        add(rbFemale);

        // Email
        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(50, 280, 100, 30);
        add(lblEmail);
        tfEmail = new JTextField();
        tfEmail.setBounds(200, 280, 200, 30);
        add(tfEmail);

        // Phone
        JLabel lblPhone = new JLabel("Phone");
        lblPhone.setBounds(50, 330, 100, 30);
        add(lblPhone);
        tfPhone = new JTextField();
        tfPhone.setBounds(200, 330, 200, 30);
        add(tfPhone);

        // Age
        JLabel lblAge = new JLabel("Age");
        lblAge.setBounds(50, 380, 100, 30);
        add(lblAge);
        tfAge = new JTextField();
        tfAge.setBounds(200, 380, 200, 30);
        add(tfAge);

        submit = new JButton("Submit");
        submit.setBounds(100, 430, 120, 30);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(250, 430, 120, 30);
        cancel.addActionListener(this);
        add(cancel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String username = tfUsername.getText();
            String password = tfPassword.getText();
            String name = tfName.getText();
            String gender = rbMale.isSelected() ? "Male" : "Female";
            String email = tfEmail.getText();
            String phone = tfPhone.getText();
            String age = tfAge.getText();

            // Constructing the data string with the "|" delimiter
            String data = username + "|" + password + "|" + name + "|" + gender + "|" + email + "|" + phone + "|" + age;

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("academic_leaders.txt", true))) {
                bw.write(data);
                bw.newLine();
                JOptionPane.showMessageDialog(null, "Leader Details Added Successfully");
                setVisible(false);
                new AcademicLeaderDetails();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
            new AcademicLeaderDetails();
        }
    }

    public static void main(String[] args) {
        new AddAcademicLeader();
    }
}