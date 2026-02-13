package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class StudentDelete extends JFrame implements ActionListener {

    Choice cUsername;
    JButton delete, cancel;

    StudentDelete() {
        setSize(400, 300);
        setLocation(500, 200);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Delete Student Record");
        heading.setBounds(50, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 18));
        add(heading);

        JLabel lblSearch = new JLabel("Select Username");
        lblSearch.setBounds(50, 80, 120, 20);
        add(lblSearch);

        cUsername = new Choice();
        cUsername.setBounds(200, 80, 150, 20);
        add(cUsername);

        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                cUsername.add(line.split("\\|")[0]);
            }
        } catch (Exception e) { e.printStackTrace(); }

        delete = new JButton("Delete");
        delete.setBounds(50, 150, 120, 30);
        delete.addActionListener(this);
        add(delete);

        cancel = new JButton("Cancel");
        cancel.setBounds(200, 150, 120, 30);
        cancel.addActionListener(this);
        add(cancel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == delete) {
            String target = cUsername.getSelectedItem();
            ArrayList<String> records = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (!line.split("\\|")[0].equals(target)) {
                        records.add(line);
                    }
                }
            } catch (Exception e) { e.printStackTrace(); }

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("students.txt"))) {
                for (String record : records) {
                    bw.write(record);
                    bw.newLine();
                }
                JOptionPane.showMessageDialog(null, "Student Deleted Successfully");
                setVisible(false);
            } catch (Exception e) { e.printStackTrace(); }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new StudentDelete();
    }
}