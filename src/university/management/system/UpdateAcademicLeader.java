package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class UpdateAcademicLeader extends JFrame implements ActionListener {

    Choice cUsername;
    JTextField tfPassword, tfName, tfEmail, tfPhone, tfAge;
    JRadioButton rbMale, rbFemale;
    JButton update, cancel, search;

    UpdateAcademicLeader() {
        setSize(500, 550);
        setLocation(450, 100);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Update Academic Leader Details");
        heading.setBounds(100, 10, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel lblSearch = new JLabel("Select Username");
        lblSearch.setBounds(50, 60, 120, 20);
        add(lblSearch);

        cUsername = new Choice();
        cUsername.setBounds(200, 60, 150, 20);
        add(cUsername);

        // Populate Choice from file
        try (BufferedReader br = new BufferedReader(new FileReader("academic_leaders.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                cUsername.add(data[0]);
            }
        } catch (Exception e) { e.printStackTrace(); }

        // Form Fields
        JLabel lblPass = new JLabel("Password");
        lblPass.setBounds(50, 110, 100, 30);
        add(lblPass);
        tfPassword = new JTextField();
        tfPassword.setBounds(200, 110, 200, 30);
        add(tfPassword);

        JLabel lblName = new JLabel("Name");
        lblName.setBounds(50, 160, 100, 30);
        add(lblName);
        tfName = new JTextField();
        tfName.setBounds(200, 160, 200, 30);
        add(tfName);

        JLabel lblGender = new JLabel("Gender");
        lblGender.setBounds(50, 210, 100, 30);
        add(lblGender);
        rbMale = new JRadioButton("Male");
        rbMale.setBounds(200, 210, 70, 30);
        rbMale.setBackground(Color.WHITE);
        rbFemale = new JRadioButton("Female");
        rbFemale.setBounds(280, 210, 80, 30);
        rbFemale.setBackground(Color.WHITE);
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMale); bg.add(rbFemale);
        add(rbMale); add(rbFemale);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(50, 260, 100, 30);
        add(lblEmail);
        tfEmail = new JTextField();
        tfEmail.setBounds(200, 260, 200, 30);
        add(tfEmail);

        JLabel lblPhone = new JLabel("Phone");
        lblPhone.setBounds(50, 310, 100, 30);
        add(lblPhone);
        tfPhone = new JTextField();
        tfPhone.setBounds(200, 310, 200, 30);
        add(tfPhone);

        JLabel lblAge = new JLabel("Age");
        lblAge.setBounds(50, 360, 100, 30);
        add(lblAge);
        tfAge = new JTextField();
        tfAge.setBounds(200, 360, 200, 30);
        add(tfAge);

        // Buttons
        search = new JButton("Fetch Data");
        search.setBounds(360, 60, 110, 20);
        search.addActionListener(this);
        add(search);

        update = new JButton("Update");
        update.setBounds(100, 430, 120, 30);
        update.addActionListener(this);
        add(update);

        cancel = new JButton("Cancel");
        cancel.setBounds(250, 430, 120, 30);
        cancel.addActionListener(this);
        add(cancel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            try (BufferedReader br = new BufferedReader(new FileReader("academic_leaders.txt"))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] data = line.split("\\|");
                    if (data[0].equals(cUsername.getSelectedItem())) {
                        tfPassword.setText(data[1]);
                        tfName.setText(data[2]);
                        if (data[3].equals("Male")) rbMale.setSelected(true);
                        else rbFemale.setSelected(true);
                        tfEmail.setText(data[4]);
                        tfPhone.setText(data[5]);
                        tfAge.setText(data[6]);
                    }
                }
            } catch (Exception e) { e.printStackTrace(); }
            
        } else if (ae.getSource() == update) {
            String username = cUsername.getSelectedItem();
            String newData = username + "|" + tfPassword.getText() + "|" + tfName.getText() + "|" + 
                             (rbMale.isSelected() ? "Male" : "Female") + "|" + tfEmail.getText() + "|" + 
                             tfPhone.getText() + "|" + tfAge.getText();

            ArrayList<String> records = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader("academic_leaders.txt"))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.split("\\|")[0].equals(username)) {
                        records.add(newData);
                    } else {
                        records.add(line);
                    }
                }
            } catch (Exception e) { e.printStackTrace(); }

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("academic_leaders.txt"))) {
                for (String record : records) {
                    bw.write(record);
                    bw.newLine();
                }
                JOptionPane.showMessageDialog(null, "Details Updated Successfully");
                setVisible(false);
                new AcademicLeaderDetails();
            } catch (Exception e) { e.printStackTrace(); }

        } else {
            setVisible(false);
            new AcademicLeaderDetails();
        }
    }

    public static void main(String[] args) {
        new UpdateAcademicLeader();
    }
}