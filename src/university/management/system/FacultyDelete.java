package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.ArrayList;
import java.util.List;

public class FacultyDelete extends JFrame implements ActionListener {

    JLabel labelname, labelfname, labelrollno, labeldob, labelx, labelxii, labelaadhar,
            labeladdress, labelphone, labelemail, labelcourse, labelbranch; // Added labels for displaying all details
    JButton delete, cancel;
    Choice crollno;

    FacultyDelete () {
        setSize(900, 650);
        setLocation(350, 50);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Delete Student Details");
        heading.setBounds(50, 10, 500, 50);
        heading.setFont(new Font("Tahoma", Font.ITALIC, 35));
        add(heading);

        JLabel lblrollnumber = new JLabel("Select Roll Number");
        lblrollnumber.setBounds(50, 100, 200, 20);
        lblrollnumber.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblrollnumber);

        crollno = new Choice();
        crollno.setBounds(250, 100, 200, 20);
        add(crollno);

        // Populate Choice from text file
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                crollno.add(data[2]); // Assuming rollno is at index 2
            }
        } catch (Exception e) {
            System.out.println("No existing students found to delete.");
            // If no students, disable interaction
            if (crollno.getItemCount() == 0) {
                crollno.setEnabled(false);
            }
        }

        // --- Display Labels for Student Details (Read-Only for Confirmation) ---
        // (Copied largely from UpdateStudent, but using JLabels instead of JTextFields for all)
       
        // Name Text
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(50, 150, 100, 30);
        lblname.setFont(new Font("serif", Font.BOLD, 20));
        add(lblname);

        //Enter Name
        labelname = new JLabel();
        labelname.setBounds(200, 150, 150, 30);
        labelname.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelname);
        
        

        JLabel lblfname = new JLabel("Father's Name");
        lblfname.setBounds(400, 150, 200, 30);
        lblfname.setFont(new Font("serif", Font.BOLD, 20));
        add(lblfname);

        labelfname = new JLabel();
        labelfname.setBounds(600, 150, 150, 30);
        labelfname.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelfname);

        JLabel lblrollno = new JLabel("Roll Number");
        lblrollno.setBounds(50, 200, 200, 30);
        lblrollno.setFont(new Font("serif", Font.BOLD, 20));
        add(lblrollno);

        labelrollno = new JLabel();
        labelrollno.setBounds(200, 200, 200, 30);
        labelrollno.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelrollno);

        JLabel lbldob = new JLabel("Date of Birth");
        lbldob.setBounds(400, 200, 200, 30);
        lbldob.setFont(new Font("serif", Font.BOLD, 20));
        add(lbldob);

        labeldob = new JLabel();
        labeldob.setBounds(600, 200, 150, 30);
        labeldob.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labeldob);

        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(50, 250, 200, 30);
        lbladdress.setFont(new Font("serif", Font.BOLD, 20));
        add(lbladdress);

        labeladdress = new JLabel(); // Changed from tfaddress to labeladdress
        labeladdress.setBounds(200, 250, 150, 30);
        labeladdress.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labeladdress);

        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(400, 250, 200, 30);
        lblphone.setFont(new Font("serif", Font.BOLD, 20));
        add(lblphone);

        labelphone = new JLabel(); // Changed from tfphone to labelphone
        labelphone.setBounds(600, 250, 150, 30);
        labelphone.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelphone);

        JLabel lblemail = new JLabel("Email Id");
        lblemail.setBounds(50, 300, 200, 30);
        lblemail.setFont(new Font("serif", Font.BOLD, 20));
        add(lblemail);

        labelemail = new JLabel(); // Changed from tfemail to labelemail
        labelemail.setBounds(200, 300, 150, 30);
        labelemail.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelemail);

        JLabel lblx = new JLabel("Class X (%)");
        lblx.setBounds(400, 300, 200, 30);
        lblx.setFont(new Font("serif", Font.BOLD, 20));
        add(lblx);

        labelx = new JLabel();
        labelx.setBounds(600, 300, 150, 30);
        labelx.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelx);

        JLabel lblxii = new JLabel("Class XII (%)");
        lblxii.setBounds(50, 350, 200, 30);
        lblxii.setFont(new Font("serif", Font.BOLD, 20));
        add(lblxii);

        labelxii = new JLabel();
        labelxii.setBounds(200, 350, 150, 30);
        labelxii.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelxii);

//        JLabel lblaadhar = new JLabel("Aadhar Number");
 //       lblaadhar.setBounds(400, 350, 200, 30);
  //      lblaadhar.setFont(new Font("serif", Font.BOLD, 20));
  //      add(lblaadhar);

        labelaadhar = new JLabel();
        labelaadhar.setBounds(600, 350, 150, 30);
        labelaadhar.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelaadhar);

        JLabel lblcourse = new JLabel("Course");
        lblcourse.setBounds(50, 400, 200, 30);
        lblcourse.setFont(new Font("serif", Font.BOLD, 20));
        add(lblcourse);

        labelcourse = new JLabel(); // Changed from tfcourse to labelcourse
        labelcourse.setBounds(200, 400, 150, 30);
        labelcourse.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelcourse);

        JLabel lblbranch = new JLabel("Branch");
        lblbranch.setBounds(400, 400, 200, 30);
        lblbranch.setFont(new Font("serif", Font.BOLD, 20));
        add(lblbranch);

        labelbranch = new JLabel(); // Changed from tfbranch to labelbranch
        labelbranch.setBounds(600, 400, 150, 30);
        labelbranch.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelbranch);
        // --- End Display Labels ---

        // Initial Fetch if students exist
        if (crollno.getItemCount() > 0) {
            loadStudentDetails(crollno.getSelectedItem());
        } else {
            // If no students, disable delete button
            delete = new JButton("Delete");
            delete.setEnabled(false);
        }

        // Item Listener to fetch data when roll number changes
        crollno.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                loadStudentDetails(crollno.getSelectedItem());
            }
        });

        delete = new JButton("Delete");
        delete.setBounds(250, 500, 120, 30);
        delete.setBackground(Color.BLACK);
        delete.setForeground(Color.WHITE);
        delete.addActionListener(this);
        delete.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(delete);

        cancel = new JButton("Cancel");
        cancel.setBounds(450, 500, 120, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(cancel);

        setVisible(true);
    }

    // Helper method to read and display data for a specific roll no
    private void loadStudentDetails(String rollno) {
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data[2].equals(rollno)) { // Assuming rollno is at index 2
                    labelname.setText(data[0]);
                    labelfname.setText(data[1]);
                    labelrollno.setText(data[2]);
                    labeldob.setText(data[3]);
                    labeladdress.setText(data[4]);
                    labelphone.setText(data[5]);
                    labelemail.setText(data[6]);
                    labelx.setText(data[7]);
                    labelxii.setText(data[8]);
                    labelaadhar.setText(data[9]);
                    labelcourse.setText(data[10]);
                    labelbranch.setText(data[11]);
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == delete) {
            String rollnoToDelete = crollno.getSelectedItem();

            // Confirmation dialog
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete student with Roll Number: " + rollnoToDelete + "?",
                    "Confirm Deletion", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                List<String> remainingRecords = new ArrayList<>();
                boolean studentFoundAndDeleted = false;

                try {
                    // Read all lines
                    BufferedReader br = new BufferedReader(new FileReader("students.txt"));
                    String line;
                    while ((line = br.readLine()) != null) {
                        String[] data = line.split("\\|");
                        if (!data[2].equals(rollnoToDelete)) { // Add only records that are NOT the one to delete
                            remainingRecords.add(line);
                        } else {
                            studentFoundAndDeleted = true;
                        }
                    }
                    br.close();

                    if (studentFoundAndDeleted) {
                        // Write remaining lines back to the file (overwriting it)
                        BufferedWriter bw = new BufferedWriter(new FileWriter("students.txt"));
                        for (String record : remainingRecords) {
                            bw.write(record);
                            bw.newLine();
                        }
                        bw.close();

                        JOptionPane.showMessageDialog(null, "Student with Roll Number " + rollnoToDelete + " Deleted Successfully");
                        setVisible(false); // Close the window
                    } else {
                        JOptionPane.showMessageDialog(null, "Student with Roll Number " + rollnoToDelete + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error deleting student: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else { // Cancel button
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new FacultyDelete ();
    }
}