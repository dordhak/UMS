package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

import java.util.ArrayList;
import java.util.List;

public class AcademicLeaderDelete extends JFrame implements ActionListener {

    Choice cLeaderId;
    JButton delete, cancel;
    JLabel lblShowName;

    AcademicLeaderDelete() {
        setSize(500, 300);
        setLocation(500, 200);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Delete Academic Leader");
        heading.setBounds(50, 20, 400, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel lblId = new JLabel("Select Leader ID");
        lblId.setBounds(50, 80, 150, 20);
        add(lblId);

        cLeaderId = new Choice();
        cLeaderId.setBounds(200, 80, 150, 20);
        add(cLeaderId);

        try (BufferedReader br = new BufferedReader(new FileReader("academic_leaders.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                cLeaderId.add(line.split("\\|")[2]);
            }
        } catch (Exception e) { }

        delete = new JButton("Delete");
        delete.setBounds(80, 180, 100, 30);
        delete.setBackground(Color.BLACK);
        delete.setForeground(Color.WHITE);
        delete.addActionListener(this);
        add(delete);

        cancel = new JButton("Cancel");
        cancel.setBounds(220, 180, 100, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == delete) {
            String idToDelete = cLeaderId.getSelectedItem();
            List<String> records = new ArrayList<>();
            try {
                BufferedReader br = new BufferedReader(new FileReader("academic_leaders.txt"));
                String line;
                while ((line = br.readLine()) != null) {
                    if (!line.split("\\|")[2].equals(idToDelete)) {
                        records.add(line);
                    }
                }
                br.close();
                BufferedWriter bw = new BufferedWriter(new FileWriter("academic_leaders.txt"));
                for (String r : records) { bw.write(r); bw.newLine(); }
                bw.close();
                JOptionPane.showMessageDialog(null, "Leader Deleted Successfully");
                setVisible(false);
            } catch (Exception e) { e.printStackTrace(); }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AcademicLeaderDelete();
    }
}