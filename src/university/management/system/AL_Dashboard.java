package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AL_Dashboard extends JFrame implements ActionListener {

    String username;

    public AL_Dashboard(String username) {
        this.username = username;
        
        // Basic Frame Setup
        setSize(1540, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setTitle("Academic Leader Dashboard - " + username);

        // --- Background Image ---
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/third.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1500, 750, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);

        // --- Menu Bar Creation ---
        JMenuBar mb = new JMenuBar();

        // Profile Menu
        JMenu profile = new JMenu("Profile");
        profile.setForeground(Color.BLUE);
        mb.add(profile);

        JMenuItem editProfile = new JMenuItem("Edit Profile");
        editProfile.setBackground(Color.WHITE);
        editProfile.addActionListener(this);
        profile.add(editProfile);

        // Academic Tasks Menu
        JMenu tasks = new JMenu("Academic Tasks");
        tasks.setForeground(Color.RED);
        mb.add(tasks);

        JMenuItem manageModules = new JMenuItem("Manage Modules");
        manageModules.setBackground(Color.WHITE);
        manageModules.addActionListener(this);
        tasks.add(manageModules);

        JMenuItem assignLecturer = new JMenuItem("Assign Lecturer");
        assignLecturer.setBackground(Color.WHITE);
        assignLecturer.addActionListener(this);
        tasks.add(assignLecturer);

        // Reports Menu
        JMenu reportsMenu = new JMenu("Reports");
        reportsMenu.setForeground(Color.BLUE);
        mb.add(reportsMenu);

        JMenuItem viewReports = new JMenuItem("View Reports");
        viewReports.setBackground(Color.WHITE);
        viewReports.addActionListener(this);
        reportsMenu.add(viewReports);

        // Utility Menu
        JMenu utility = new JMenu("Utility");
        utility.setForeground(Color.RED);
        mb.add(utility);

        JMenuItem notepad = new JMenuItem("Notepad");
        notepad.setBackground(Color.WHITE);
        notepad.addActionListener(this);
        utility.add(notepad);

        JMenuItem calc = new JMenuItem("Calculator");
        calc.setBackground(Color.WHITE);
        calc.addActionListener(this);
        utility.add(calc);

        // Logout Menu
        JMenu logoutMenu = new JMenu("Exit");
        logoutMenu.setForeground(Color.BLACK);
        mb.add(logoutMenu);

        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.setBackground(Color.WHITE);
        logoutItem.addActionListener(this);
        logoutMenu.add(logoutItem);

        // Apply Menu Bar and Show
        setJMenuBar(mb);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String msg = ae.getActionCommand();

        if (msg.equals("Logout")) {
            setVisible(false);
            new Login();
        } else if (msg.equals("Calculator")) {
            try { Runtime.getRuntime().exec("calc.exe"); } catch (Exception e) { }
        } else if (msg.equals("Notepad")) {
            try { Runtime.getRuntime().exec("notepad.exe"); } catch (Exception e) { }
        } 
        // Academic Leader Specific Actions
        else if (msg.equals("Edit Profile")) { 
            new AL_EditProfile().setVisible(true); 
        } 
        else if (msg.equals("Manage Modules")) { 
            new AL_ManageModules().setVisible(true); 
        } 
        else if (msg.equals("Assign Lecturer")) { 
            new AL_AssignLecturer().setVisible(true); 
        } 
        else if (msg.equals("View Reports")) { 
            new AL_Reports().setVisible(true); 
        }
    }

    public static void main(String[] args) {
        new AL_Dashboard("Academic Leader");
    }
}