package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentHome extends JFrame implements ActionListener {

    public String studentId;

    public StudentHome(String studentId) {
        this.studentId = studentId;
        
        // --- Frame Configuration ---
        setSize(1540, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setTitle("Student Dashboard - " + studentId);

        // --- Background Image Setup ---
        // Ensuring the image scales to the full dashboard size
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/third.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1540, 750, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);

        // --- Menu Bar Setup ---
        JMenuBar mb = new JMenuBar();

        // 1. Profile Menu
        JMenu profileMenu = new JMenu("Profile");
        profileMenu.setForeground(Color.BLUE);
        
        JMenuItem editProfile = new JMenuItem("Edit Profile");
        editProfile.setBackground(Color.WHITE);
        editProfile.addActionListener(this);
        profileMenu.add(editProfile);
        
        mb.add(profileMenu);

        // 2. Academic Menu
        JMenu academicMenu = new JMenu("Academics");
        academicMenu.setForeground(Color.RED);
        
        JMenuItem classReg = new JMenuItem("Class Registration");
        classReg.setBackground(Color.WHITE);
        classReg.addActionListener(this);
        academicMenu.add(classReg);

        JMenuItem viewResults = new JMenuItem("View Results");
        viewResults.setBackground(Color.WHITE);
        viewResults.addActionListener(this);
        academicMenu.add(viewResults);
        
        mb.add(academicMenu);

        // 3. Feedback Menu
        JMenu feedbackMenu = new JMenu("Feedback");
        feedbackMenu.setForeground(Color.BLUE);
        
        JMenuItem lecturerFeedback = new JMenuItem("Lecturer Feedback");
        lecturerFeedback.setBackground(Color.WHITE);
        lecturerFeedback.addActionListener(this);
        feedbackMenu.add(lecturerFeedback);
        
        mb.add(feedbackMenu);

        // 4. Account Menu
        JMenu logoutMenu = new JMenu("Account");
        logoutMenu.setForeground(Color.RED);
        
        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.setBackground(Color.WHITE);
        logoutItem.addActionListener(this);
        logoutMenu.add(logoutItem);
        
        mb.add(logoutMenu);

        setJMenuBar(mb);
        setVisible(true);
    }

    // --- Action Logic ---
    public void actionPerformed(ActionEvent ae) {
        String msg = ae.getActionCommand();

        if (msg.equals("Logout")) {
            setVisible(false);
            dispose();
            new Login().setVisible(true); 
        } 
        else if (msg.equals("Edit Profile")) {
            new StudentProfileEdit(studentId).setVisible(true);
        } 
        else if (msg.equals("Class Registration")) {
            new ClassRegistration(studentId).setVisible(true);
        } 
        else if (msg.equals("View Results")) {
            // Dropdown to select semester before opening ViewResults
            String[] semesters = {"Semester 1", "Semester 2", "Semester 3", "Semester 4"};
            
            String chosenSemester = (String) JOptionPane.showInputDialog(
                this,
                "Select Semester to view results:",
                "Academic Records",
                JOptionPane.QUESTION_MESSAGE,
                null,
                semesters,
                semesters[0]
            );

            // Pass both studentId and chosenSemester to the ViewResults constructor
            if (chosenSemester != null) {
                new ViewResults(studentId, chosenSemester);
            }
        } 
        else if (msg.equals("Lecturer Feedback")) {
            new LecturerFeedback(studentId).setVisible(true);
        }
    }

    public static void main(String[] args) {
        // Sample ID for direct testing
        new StudentHome("STU12345");
    }
}