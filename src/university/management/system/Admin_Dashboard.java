package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Admin_Dashboard extends JFrame implements ActionListener {

    Admin_Dashboard() {
        setSize(1540, 850);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/third.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1500, 750, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);
        
        JMenuBar mb = new JMenuBar();
        
        // --- New Information ---
        JMenu newInformation = new JMenu("New Information");
        newInformation.setForeground(Color.BLUE);
        mb.add(newInformation);
        
        JMenuItem facultyInfo = new JMenuItem("New Faculty Information");
        facultyInfo.setBackground(Color.WHITE);
        facultyInfo.addActionListener(this);
        newInformation.add(facultyInfo);
        
        JMenuItem academicLeaderInfo = new JMenuItem("New Academic Leader");
        academicLeaderInfo.setBackground(Color.WHITE);
        academicLeaderInfo.addActionListener(this);
        newInformation.add(academicLeaderInfo);
        
        JMenuItem studentInfo = new JMenuItem("New Student Information");
        studentInfo.setBackground(Color.WHITE);
        studentInfo.addActionListener(this);
        newInformation.add(studentInfo);
        
        // --- View Details ---
        JMenu details = new JMenu("View Details");
        details.setForeground(Color.RED);
        mb.add(details);
        
        JMenuItem facultydetails = new JMenuItem("View Faculty Details");
        facultydetails.setBackground(Color.WHITE);
        facultydetails.addActionListener(this);
        details.add(facultydetails);

        JMenuItem leaderDetails = new JMenuItem("View Academic Leader Details");
        leaderDetails.setBackground(Color.WHITE);
        leaderDetails.addActionListener(this);
        details.add(leaderDetails);
        
        JMenuItem studentdetails = new JMenuItem("View Student Details");
        studentdetails.setBackground(Color.WHITE);
        studentdetails.addActionListener(this);
        details.add(studentdetails);
        
       // --- Leave ---
        //JMenu leave = new JMenu("Apply Leave");
      //  leave.setForeground(Color.BLUE);
      //  mb.add(leave);
        
      //  JMenuItem facultyleave = new JMenuItem("Faculty Leave");
     //   facultyleave.setBackground(Color.WHITE);
      //  facultyleave.addActionListener(this);
     //   leave.add(facultyleave);
        
     //   JMenuItem studentleave = new JMenuItem("Student Leave");
     //   studentleave.setBackground(Color.WHITE);
      //  studentleave.addActionListener(this);
      //  leave.add(studentleave);
        
        // --- Leave Details ---
      //  JMenu leaveDetails = new JMenu("Leave Details");
      //  leaveDetails.setForeground(Color.RED);
       // mb.add(leaveDetails);
        
      //  JMenuItem facultyleavedetails = new JMenuItem("Faculty Leave Details");
      //  facultyleavedetails.setBackground(Color.WHITE);
      //  facultyleavedetails.addActionListener(this);
      //  leaveDetails.add(facultyleavedetails);
        
      //  JMenuItem studentleavedetails = new JMenuItem("Student Leave Details");
      //  studentleavedetails.setBackground(Color.WHITE);
       // studentleavedetails.addActionListener(this);
      //  leaveDetails.add(studentleavedetails);

        //*
        // --- Examination (Preserved) ---
        JMenu exam = new JMenu("Examination");
        exam.setForeground(Color.BLUE);
        mb.add(exam);
        
        JMenuItem examinationdetails = new JMenuItem("Examination Results");
        examinationdetails.setBackground(Color.WHITE);
        examinationdetails.addActionListener(this);
        exam.add(examinationdetails);
        
        JMenuItem entermarks = new JMenuItem("Enter Marks");
        entermarks.setBackground(Color.WHITE);
        entermarks.addActionListener(this);
        exam.add(entermarks);
        
        // --- Update/Delete Details ---
        JMenu updateInfo = new JMenu("Update/ Delete Details");
        updateInfo.setForeground(Color.RED);
        mb.add(updateInfo);
        
        JMenuItem updatefacultyinfo = new JMenuItem("Update Faculty Details");
        updatefacultyinfo.setBackground(Color.WHITE);
        updatefacultyinfo.addActionListener(this);
        updateInfo.add(updatefacultyinfo);

        JMenuItem updateLeaderInfo = new JMenuItem("Update Academic Leader");
        updateLeaderInfo.setBackground(Color.WHITE);
        updateLeaderInfo.addActionListener(this);
        updateInfo.add(updateLeaderInfo);
        
        JMenuItem updatestudentinfo = new JMenuItem("Update Student Details");
        updatestudentinfo.setBackground(Color.WHITE);
        updatestudentinfo.addActionListener(this);
        updateInfo.add(updatestudentinfo);
        
        JMenuItem deletestudentinfo = new JMenuItem("Delete Student Details");
        deletestudentinfo.setBackground(Color.WHITE);
        deletestudentinfo.addActionListener(this);
        updateInfo.add(deletestudentinfo);
        
        JMenuItem deleteteacherinfo = new JMenuItem("Delete Faculty Details");
        deleteteacherinfo.setBackground(Color.WHITE);
        deleteteacherinfo.addActionListener(this);
        updateInfo.add(deleteteacherinfo);

        JMenuItem deleteLeaderInfo = new JMenuItem("Delete Academic Leader");
        deleteLeaderInfo.setBackground(Color.WHITE);
        deleteLeaderInfo.addActionListener(this);
        updateInfo.add(deleteLeaderInfo);
        
        // --- Fee Details (Preserved) ---
       // JMenu fee = new JMenu("Fee Details");
       // fee.setForeground(Color.BLUE);
      //  mb.add(fee);
        
       // JMenuItem feestructure = new JMenuItem("Fee Structure");
      //  feestructure.setBackground(Color.WHITE);
       // feestructure.addActionListener(this);
       // fee.add(feestructure);
        
      //  JMenuItem feeform = new JMenuItem("Student Fee Form");
      //  feeform.setBackground(Color.WHITE);
      //  feeform.addActionListener(this);
      //  fee.add(feeform);
        
        // --- Utility ---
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

        // --- Logout ---
        JMenu logoutMenu = new JMenu("Logout");
        logoutMenu.setForeground(Color.RED);
        mb.add(logoutMenu);
        
        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.setBackground(Color.WHITE);
        logoutItem.addActionListener(this);
        logoutMenu.add(logoutItem);
        
        setJMenuBar(mb);
        setVisible(true);
    }
        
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
        // Faculty
        else if (msg.equals("Add Faculty")) { new AddTeacher(); }
        else if (msg.equals("View Faculty Details")) { new TeacherDetails(); }
        else if (msg.equals("Update Faculty Details")) { new UpdateTeacher(); }
        else if (msg.equals("Delete Faculty Details")) { new TeacherDelete(); }
        
        // Academic Leader (New)
        else if (msg.equals("New Academic Leader")) { new AddAcademicLeader(); }
        else if (msg.equals("View Academic Leader Details")) { new AcademicLeaderDetails(); }
        else if (msg.equals("Update Academic Leader")) { new UpdateAcademicLeader(); }
        else if (msg.equals("Delete Academic Leader")) { new AcademicLeaderDelete(); }

        // Student
        else if (msg.equals("Add Student")) { new AddStudent(); }
        else if (msg.equals("View Student Details")) { new StudentDetails(); }
        else if (msg.equals("Update Student Details")) { new UpdateStudent(); }
        else if (msg.equals("Delete Student Details")) { new StudentDelete(); }
        
        // Preserved Original Functions
        else if (msg.equals("Enter Marks")) { new EnterMarks(); }
        else if (msg.equals("Examination Results")) { new ExaminationDetails(); }
        else if (msg.equals("Fee Structure")) { new FeeStructure(); }
        else if (msg.equals("Student Fee Form")) { new StudentFeeForm(); }
        
        else if (msg.equals("New Faculty Information")) { new AddTeacher(); }
        else if (msg.equals("New Student Information")) { new AddStudent(); }
    }

    public static void main(String[] args) {
        new Admin_Dashboard();
    }
}       