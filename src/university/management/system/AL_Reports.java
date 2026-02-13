/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package university.management.system;

import javax.swing.*;
import java.io.*;
import java.util.*;

public class AL_Reports extends JFrame {

    private JTextArea txtReport;

    private static final String MODULES_FILE = "src/modules/modules.txt";
    private static final String LECTURERS_FILE = "src/lecturers/lecturers.txt";
    private static final String ASSIGNMENTS_FILE = "src/assignments/assignments.txt";

    public AL_Reports() {

        setTitle("Academic Leader - Analyzed Reports");
        setSize(800, 520);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel lbl = new JLabel("Analyzed Reports");
        lbl.setBounds(30, 20, 300, 25);
        add(lbl);

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(30, 60, 120, 30);
        add(btnRefresh);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(160, 60, 120, 30);
        add(btnBack);

        txtReport = new JTextArea();
        txtReport.setEditable(false);

        JScrollPane sp = new JScrollPane(txtReport);
        sp.setBounds(30, 110, 720, 340);
        add(sp);

        btnBack.addActionListener(e -> dispose());
        btnRefresh.addActionListener(e -> generateReport());

        generateReport();
        setVisible(true);
    }

    private void generateReport() {
        int totalModules = countNonEmptyLines(MODULES_FILE);
        int totalLecturers = countNonEmptyLines(LECTURERS_FILE);
        int totalAssignments = countNonEmptyLines(ASSIGNMENTS_FILE);

        // Module codes from modules.txt (CODE|NAME)
        Map<String, String> moduleCodeToName = loadCodeToName(MODULES_FILE);

        // Assigned module codes from assignments.txt (CODE|LECTURERID)
        Set<String> assignedModuleCodes = loadFirstColumnAsSet(ASSIGNMENTS_FILE);

        List<String> unassignedModules = new ArrayList<>();
        for (String code : moduleCodeToName.keySet()) {
            if (!assignedModuleCodes.contains(code)) {
                unassignedModules.add(code + " | " + moduleCodeToName.get(code));
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("SUMMARY\n");
        sb.append("Total Modules: ").append(totalModules).append("\n");
        sb.append("Total Lecturers: ").append(totalLecturers).append("\n");
        sb.append("Total Assignments: ").append(totalAssignments).append("\n\n");

        sb.append("UNASSIGNED MODULES (Code | Name)\n");
        if (unassignedModules.isEmpty()) {
            sb.append("All modules are assigned.\n");
        } else {
            for (String m : unassignedModules) sb.append("- ").append(m).append("\n");
        }

        txtReport.setText(sb.toString());
    }

    private int countNonEmptyLines(String path) {
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) count++;
            }
        } catch (Exception ignored) {}
        return count;
    }

    private Set<String> loadFirstColumnAsSet(String path) {
        Set<String> set = new HashSet<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("\\|", 2);
                if (parts.length >= 1) set.add(parts[0].trim().toUpperCase());
            }
        } catch (Exception ignored) {}
        return set;
    }

    private Map<String, String> loadCodeToName(String path) {
        Map<String, String> map = new LinkedHashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("\\|", 2);
                if (parts.length == 2) {
                    map.put(parts[0].trim().toUpperCase(), parts[1].trim());
                }
            }
        } catch (Exception ignored) {}
        return map;
    }
}

