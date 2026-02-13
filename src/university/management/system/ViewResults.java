package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.HashMap;

public class ViewResults extends JFrame {
    private String studentId, selectedSemester;
    private JTextArea resultsTA;

    public ViewResults(String studentId, String selectedSemester) {
        this.studentId = studentId;
        this.selectedSemester = selectedSemester;
        
        initComponents();
        loadResults();
        setVisible(true);
    }

    private void initComponents() {
        setTitle("Academic Transcript - " + studentId);
        setSize(550, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        resultsTA = new JTextArea();
        resultsTA.setEditable(false);
        resultsTA.setFont(new Font("Monospaced", Font.PLAIN, 13));
        resultsTA.setBackground(new Color(245, 245, 245));
        resultsTA.setMargin(new Insets(20, 20, 20, 20));
        
        JScrollPane scrollPane = new JScrollPane(resultsTA);
        add(scrollPane, BorderLayout.CENTER);

        JButton btnClose = new JButton("Close Transcript");
        btnClose.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnClose.addActionListener(e -> dispose());
        add(btnClose, BorderLayout.SOUTH);
    }

    // Integrated grading logic
    private String getGrade(int mark) {
        if (mark >= 80) return "A+";
        if (mark >= 75) return "A";
        if (mark >= 70) return "B+";
        if (mark >= 60) return "B";
        if (mark >= 50) return "C";
        return "F";
    }

    public void loadResults() {
        StringBuilder sb = new StringBuilder();
        HashMap<String, String[]> marksMap = new HashMap<>();

        try {
            // 1. Load Marks into memory for quick matching
            File mFile = new File("marks.txt");
            if (mFile.exists()) {
                try (BufferedReader br = new BufferedReader(new FileReader(mFile))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        String[] d = line.split("\\|");
                        // Case-insensitive ID check
                        if (d.length >= 3 && d[0].trim().equalsIgnoreCase(studentId)) {
                            String[] m = new String[5];
                            for (int i = 0; i < 5; i++) {
                                m[i] = (i + 2 < d.length) ? d[i + 2].trim() : "0";
                            }
                            // Store using lowercase key for safer lookup
                            marksMap.put(d[1].trim().toLowerCase(), m);
                        }
                    }
                }
            }

            // 2. Load Subjects and generate the report
            try (BufferedReader br = new BufferedReader(new FileReader("subjects.txt"))) {
                String line;
                boolean found = false;
                while ((line = br.readLine()) != null) {
                    String[] d = line.split("\\|");
                    // Match Student ID and Selected Semester
                    if (d.length >= 2 && d[0].trim().equalsIgnoreCase(studentId) && 
                        d[1].trim().equalsIgnoreCase(selectedSemester)) {
                        
                        found = true;
                        sb.append("--------------------------------------------------\n");
                        sb.append("            ASIA PACIFIC UNIVERSITY               \n");
                        sb.append("--------------------------------------------------\n");
                        sb.append("STUDENT ID : ").append(studentId.toUpperCase()).append("\n");
                        sb.append("SEMESTER   : ").append(selectedSemester.toUpperCase()).append("\n");
                        sb.append("--------------------------------------------------\n");
                        sb.append(String.format("%-20s | %-7s | %-5s\n", "SUBJECT", "MARKS", "GRADE"));
                        sb.append("--------------------------------------------------\n");

                        String[] marks = marksMap.get(selectedSemester.toLowerCase());
                        double total = 0;

                        for (int i = 0; i < 5; i++) {
                            String sub = (i + 2 < d.length) ? d[i + 2].trim() : "N/A";
                            String mStr = (marks != null) ? marks[i] : "0";
                            int val = Integer.parseInt(mStr);
                            total += val;
                            sb.append(String.format("%-20s | %-7s | %-5s\n", sub, mStr, getGrade(val)));
                        }
                        
                        sb.append("--------------------------------------------------\n");
                        sb.append(String.format("AVERAGE SCORE: %.2f%%\n", total / 5));
                        sb.append("-------------------------------------- STATUS: ").append((total/5 >= 50) ? "PASS" : "FAIL").append("\n");
                        sb.append("--------------------------------------------------\n");
                    }
                }

                if (!found) {
                    sb.append("\nRecord not found for:\n");
                    sb.append("ID: ").append(studentId).append("\n");
                    sb.append("Term: ").append(selectedSemester).append("\n\n");
                    sb.append("Please ensure subjects are registered.");
                }
                
                resultsTA.setText(sb.toString());
            }
        } catch (Exception e) {
            resultsTA.setText("Error loading data: " + e.getMessage());
        }
    }
}