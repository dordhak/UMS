package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EnterMarks extends JFrame implements ActionListener {

    Choice crollno;
    JComboBox<String> cbsemester;
    JComboBox<String> cbsub1, cbsub2, cbsub3, cbsub4, cbsub5;
    JComboBox<String> cbgrade1, cbgrade2, cbgrade3, cbgrade4, cbgrade5;
    JButton cancel, submit;
    
    String[] gradeOptions = {"A+", "A", "B+", "B", "C", "F"};

    EnterMarks() {
        setSize(1000, 500);
        setLocationRelativeTo(null); 
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setTitle("Enter Student Grades - Synced");
        
        JLabel heading = new JLabel("Enter Student Grades");
        heading.setBounds(50, 0, 500, 50);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);
        
        JLabel lblrollnumber = new JLabel("Select Student ID");
        lblrollnumber.setBounds(50, 70, 150, 20);
        add(lblrollnumber);
        
        crollno = new Choice();
        crollno.setBounds(200, 70, 150, 20);
        add(crollno);
        
        // Load Students from students.txt
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length > 0) crollno.add(data[0].trim()); 
            }
        } catch (Exception e) {}

        String semester[] = {"Semester 1", "Semester 2", "Semester 3", "Semester 4", 
                             "Semester 5", "Semester 6", "Semester 7", "Semester 8"};
        cbsemester = new JComboBox<>(semester);
        cbsemester.setBounds(200, 110, 150, 20);
        add(cbsemester);

        JLabel lblentersubject = new JLabel("Select Subject");
        lblentersubject.setBounds(100, 150, 200, 40);
        add(lblentersubject);
        
        JLabel lblentermarks = new JLabel("Select Grade");
        lblentermarks.setBounds(320, 150, 200, 40);
        add(lblentermarks);

        // SYNCED: Loads from src/modules/modules.txt
        String[] moduleOptions = loadModules();
        
        cbsub1 = new JComboBox<>(moduleOptions); cbsub1.setBounds(50, 200, 200, 20); add(cbsub1);
        cbsub2 = new JComboBox<>(moduleOptions); cbsub2.setBounds(50, 230, 200, 20); add(cbsub2);
        cbsub3 = new JComboBox<>(moduleOptions); cbsub3.setBounds(50, 260, 200, 20); add(cbsub3);
        cbsub4 = new JComboBox<>(moduleOptions); cbsub4.setBounds(50, 290, 200, 20); add(cbsub4);
        cbsub5 = new JComboBox<>(moduleOptions); cbsub5.setBounds(50, 320, 200, 20); add(cbsub5);
        
        cbgrade1 = new JComboBox<>(gradeOptions); cbgrade1.setBounds(250, 200, 150, 20); add(cbgrade1);
        cbgrade2 = new JComboBox<>(gradeOptions); cbgrade2.setBounds(250, 230, 150, 20); add(cbgrade2);
        cbgrade3 = new JComboBox<>(gradeOptions); cbgrade3.setBounds(250, 260, 150, 20); add(cbgrade3);
        cbgrade4 = new JComboBox<>(gradeOptions); cbgrade4.setBounds(250, 290, 150, 20); add(cbgrade4);
        cbgrade5 = new JComboBox<>(gradeOptions); cbgrade5.setBounds(250, 320, 150, 20); add(cbgrade5);
        
        submit = new JButton("Submit");
        submit.setBounds(70, 380, 150, 25);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);
        
        cancel = new JButton("Back");
        cancel.setBounds(280, 380, 150, 25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);
        
        setVisible(true);
    }

    private String gradeToMark(String grade) {
        switch(grade) {
            case "A+": return "85";
            case "A":  return "75";
            case "B+": return "70";
            case "B":  return "60";
            case "C":  return "50";
            case "F":  return "0";
            default:   return "0";
        }
    }

    private void updateFile(String fileName, String roll, String sem, String newData) {
        List<String> lines = new ArrayList<>();
        boolean replaced = false;
        try {
            File file = new File(fileName);
            if (file.exists()) {
                BufferedReader br = new BufferedReader(new FileReader(file));
                String line;
                while ((line = br.readLine()) != null) {
                    String[] data = line.split("\\|");
                    if (data.length >= 2 && data[0].trim().equalsIgnoreCase(roll) && data[1].trim().equalsIgnoreCase(sem)) {
                        lines.add(newData);
                        replaced = true;
                    } else { lines.add(line); }
                }
                br.close();
            }
            if (!replaced) lines.add(newData);
            try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
                for (String l : lines) pw.println(l);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String roll = crollno.getSelectedItem();
            String sem = (String) cbsemester.getSelectedItem(); 
            
            String subjectData = roll + "|" + sem + "|" + cbsub1.getSelectedItem() + "|" + cbsub2.getSelectedItem() + "|" + cbsub3.getSelectedItem() + "|" + cbsub4.getSelectedItem() + "|" + cbsub5.getSelectedItem();
            String markData = roll + "|" + sem + "|" + gradeToMark((String)cbgrade1.getSelectedItem()) + "|" + gradeToMark((String)cbgrade2.getSelectedItem()) + "|" + gradeToMark((String)cbgrade3.getSelectedItem()) + "|" + gradeToMark((String)cbgrade4.getSelectedItem()) + "|" + gradeToMark((String)cbgrade5.getSelectedItem());

            // Updated to use the mirror file in src/modules/
            updateFile("src/modules/subjects.txt", roll, sem, subjectData);
            updateFile("marks.txt", roll, sem, markData);

            JOptionPane.showMessageDialog(null, "Grades Updated Successfully");
            setVisible(false);
        } else {
            dispose();
        }
    }

    private String[] loadModules() {
        ArrayList<String> list = new ArrayList<>();
        // SYNCED PATH
        try (BufferedReader br = new BufferedReader(new FileReader("src/modules/modules.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length > 1) list.add(data[1].trim()); 
            }
        } catch (Exception e) { list.add("No Modules Found"); }
        return list.isEmpty() ? new String[]{"No Modules Found"} : list.toArray(new String[0]);
    }

    public static void main(String[] args) { new EnterMarks(); }
}