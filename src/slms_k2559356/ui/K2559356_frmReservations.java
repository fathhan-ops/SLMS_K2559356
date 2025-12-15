/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package slms_k2559356.ui;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import slms_k2559356.model.*;
import slms_k2559356.service.K2559356_LibraryService;


/**
 *
 * @author User
 */
public class K2559356_frmReservations extends javax.swing.JFrame {
    
    private final K2559356_LibraryService service = new K2559356_LibraryService();

    
    private String extractId(String comboText) {
    if (comboText == null) return "";
    int idx = comboText.indexOf(" - ");
    return (idx > 0) ? comboText.substring(0, idx).trim() : comboText.trim();
}

private void loadReservationsTable() {
    DefaultTableModel m = (DefaultTableModel) tblReservations.getModel();
    m.setRowCount(0);

    for (K2559356_Reservation r : service.ds().reservations) {
        m.addRow(new Object[]{
                r.getReservationId(),
                r.getUserId(),
                r.getBookId(),
                r.getReservedOn(),
                r.getStatus()
        });
    }
}

private void clearReservationFields() {
    txtResUserId.setText("");
    txtResBookId.setText("");
    txtResUserId.requestFocus();
}

private void fillFieldsFromTable() {
    int row = tblReservations.getSelectedRow();
    if (row < 0) return;

    txtResUserId.setText(String.valueOf(tblReservations.getValueAt(row, 1)));
    txtResBookId.setText(String.valueOf(tblReservations.getValueAt(row, 2)));
}

private void deleteSelectedReservation() {
    try {
        int row = tblReservations.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this,
                    "Please select a reservation from the table to delete.",
                    "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String resId = String.valueOf(tblReservations.getValueAt(row, 0));

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete Reservation: " + resId + " ?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm != JOptionPane.YES_OPTION) return;

        // Find in datastore and remove
        K2559356_Reservation target = null;
        for (K2559356_Reservation r : service.ds().reservations) {
            if (r.getReservationId().equalsIgnoreCase(resId)) {
                target = r;
                break;
            }
        }

        if (target == null) {
            JOptionPane.showMessageDialog(this,
                    "Reservation not found in memory.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        service.ds().reservations.remove(target);

        loadReservationsTable();
        clearReservationFields();

        JOptionPane.showMessageDialog(this,
                "Reservation deleted successfully!",
                "Success", JOptionPane.INFORMATION_MESSAGE);

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}


private void wireReservationButtons() {

    btnDeleteReservation.addActionListener(e -> deleteSelectedReservation());

    // back button (if exists)
    try {
        btnBackToMenu.addActionListener(e -> dispose());
    } catch (Exception ignored) {}

    tblReservations.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) fillFieldsFromTable();
    });

    // Reserve button
    btnReserve.addActionListener(e -> {
        try {
            String userId = txtResUserId.getText().trim();
            String bookId = txtResBookId.getText().trim();

            if (userId.isEmpty() || bookId.isEmpty()) {
                throw new IllegalArgumentException("Please enter User ID and Book ID.");
            }

            String reservedOn = JOptionPane.showInputDialog(this,
                    "Enter Reserved Date (YYYY-MM-DD):", "2025-12-14");
            if (reservedOn == null) return;
            reservedOn = reservedOn.trim();
            if (reservedOn.isEmpty()) throw new IllegalArgumentException("Reserved date is required.");

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Confirm Reservation?\nUser: " + userId + "\nBook: " + bookId,
                    "Confirm Reserve",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm != JOptionPane.YES_OPTION) return;

            service.reserveBook(userId, bookId, reservedOn);

            loadReservationsTable();
            clearReservationFields();

            JOptionPane.showMessageDialog(this,
                    "Reservation created successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    // Cancel button (must select row)
    btnCancelReservation.addActionListener(e -> {
        try {
            int row = tblReservations.getSelectedRow();
            if (row < 0) throw new IllegalArgumentException("Select a reservation from the table to cancel.");

            String resId = String.valueOf(tblReservations.getValueAt(row, 0));

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Cancel reservation: " + resId + " ?",
                    "Confirm Cancel",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm != JOptionPane.YES_OPTION) return;

            service.cancelReservation(resId);

            loadReservationsTable();
            clearReservationFields();

            JOptionPane.showMessageDialog(this,
                    "Reservation cancelled successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    });
}


    /**
     * Creates new form K2559356_frmReservations
     */
    public K2559356_frmReservations() {
        initComponents();
        wireReservationButtons();
loadReservationsTable();

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        lblTitle = new javax.swing.JLabel();
        btnBackToMenu = new javax.swing.JButton();
        pnlReserveForm = new javax.swing.JPanel();
        lblResUser = new javax.swing.JLabel();
        LblResBook = new javax.swing.JLabel();
        btnReserve = new javax.swing.JButton();
        btnCancelReservation = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblReservations = new javax.swing.JTable();
        txtResUserId = new javax.swing.JTextField();
        txtResBookId = new javax.swing.JTextField();
        btnDeleteReservation = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitle.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        lblTitle.setText("Reservations");

        btnBackToMenu.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnBackToMenu.setText("Back To Menu");

        lblResUser.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblResUser.setText("User ID");

        LblResBook.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        LblResBook.setText("Book ID");

        btnReserve.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnReserve.setText("Reserve");

        btnCancelReservation.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnCancelReservation.setText("Cancel Reservation");

        tblReservations.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Reservation ID", "User ID", "Book ID", "Reserved ON", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblReservations);

        btnDeleteReservation.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnDeleteReservation.setText("Delete");

        javax.swing.GroupLayout pnlReserveFormLayout = new javax.swing.GroupLayout(pnlReserveForm);
        pnlReserveForm.setLayout(pnlReserveFormLayout);
        pnlReserveFormLayout.setHorizontalGroup(
            pnlReserveFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlReserveFormLayout.createSequentialGroup()
                .addGap(136, 136, 136)
                .addGroup(pnlReserveFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlReserveFormLayout.createSequentialGroup()
                        .addComponent(btnReserve)
                        .addGap(99, 99, 99)
                        .addComponent(btnCancelReservation)
                        .addGap(92, 92, 92)
                        .addComponent(btnDeleteReservation))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlReserveFormLayout.createSequentialGroup()
                        .addGroup(pnlReserveFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LblResBook)
                            .addComponent(lblResUser, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(198, 198, 198)
                        .addGroup(pnlReserveFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtResUserId, javax.swing.GroupLayout.DEFAULT_SIZE, 136, Short.MAX_VALUE)
                            .addComponent(txtResBookId))))
                .addGap(0, 100, Short.MAX_VALUE))
            .addGroup(pnlReserveFormLayout.createSequentialGroup()
                .addGap(96, 96, 96)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlReserveFormLayout.setVerticalGroup(
            pnlReserveFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlReserveFormLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(pnlReserveFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblResUser)
                    .addComponent(txtResUserId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(52, 52, 52)
                .addGroup(pnlReserveFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblResBook)
                    .addComponent(txtResBookId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(pnlReserveFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnReserve)
                    .addComponent(btnCancelReservation)
                    .addComponent(btnDeleteReservation))
                .addGap(31, 31, 31)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(36, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(333, 333, 333)
                        .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(102, 102, 102)
                        .addComponent(btnBackToMenu))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(pnlReserveForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(54, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitle)
                    .addComponent(btnBackToMenu))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlReserveForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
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
            java.util.logging.Logger.getLogger(K2559356_frmReservations.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(K2559356_frmReservations.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(K2559356_frmReservations.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(K2559356_frmReservations.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new K2559356_frmReservations().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LblResBook;
    private javax.swing.JButton btnBackToMenu;
    private javax.swing.JButton btnCancelReservation;
    private javax.swing.JButton btnDeleteReservation;
    private javax.swing.JButton btnReserve;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblResUser;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlReserveForm;
    private javax.swing.JTable tblReservations;
    private javax.swing.JTextField txtResBookId;
    private javax.swing.JTextField txtResUserId;
    // End of variables declaration//GEN-END:variables
}
