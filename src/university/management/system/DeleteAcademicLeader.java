    package university.management.system;

    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.*;
    import java.io.*;
    import java.util.ArrayList;
    import java.util.List;

    public class DeleteAcademicLeader extends JFrame implements ActionListener {

        Choice cCourseCode;
        JLabel labelCourseName, labelDept, labelCredits;
        JButton delete, cancel;

        DeleteAcademicLeader() {
            setSize(700, 450);
            setLocation(450, 150);
            setLayout(null);
            getContentPane().setBackground(Color.WHITE);

            JLabel heading = new JLabel("Delete Academic Course");
            heading.setBounds(50, 20, 400, 40);
            heading.setFont(new Font("Tahoma", Font.BOLD, 25));
            add(heading);

            JLabel lblcode = new JLabel("Select Course Code");
            lblcode.setBounds(50, 100, 200, 20);
            lblcode.setFont(new Font("serif", Font.PLAIN, 20));
            add(lblcode);

            cCourseCode = new Choice();
            cCourseCode.setBounds(250, 100, 200, 20);
            add(cCourseCode);

            // Load Course Codes from file
            try (BufferedReader br = new BufferedReader(new FileReader("AcademicLeaders.txt"))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] data = line.split("\\|");
                    cCourseCode.add(data[0]); // Assuming Code is index 0
                }
            } catch (Exception e) {
                System.out.println("No courses found.");
            }

            // Labels for display
            JLabel lblname = new JLabel("Course Name:");
            lblname.setBounds(50, 150, 150, 30);
            add(lblname);

            labelCourseName = new JLabel();
            labelCourseName.setBounds(200, 150, 300, 30);
            add(labelCourseName);

            JLabel lbldept = new JLabel("Department:");
            lbldept.setBounds(50, 200, 150, 30);
            add(lbldept);

            labelDept = new JLabel();
            labelDept.setBounds(200, 200, 300, 30);
            add(labelDept);

            // Fetch initial data
            if (cCourseCode.getItemCount() > 0) {
                loadCourseDetails(cCourseCode.getSelectedItem());
            }

            cCourseCode.addItemListener(ie -> loadCourseDetails(cCourseCode.getSelectedItem()));

            delete = new JButton("Delete Class");
            delete.setBounds(150, 300, 150, 30);
            delete.setBackground(Color.BLACK);
            delete.setForeground(Color.WHITE);
            delete.addActionListener(this);
            add(delete);

            cancel = new JButton("Cancel");
            cancel.setBounds(350, 300, 150, 30);
            cancel.addActionListener(this);
            add(cancel);

            setVisible(true);
        }

        private void loadCourseDetails(String code) {
            try (BufferedReader br = new BufferedReader(new FileReader("AcademicLeaders.txt"))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] data = line.split("\\|");
                    if (data[0].equals(code)) {
                        labelCourseName.setText(data[1]);
                        labelDept.setText(data[2]);
                        break;
                    }
                }
            } catch (Exception e) { e.printStackTrace(); }
        }

        public void actionPerformed(ActionEvent ae) {
            if (ae.getSource() == delete) {
                String codeToDelete = cCourseCode.getSelectedItem();
                int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete " + codeToDelete + "?");

                if (confirm == JOptionPane.YES_OPTION) {
                    deleteRecord(codeToDelete);
                }
            } else {
                setVisible(false);
            }
        }

        private void deleteRecord(String code) {
            List<String> remaining = new ArrayList<>();
            try {
                BufferedReader br = new BufferedReader(new FileReader("AcademicLeaders.txt"));
                String line;
                while ((line = br.readLine()) != null) {
                    if (!line.split("\\|")[0].equals(code)) {
                        remaining.add(line);        
                    }
                }
                br.close();

                BufferedWriter bw = new BufferedWriter(new FileWriter("AcademicLeaders.txt"));
                for (String s : remaining) {
                    bw.write(s);
                    bw.newLine();
                }
                bw.close();
                JOptionPane.showMessageDialog(null, "Class Deleted Successfully");
                setVisible(false);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }

        public static void main(String[] args) {
            new DeleteAcademicLeader();
        }
    }