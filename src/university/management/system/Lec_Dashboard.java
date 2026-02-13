package university.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Lec_Dashboard extends javax.swing.JFrame {

    public String currentUserID;
    private CreateAssessment createAssessInstance = null;

    public Lec_Dashboard(String id) {
        this.currentUserID = id;

        setTitle("Lecturer Dashboard - " + currentUserID);
        setSize(1540, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();

        try {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/third.jpg"));
            Image i2 = i1.getImage().getScaledInstance(1540, 850, Image.SCALE_DEFAULT);
            ImageIcon i3 = new ImageIcon(i2);
            JLabel image = new JLabel(i3);
            image.setBounds(0, 0, 1540, 850);

            getLayeredPane().add(image, Integer.valueOf(-30000));
            ((JPanel) getContentPane()).setOpaque(false);
        } catch (Exception e) {
            getContentPane().setBackground(Color.WHITE);
        }

        setVisible(true);
    }

    private void initComponents() {
        dashboardMenu = new JMenuBar();

        // 1. Profile Menu
        ProfileMenu = new JMenu("Profile");
        ProfileMenu.setForeground(Color.BLUE);

        ViewMyDetailsMI = new JMenuItem("View My Details");
        ViewMyDetailsMI.addActionListener(evt -> ViewMyDetailsMIActionPerformed(evt));
        ProfileMenu.add(ViewMyDetailsMI);
        dashboardMenu.add(ProfileMenu);

        // 2. Assessment Menu
        AssessmentMenu = new JMenu("Assessment");
        AssessmentMenu.setForeground(Color.RED);

        CreateAssessmentMI = new JMenuItem("Create Assessment");
        CreateAssessmentMI.addActionListener(evt -> CreateAssessmentMIActionPerformed(evt));
        AssessmentMenu.add(CreateAssessmentMI);

        KeyInAssessment = new JMenuItem("Key-In Marks");
        KeyInAssessment.addActionListener(evt -> KeyInMarksActionPerformed(evt));
        AssessmentMenu.add(KeyInAssessment);
        
        // Add Feedback to Assessment or separate menu
        ProvideFeedbackMI = new JMenuItem("Provide Student Feedback");
        ProvideFeedbackMI.addActionListener(evt -> ProvideFeedbackMIActionPerformed(evt));
        AssessmentMenu.add(ProvideFeedbackMI);

        dashboardMenu.add(AssessmentMenu);

        // 3. Leave Menu (New)
        LeaveMenu = new JMenu("Leave");
        LeaveMenu.setForeground(new Color(0, 102, 0)); // Dark Green
        
        ApplyLeaveMI = new JMenuItem("Apply for Leave");
        ApplyLeaveMI.addActionListener(evt -> ApplyLeaveMIActionPerformed(evt));
        LeaveMenu.add(ApplyLeaveMI);
        
        ViewLeaveStatusMI = new JMenuItem("View Leave Status");
        ViewLeaveStatusMI.addActionListener(evt -> ViewLeaveStatusMIActionPerformed(evt));
        LeaveMenu.add(ViewLeaveStatusMI);
        
        dashboardMenu.add(LeaveMenu);

        // 4. Utility Menu
        UtilityMenu = new JMenu("Utility");
        notepad = new JMenuItem("Notepad");
        notepad.addActionListener(evt -> notepadActionPerformed(evt));
        UtilityMenu.add(notepad);

        calculatorMI = new JMenuItem("Calculator");
        calculatorMI.addActionListener(evt -> calculatorMIActionPerformed(evt));
        UtilityMenu.add(calculatorMI);
        dashboardMenu.add(UtilityMenu);

        // 5. System Menu
        ExitMenu = new JMenu("System");
        LogoutMI = new JMenuItem("Logout");
        LogoutMI.addActionListener(evt -> LogoutMIActionPerformed(evt));
        ExitMenu.add(LogoutMI);

        ExitMI = new JMenuItem("Exit");
        ExitMI.addActionListener(evt -> ExitMIActionPerformed(evt));
        ExitMenu.add(ExitMI);
        dashboardMenu.add(ExitMenu);

        setJMenuBar(dashboardMenu);
        getContentPane().setLayout(null);
    }

    // --- Action Listeners ---

    // 1. View My Details - Integrated with Lec_ViewMyDetails
    private void ViewMyDetailsMIActionPerformed(ActionEvent evt) {
        try {
            new ViewMyDetails(currentUserID).setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading profile: " + e.getMessage());
        }
    }

    // 2. Feedback - Integrated with Lec_ProvideFeedbacks
    private void ProvideFeedbackMIActionPerformed(ActionEvent evt) {
        new Lec_ProvideFeedbacks(currentUserID).setVisible(true);
    }

    // 3. Apply Leave - Integrated with Lec_ApplyLeave
    private void ApplyLeaveMIActionPerformed(ActionEvent evt) {
        new Lec_ApplyLeave(currentUserID).setVisible(true);
    }

    // 4. View Leave Status - Integrated with Lec_ViewLeaveStatus
    private void ViewLeaveStatusMIActionPerformed(ActionEvent evt) {
        new Lec_ViewLeaveStatus(currentUserID).setVisible(true);
    }

    private void KeyInMarksActionPerformed(ActionEvent evt) {
        new EnterMarks().setVisible(true);
    }

    private void LogoutMIActionPerformed(ActionEvent evt) {
        int response = JOptionPane.showConfirmDialog(this, "Logout?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
            new Login().setVisible(true);
            this.dispose();
        }
    }

    private void ExitMIActionPerformed(ActionEvent evt) {
        if (JOptionPane.showConfirmDialog(this, "Exit System?", "Exit", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private void notepadActionPerformed(ActionEvent evt) {
        try { Runtime.getRuntime().exec("notepad.exe"); } catch (Exception e) {}
    }

    private void calculatorMIActionPerformed(ActionEvent evt) {
        try { Runtime.getRuntime().exec("calc.exe"); } catch (Exception e) {}
    }

    private void CreateAssessmentMIActionPerformed(ActionEvent evt) {
        if (createAssessInstance == null || !createAssessInstance.isDisplayable()) {
            createAssessInstance = new CreateAssessment(currentUserID);
            createAssessInstance.setVisible(true);
        } else {
            createAssessInstance.toFront();
        }
    }

    public static void main(String args[]) {
        new Lec_Dashboard("Lec001");
    }

    // Variables declaration
    private JMenuBar dashboardMenu;
    private JMenu ProfileMenu, AssessmentMenu, UtilityMenu, ExitMenu, LeaveMenu;
    private JMenuItem ViewMyDetailsMI, CreateAssessmentMI, KeyInAssessment, ProvideFeedbackMI, 
                      ApplyLeaveMI, ViewLeaveStatusMI, notepad, calculatorMI, LogoutMI, ExitMI;
}