/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package slms_k2559356.ui;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import slms_k2559356.model.K2559356_User;
import slms_k2559356.service.K2559356_LibraryService;

/**
 *
 * @author User
 */
public class K2559356_frmUsers extends javax.swing.JFrame {

    private final K2559356_LibraryService service = new K2559356_LibraryService();
    
    

    private void loadUsersTable() {
    DefaultTableModel m = (DefaultTableModel) tblUsers.getModel();
    m.setRowCount(0);
    for (K2559356_User u : service.ds().users) {
        m.addRow(new Object[]{
                u.getUserId(), u.getName(), u.getEmail(), u.getContact(),
                u.getMembershipType(), u.getBorrowLimit(), u.getDueDays()
        });
    }
}

private void clearUserFields() {
    txtUserId.setText("");
    txtUserName.setText("");
    txtEmail.setText("");
    txtContact.setText("");
    if (cmbMemberType.getItemCount() > 0) cmbMemberType.setSelectedIndex(0);
    txtUserId.requestFocus();
}

private void fillUserFieldsFromSelectedRow() {
    int row = tblUsers.getSelectedRow();
    if (row < 0) return;

    txtUserId.setText(String.valueOf(tblUsers.getValueAt(row, 0)));
    txtUserName.setText(String.valueOf(tblUsers.getValueAt(row, 1)));
    txtEmail.setText(String.valueOf(tblUsers.getValueAt(row, 2)));
    txtContact.setText(String.valueOf(tblUsers.getValueAt(row, 3)));
    cmbMemberType.setSelectedItem(String.valueOf(tblUsers.getValueAt(row, 4)));
}

private void wireUsers() {
    btnBackToMenu.addActionListener(e -> dispose());

    tblUsers.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) fillUserFieldsFromSelectedRow();
    });

    btnUserAdd.addActionListener(e -> {
        try {
            String id = txtUserId.getText().trim();
            String name = txtUserName.getText().trim();
            String email = txtEmail.getText().trim();
            String contact = txtContact.getText().trim();
            String type = String.valueOf(cmbMemberType.getSelectedItem());

            if (id.isEmpty() || name.isEmpty())
                throw new IllegalArgumentException("User ID and Name are required.");

            service.addUser(new K2559356_User(id, name, email, contact, type));
            loadUsersTable();
            clearUserFields();
            JOptionPane.showMessageDialog(this, "User added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    btnUserUpdate.addActionListener(e -> {
        try {
            String id = txtUserId.getText().trim();
            if (id.isEmpty()) throw new IllegalArgumentException("Select a user (or enter User ID) to update.");

            String name = txtUserName.getText().trim();
            String email = txtEmail.getText().trim();
            String contact = txtContact.getText().trim();
            String type = String.valueOf(cmbMemberType.getSelectedItem());

            service.updateUser(new K2559356_User(id, name, email, contact, type));
            loadUsersTable();
            JOptionPane.showMessageDialog(this, "User updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    btnUserRemove.addActionListener(e -> {
        try {
            int row = tblUsers.getSelectedRow();
            String userId = (row >= 0) ? String.valueOf(tblUsers.getValueAt(row, 0)) : txtUserId.getText().trim();
            if (userId.isEmpty()) throw new IllegalArgumentException("Select a user from the table to remove.");

            int confirm = JOptionPane.showConfirmDialog(
                    this, "Remove user: " + userId + " ?", "Confirm Remove", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                service.removeUser(userId);
                loadUsersTable();
                clearUserFields();
                JOptionPane.showMessageDialog(this, "User removed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    btnUserClear.addActionListener(e -> {
        clearUserFields();
        JOptionPane.showMessageDialog(this, "Fields cleared.", "Info", JOptionPane.INFORMATION_MESSAGE);
    });
}

    /**
     * Creates new form K2559356_frmUsers
     */
    public K2559356_frmUsers() {
        initComponents();
        wireUsers();
       loadUsersTable();

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        pnlUserForm = new javax.swing.JPanel();
        lblTitleUser = new javax.swing.JLabel();
        lblUserID = new javax.swing.JLabel();
        lblUserName = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        lblMemberType = new javax.swing.JLabel();
        lblContact = new javax.swing.JLabel();
        txtUserId = new javax.swing.JTextField();
        txtUserName = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtContact = new javax.swing.JTextField();
        cmbMemberType = new javax.swing.JComboBox();
        btnUserAdd = new javax.swing.JButton();
        btnBackToMenu = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblUsers = new javax.swing.JTable();
        btnUserRemove = new javax.swing.JButton();
        btnUserUpdate = new javax.swing.JButton();
        btnUserClear = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitle.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        lblTitle.setText("Users Management");

        lblTitleUser.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblTitleUser.setText("User Details");

        lblUserID.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblUserID.setText("User ID");

        lblUserName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblUserName.setText("User Name");

        lblEmail.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblEmail.setText("Email");

        lblMemberType.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblMemberType.setText("Member Type");

        lblContact.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblContact.setText("Contact");

        cmbMemberType.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Student", "Faculty", "Guest" }));

        javax.swing.GroupLayout pnlUserFormLayout = new javax.swing.GroupLayout(pnlUserForm);
        pnlUserForm.setLayout(pnlUserFormLayout);
        pnlUserFormLayout.setHorizontalGroup(
            pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUserFormLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitleUser)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlUserFormLayout.createSequentialGroup()
                .addContainerGap(39, Short.MAX_VALUE)
                .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtUserName, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlUserFormLayout.createSequentialGroup()
                        .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblContact, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblMemberType, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblUserName, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblUserID, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(96, 96, 96)
                        .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtEmail, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnlUserFormLayout.createSequentialGroup()
                                .addComponent(txtContact)
                                .addGap(2, 2, 2))
                            .addGroup(pnlUserFormLayout.createSequentialGroup()
                                .addComponent(cmbMemberType, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 2, Short.MAX_VALUE))
                            .addComponent(txtUserId))))
                .addContainerGap())
        );
        pnlUserFormLayout.setVerticalGroup(
            pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUserFormLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitleUser)
                .addGap(18, 18, 18)
                .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUserID)
                    .addComponent(txtUserId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUserName)
                    .addComponent(txtUserName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEmail)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblContact)
                    .addComponent(txtContact, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMemberType)
                    .addComponent(cmbMemberType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(74, Short.MAX_VALUE))
        );

        btnUserAdd.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnUserAdd.setText("Add");

        btnBackToMenu.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnBackToMenu.setText("Back To Menu");

        tblUsers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "User ID", "Name", "Email", "Contact", "Membership Type", "Borrow Limit", "Due Days"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblUsers);

        btnUserRemove.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnUserRemove.setText("Remove");

        btnUserUpdate.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnUserUpdate.setText("Update");

        btnUserClear.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnUserClear.setText("Clear");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74)
                .addComponent(btnBackToMenu)
                .addGap(114, 114, 114))
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pnlUserForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(95, 95, 95)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnUserUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnUserRemove, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnUserAdd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnUserClear, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(119, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBackToMenu))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(pnlUserForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(btnUserAdd)
                        .addGap(30, 30, 30)
                        .addComponent(btnUserRemove)
                        .addGap(28, 28, 28)
                        .addComponent(btnUserUpdate)
                        .addGap(33, 33, 33)
                        .addComponent(btnUserClear)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(39, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(K2559356_frmUsers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(K2559356_frmUsers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(K2559356_frmUsers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(K2559356_frmUsers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new K2559356_frmUsers().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBackToMenu;
    private javax.swing.JButton btnUserAdd;
    private javax.swing.JButton btnUserClear;
    private javax.swing.JButton btnUserRemove;
    private javax.swing.JButton btnUserUpdate;
    private javax.swing.JComboBox cmbMemberType;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblContact;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblMemberType;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTitleUser;
    private javax.swing.JLabel lblUserID;
    private javax.swing.JLabel lblUserName;
    private javax.swing.JPanel pnlUserForm;
    private javax.swing.JTable tblUsers;
    private javax.swing.JTextField txtContact;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtUserId;
    private javax.swing.JTextField txtUserName;
    // End of variables declaration//GEN-END:variables
}
