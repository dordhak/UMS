package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class TeacherLeave extends JFrame implements ActionListener {

    Choice cUsername, cTime;
    JTextField tfDate;
    JButton submit, cancel;

    TeacherLeave() {
        setSize(500, 500);
        setLocation(550, 100);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Apply Teacher Leave");
        heading.setBounds(40, 50, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 24));
        add(heading);

        JLabel lblUsername = new JLabel("Search by Username");
        lblUsername.setBounds(60, 130, 140, 20);
        add(lblUsername);

        cUsername = new Choice();
        cUsername.setBounds(60, 160, 200, 20);
        add(cUsername);

        try (BufferedReader br = new BufferedReader(new FileReader("teachers.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                cUsername.add(line.split("\\|")[0]);
            }
        } catch (Exception e) { e.printStackTrace(); }

        JLabel lblDate = new JLabel("Date (DD/MM/YYYY)");
        lblDate.setBounds(60, 210, 200, 20);
        add(lblDate);
        tfDate = new JTextField();
        tfDate.setBounds(60, 240, 200, 25);
        add(tfDate);

        JLabel lblTime = new JLabel("Time Duration");
        lblTime.setBounds(60, 290, 200, 20);
        add(lblTime);
        cTime = new Choice();
        cTime.add("Full Day");
        cTime.add("Half Day");
        cTime.setBounds(60, 320, 200, 20);
        add(cTime);

        submit = new JButton("Submit");
        submit.setBounds(60, 380, 100, 25);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(180, 380, 100, 25);
        cancel.addActionListener(this);
        add(cancel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String data = cUsername.getSelectedItem() + "|" + tfDate.getText() + "|" + cTime.getSelectedItem();
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("teacher_leave.txt", true))) {
                bw.write(data);
                bw.newLine();
                JOptionPane.showMessageDialog(null, "Leave Applied Successfully");
                setVisible(false);
            } catch (Exception e) { e.printStackTrace(); }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new TeacherLeave();
    }
}