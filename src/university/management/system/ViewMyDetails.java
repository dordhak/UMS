package university.management.system;

import java.awt.HeadlessException;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class ViewMyDetails extends javax.swing.JFrame {

    // Standardized file path
    private final String FILE_PATH = "teachers.txt";

    public ViewMyDetails(String searchID) {
        initComponents();
        this.setLocationRelativeTo(null); // Center on screen
        LecIDTF.setText(searchID);
        loadFileData(searchID);
    }

    // Default constructor for NetBeans Preview/Main
    public ViewMyDetails() {
        initComponents();
    }

    private void loadFileData(String searchID) {
        File f = new File(FILE_PATH);
        if (!f.exists()) {
            JOptionPane.showMessageDialog(this, "Data file not found: " + f.getAbsolutePath());
            return;
        }

        try (Scanner reader = new Scanner(f)) {
            boolean found = false;
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                if (line.trim().isEmpty()) continue;

                String[] data = line.split("\\|");
                
                if (data.length > 0 && data[0].trim().equals(searchID)) {
                    LecIDTF.setText(data[0].trim());                        
                    if(data.length > 1) usernameTF.setText(data[1].trim());                       
                    if(data.length > 2) LecNameTF.setText(data[2].trim());
                    if(data.length > 3) LecDepartTF.setText(data[3].trim());                        
                    if(data.length > 4) passwordPF.setText(data[4].trim());            
                    if(data.length > 5) emailTF.setText(data[5].trim());      
                    if(data.length > 6) contactTF.setText(data[6].trim());    
                    found = true;
                    break;
                }
            }
            if (!found) {
                JOptionPane.showMessageDialog(this, "Lecturer details not found for ID: " + searchID);
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void UpdateBtnActionPerformed(java.awt.event.ActionEvent evt) {                                           
        String targetID = LecIDTF.getText().trim();
        File file = new File(FILE_PATH);
        List<String> fileContent = new ArrayList<>();
        boolean updated = false;

        try {
            // Read all lines and replace the one matching targetID
            try (Scanner reader = new Scanner(file)) {
                while (reader.hasNextLine()) {
                    String line = reader.nextLine();
                    String[] data = line.split("\\|");

                    if (data.length > 0 && data[0].trim().equals(targetID)) {
                        // Reconstruct line from text fields
                        String updatedLine = LecIDTF.getText() + "|" + 
                                           usernameTF.getText() + "|" + 
                                           LecNameTF.getText() + "|" + 
                                           LecDepartTF.getText() + "|" + 
                                           new String(passwordPF.getPassword()) + "|" + 
                                           emailTF.getText() + "|" + 
                                           contactTF.getText();
                        fileContent.add(updatedLine);
                        updated = true;
                    } else {
                        fileContent.add(line);
                    }
                }
            }

            // Write content back to the same file
            try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
                for (String line : fileContent) {
                    writer.println(line);
                }
            }

            if (updated) {
                JOptionPane.showMessageDialog(this, "Profile Updated Successfully!");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving data: " + e.getMessage());
        }
    }                                          

    private void closeBtnActionPerformed(java.awt.event.ActionEvent evt) {                                         
        this.dispose();
    }                                        

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        lecIDLbl = new javax.swing.JLabel();
        nameLbl = new javax.swing.JLabel();
        departlLbl = new javax.swing.JLabel();
        emailLbl = new javax.swing.JLabel();
        LecIDTF = new javax.swing.JTextField();
        LecNameTF = new javax.swing.JTextField();
        LecDepartTF = new javax.swing.JTextField();
        UpdateBtn = new javax.swing.JButton();
        closeBtn = new javax.swing.JButton();
        emailTF = new javax.swing.JTextField();
        titlelbl = new javax.swing.JLabel();
        contactlbl = new javax.swing.JLabel();
        contactTF = new javax.swing.JTextField();
        passlbl = new javax.swing.JLabel();
        passwordPF = new javax.swing.JPasswordField();
        jLabel1 = new javax.swing.JLabel();
        usernameTF = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lecIDLbl.setText("Lecturer ID: ");
        nameLbl.setText("Name: ");
        departlLbl.setText("Department: ");
        emailLbl.setText("Email: ");

        LecIDTF.setEditable(false);
        LecNameTF.setEditable(false); // Locked - usually changed by HR
        LecDepartTF.setEditable(false); // Locked

        UpdateBtn.setText("Update Profile");
        UpdateBtn.addActionListener(evt -> UpdateBtnActionPerformed(evt));

        closeBtn.setText("Close");
        closeBtn.addActionListener(evt -> closeBtnActionPerformed(evt));

        titlelbl.setFont(new java.awt.Font("Times New Roman", 1, 24)); 
        titlelbl.setText("Your Profile ");

        contactlbl.setText("Contact :");
        passlbl.setText("Password:");
        jLabel1.setText("Username:");

        // Layout generated to mimic your previous setup
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titlelbl)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(UpdateBtn)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(closeBtn))
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(nameLbl)
                                .addComponent(departlLbl)
                                .addComponent(emailLbl)
                                .addComponent(lecIDLbl)
                                .addComponent(contactlbl)
                                .addComponent(passlbl)
                                .addComponent(jLabel1))
                            .addGap(39, 39, 39)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(LecIDTF)
                                .addComponent(LecNameTF)
                                .addComponent(LecDepartTF)
                                .addComponent(contactTF)
                                .addComponent(passwordPF)
                                .addComponent(usernameTF)
                                .addComponent(emailTF, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)))))
                .addContainerGap(50, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(titlelbl)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lecIDLbl)
                    .addComponent(LecIDTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LecNameTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nameLbl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LecDepartTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(departlLbl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(emailTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(emailLbl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(contactlbl)
                    .addComponent(contactTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(usernameTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(passlbl)
                    .addComponent(passwordPF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(UpdateBtn)
                    .addComponent(closeBtn))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>                        

    // Variables declaration
    private javax.swing.JTextField LecDepartTF;
    private javax.swing.JTextField LecIDTF;
    private javax.swing.JTextField LecNameTF;
    private javax.swing.JButton UpdateBtn;
    private javax.swing.JButton closeBtn;
    private javax.swing.JTextField contactTF;
    private javax.swing.JLabel contactlbl;
    private javax.swing.JLabel departlLbl;
    private javax.swing.JLabel emailLbl;
    private javax.swing.JTextField emailTF;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lecIDLbl;
    private javax.swing.JLabel nameLbl;
    private javax.swing.JLabel passlbl;
    private javax.swing.JPasswordField passwordPF;
    private javax.swing.JLabel titlelbl;
    private javax.swing.JTextField usernameTF;
}