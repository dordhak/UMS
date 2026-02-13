package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class AL_ManageModules extends JFrame {
    private JTextArea txtModules;
    private JTextField txtCode, txtNewName;
    private final String MASTER_FILE = "src/modules/modules.txt";
    private final String MIRROR_FILE = "src/modules/subjects.txt";

    public AL_ManageModules() {
        setTitle("Manage Subjects (Synced)");
        setSize(650, 480);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);

        // Updated Label to reflect content
        JLabel lbl = new JLabel("Module List (Code & Name)");
        lbl.setFont(new Font("Tahoma", Font.BOLD, 14));
        lbl.setBounds(260, 20, 300, 25);
        add(lbl);

        JButton btnAdd = new JButton("Add Module");
        btnAdd.setBounds(40, 60, 180, 35);
        add(btnAdd);

        JButton btnRefresh = new JButton("Refresh List");
        btnRefresh.setBounds(40, 110, 180, 35);
        add(btnRefresh);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(40, 160, 180, 35);
        add(btnBack);

        txtModules = new JTextArea();
        txtModules.setEditable(false);
        // Monospaced font is vital for alignment
        txtModules.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane sp = new JScrollPane(txtModules);
        sp.setBounds(260, 50, 350, 230);
        add(sp);

        add(new JLabel("Module Code:") {{ setBounds(40, 310, 100, 25); }});
        txtCode = new JTextField();
        txtCode.setBounds(140, 310, 100, 25);
        add(txtCode);

        add(new JLabel("New Name:") {{ setBounds(260, 310, 80, 25); }});
        txtNewName = new JTextField();
        txtNewName.setBounds(340, 310, 270, 25);
        add(txtNewName);

        JButton btnUpdate = new JButton("Update Name");
        btnUpdate.setBounds(140, 350, 150, 35);
        btnUpdate.setBackground(new Color(30, 144, 255));
        btnUpdate.setForeground(Color.WHITE);
        add(btnUpdate);

        JButton btnDelete = new JButton("Delete Module");
        btnDelete.setBounds(300, 350, 150, 35);
        btnDelete.setBackground(new Color(220, 20, 60));
        btnDelete.setForeground(Color.WHITE);
        add(btnDelete);

        btnAdd.addActionListener(e -> new AL_AddModule().setVisible(true));
        btnBack.addActionListener(e -> dispose());
        btnRefresh.addActionListener(e -> loadSubjectsOnly());
        
        btnUpdate.addActionListener(e -> {
            if (syncProcess(txtCode.getText().trim(), txtNewName.getText().trim(), false)) {
                JOptionPane.showMessageDialog(this, "Updated in both files!");
                loadSubjectsOnly();
            }
        });

        btnDelete.addActionListener(e -> {
            if (syncProcess(txtCode.getText().trim(), null, true)) {
                JOptionPane.showMessageDialog(this, "Deleted from both files!");
                loadSubjectsOnly();
            }
        });

        loadSubjectsOnly();
        setVisible(true);
    }

    // --- LOGIC CHANGE HERE ---
    private void loadSubjectsOnly() {
        txtModules.setText(String.format("%-10s | %s\n", "CODE", "NAME"));
        txtModules.append("-----------------------------------\n");
        
        try (BufferedReader br = new BufferedReader(new FileReader(MASTER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length >= 2) {
                    // %-10s pads the code to 10 characters for a table-like look
                    txtModules.append(String.format("%-10s | %s\n", p[0].trim(), p[1].trim()));
                }
            }
        } catch (Exception e) { 
            txtModules.setText("No data found or file missing."); 
        }
    }

    private boolean syncProcess(String code, String newName, boolean isDelete) {
        List<String> lines = new ArrayList<>();
        boolean found = false;
        try (BufferedReader br = new BufferedReader(new FileReader(MASTER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p[0].trim().equalsIgnoreCase(code)) {
                    found = true;
                    if (!isDelete) lines.add(p[0] + "|" + newName);
                } else { lines.add(line); }
            }
        } catch (Exception e) { return false; }

        if (!found) {
            JOptionPane.showMessageDialog(this, "Code not found!");
            return false;
        }

        String[] targets = {MASTER_FILE, MIRROR_FILE};
        for (String path : targets) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
                for (String l : lines) pw.println(l);
            } catch (Exception e) { return false; }
        }
        return true;
    }
}