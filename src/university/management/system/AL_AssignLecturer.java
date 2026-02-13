package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class AL_AssignLecturer extends JFrame {
    private JComboBox<String> cmbModules, cmbLecturers;
    private JTextArea txtAssignments;
    private final String MODULES_FILE = "src/modules/modules.txt";
    private final String LECTURERS_FILE = "teachers.txt";
    private final String ASSIGNMENTS_FILE = "assignments.txt";

    public AL_AssignLecturer() {
        setTitle("Assign Lecturer");
        setSize(750, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);

        add(new JLabel("Subject:") {{ setBounds(20, 60, 100, 25); }});
        cmbModules = new JComboBox<>();
        cmbModules.setBounds(120, 60, 280, 25);
        add(cmbModules);

        add(new JLabel("Lecturer:") {{ setBounds(20, 100, 100, 25); }});
        cmbLecturers = new JComboBox<>();
        cmbLecturers.setBounds(120, 100, 280, 25);
        add(cmbLecturers);

        JButton btnAssign = new JButton("Assign");
        btnAssign.setBounds(420, 60, 120, 30);
        btnAssign.setBackground(Color.BLACK);
        btnAssign.setForeground(Color.WHITE);
        add(btnAssign);

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(420, 100, 120, 30);
        add(btnRefresh);

        txtAssignments = new JTextArea();
        txtAssignments.setEditable(false);
        JScrollPane sp = new JScrollPane(txtAssignments);
        sp.setBounds(20, 180, 700, 260);
        add(sp);

        btnAssign.addActionListener(e -> {
            if (cmbModules.getSelectedItem() == null || cmbLecturers.getSelectedItem() == null) return;
            saveAssignment(cmbModules.getSelectedItem().toString(), cmbLecturers.getSelectedItem().toString());
        });

        btnRefresh.addActionListener(e -> refreshData());
        refreshData();
        setVisible(true);
    }

    private void refreshData() {
        cmbModules.removeAllItems();
        try (BufferedReader br = new BufferedReader(new FileReader(MODULES_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length >= 2) cmbModules.addItem(p[1].trim());
            }
        } catch (Exception e) {}

        cmbLecturers.removeAllItems();
        try (BufferedReader br = new BufferedReader(new FileReader(LECTURERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length >= 3) cmbLecturers.addItem(p[2].trim());
            }
        } catch (Exception e) {}
        loadAssignments();
    }

    private void saveAssignment(String sub, String lec) {
        ArrayList<String> lines = new ArrayList<>();
        boolean exists = false;
        try {
            File f = new File(ASSIGNMENTS_FILE);
            if (f.exists()) {
                BufferedReader br = new BufferedReader(new FileReader(f));
                String l;
                while ((l = br.readLine()) != null) {
                    if (l.startsWith(sub + "|")) {
                        lines.add(sub + "|" + lec);
                        exists = true;
                    } else { lines.add(l); }
                }
                br.close();
            }
            if (!exists) lines.add(sub + "|" + lec);
            PrintWriter pw = new PrintWriter(new FileWriter(ASSIGNMENTS_FILE));
            for (String s : lines) pw.println(s);
            pw.close();
            loadAssignments();
        } catch (Exception ex) {}
    }

    private void loadAssignments() {
        txtAssignments.setText("");
        try (BufferedReader br = new BufferedReader(new FileReader(ASSIGNMENTS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                txtAssignments.append(line.replace("|", "  ➜  ") + "\n");
            }
        } catch (Exception e) {}
    }
}