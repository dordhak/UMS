package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class LecturerFeedback extends JFrame {
    private String studentId;
    private JTextField lecturerTF;
    private JTextArea commentTA;

    public LecturerFeedback(String studentId) {
        this.studentId = studentId;
        initComponents();
    }

    private void initComponents() {
        setTitle("Provide Comments");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lecturerLbl = new JLabel("Lecturer Name:");
        lecturerLbl.setBounds(30, 30, 100, 30);
        panel.add(lecturerLbl);

        lecturerTF = new JTextField();
        lecturerTF.setBounds(140, 30, 200, 30);
        panel.add(lecturerTF);

        JLabel commentLbl = new JLabel("Comment:");
        commentLbl.setBounds(30, 80, 100, 30);
        panel.add(commentLbl);

        commentTA = new JTextArea();
        JScrollPane scroll = new JScrollPane(commentTA);
        scroll.setBounds(30, 110, 310, 150);
        panel.add(scroll);

        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(140, 280, 100, 30);
        // This listener corresponds to LecturerFeedback$1.class
        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submitComment();
            }
        });
        panel.add(submitBtn);

        add(panel);
    }

    public void submitComment() {
        String lecturer = lecturerTF.getText().trim();
        String comment = commentTA.getText().trim();

        if (lecturer.isEmpty() || comment.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("comments.txt", true))) {
            bw.write(studentId + "|" + lecturer + "|" + comment);
            bw.newLine();
            JOptionPane.showMessageDialog(this, "Comment submitted");
            dispose();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving comment");
        }
    }
}