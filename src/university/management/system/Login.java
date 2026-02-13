package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Login extends JFrame implements ActionListener {

    JButton login, cancel;
    JTextField tfusername;
    JPasswordField tfpassword;
    JComboBox<String> dropdown;

    Login() {
        // Step 1: Ensure system files exist with correct pipe formatting
        checkAndCreateAdminFile();

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setTitle("University Management System - Login");

        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(40, 20, 100, 20);
        add(lblusername);

        tfusername = new JTextField();
        tfusername.setBounds(150, 20, 150, 20);
        add(tfusername);

        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(40, 70, 100, 20);
        add(lblpassword);

        tfpassword = new JPasswordField();
        tfpassword.setBounds(150, 70, 150, 20);
        add(tfpassword);

        String[] options = {"Admin", "Student", "Lecturer", "Academic Leader"};
        dropdown = new JComboBox<>(options);
        dropdown.setBounds(150, 110, 150, 20);
        add(dropdown);

        login = new JButton("Login");
        login.setBounds(40, 140, 120, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        login.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(login);

        cancel = new JButton("Cancel");
        cancel.setBounds(180, 140, 120, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(cancel);

        try {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/second.png"));
            Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
            ImageIcon i3 = new ImageIcon(i2);
            JLabel image = new JLabel(i3);
            image.setBounds(350, 0, 200, 200);
            add(image);
        } catch (Exception e) {
            System.out.println("Icon not found, skipping image load.");
        }

        setSize(600, 300);
        setLocationRelativeTo(null); // Centers the login window
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    private void checkAndCreateAdminFile() {
        String[] files = {"login.txt", "students.txt", "teachers.txt", "AcademicLeaders.txt"};
        // Corrected default data to use PIPE symbol matching the split("\\|") logic
        String[] defaultData = {
            "admin|admin|admin", 
            "student|student|student", 
            "teacher|teacher|lecturer", 
            "leader|leader|Academic leader"
        };

        for (int i = 0; i < files.length; i++) {
            File file = new File(files[i]);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                    try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                        bw.write(defaultData[i]);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == login) {
            String selectedRole = (String) dropdown.getSelectedItem();
            String filePath = "";

            if (selectedRole.equals("Admin")) {
                filePath = "login.txt";
            } else if (selectedRole.equals("Student")) {
                filePath = "students.txt";
            } else if (selectedRole.equals("Lecturer")) {
                filePath = "teachers.txt";
            } else if (selectedRole.equals("Academic Leader")) {
                filePath = "AcademicLeaders.txt";
            }

            // Capture and clean user input
            String username = tfusername.getText().trim();
            String password = new String(tfpassword.getPassword()).trim();
            boolean found = false;

            try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue; // Skip blank lines
                    
                    String[] details = line.split("\\|");
                    
                    // index 0: User, index 1: Password
                    if (details.length >= 2) {
                        if (details[0].trim().equals(username) && details[1].trim().equals(password)) {
                            found = true;
                            break;
                        }
                    }
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Error reading file: " + filePath);
                return;
            }

            if (found) {
                setVisible(false);
                if (selectedRole.equals("Admin")) {
                    new Admin_Dashboard().setVisible(true); 
                } else if (selectedRole.equals("Student")) {
                    new StudentHome(username).setVisible(true); 
                } else if (selectedRole.equals("Lecturer")) {
                    new Lec_Dashboard(username).setVisible(true);
                } else if (selectedRole.equals("Academic Leader")) {
                    new AL_Dashboard(username).setVisible(true);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Invalid username or password");
            }

        } else if (ae.getSource() == cancel) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}