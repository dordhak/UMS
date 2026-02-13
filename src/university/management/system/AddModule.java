package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddModule extends JFrame implements ActionListener {

    // Reference to the modules available (matching FeeStructure column headers)
    String[] modules = {"Btech", "Mtech", "BCA", "MCA", "Bsc", "Msc", "MBA", "BBA"};
    
    JComboBox<String> cbModules;
    JTextField tfSem1, tfSem2, tfSem3, tfSem4;
    JButton btnProcess, btnCancel;

    AddModule() {
        setSize(500, 500);
        setLocation(450, 150);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 245, 245));

        JLabel heading = new JLabel("Module Management");
        heading.setBounds(130, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 22));
        add(heading);

        // JComboBox Reference: Populated with the modules array
        JLabel lblModule = new JLabel("Select Module:");
        lblModule.setBounds(50, 80, 150, 30);
        lblModule.setFont(new Font("serif", Font.PLAIN, 18));
        add(lblModule);

        cbModules = new JComboBox<>(modules);
        cbModules.setBounds(200, 80, 200, 30);
        cbModules.setBackground(Color.WHITE);
        add(cbModules);

        // Input fields for Semester Fees (as seen in FeeStructure)
        JLabel lblSem1 = new JLabel("Semester 1 Fee:");
        lblSem1.setBounds(50, 140, 150, 30);
        lblSem1.setFont(new Font("serif", Font.PLAIN, 18));
        add(lblSem1);

        tfSem1 = new JTextField();
        tfSem1.setBounds(200, 140, 200, 30);
        add(tfSem1);

        JLabel lblSem2 = new JLabel("Semester 2 Fee:");
        lblSem2.setBounds(50, 190, 150, 30);
        lblSem2.setFont(new Font("serif", Font.PLAIN, 18));
        add(lblSem2);

        tfSem2 = new JTextField();
        tfSem2.setBounds(200, 190, 200, 30);
        add(tfSem2);

        // Buttons
        btnProcess = new JButton("Process Data");
        btnProcess.setBounds(100, 350, 120, 30);
        btnProcess.setBackground(Color.BLACK);
        btnProcess.setForeground(Color.WHITE);
        btnProcess.addActionListener(this);
        add(btnProcess);

        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(250, 350, 120, 30);
        btnCancel.setBackground(Color.BLACK);
        btnCancel.setForeground(Color.WHITE);
        btnCancel.addActionListener(this);
        add(btnCancel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnProcess) {
            String selectedModule = (String) cbModules.getSelectedItem();
            String fee1 = tfSem1.getText();
            String fee2 = tfSem2.getText();

            // Displaying information without saving to fee.txt
            String message = "Module: " + selectedModule + "\nSem 1: " + fee1 + "\nSem 2: " + fee2;
            JOptionPane.showMessageDialog(null, message, "Submission Details", JOptionPane.INFORMATION_MESSAGE);
            
            setVisible(false);
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AddModule();
    }
}