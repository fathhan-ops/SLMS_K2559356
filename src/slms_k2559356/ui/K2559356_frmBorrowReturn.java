/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package slms_k2559356.ui;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import slms_k2559356.model.K2559356_BorrowRecord;
import slms_k2559356.model.K2559356_Book;
import slms_k2559356.model.K2559356_User;
import slms_k2559356.service.K2559356_LibraryService;


/**
 *
 * @author User
 */
public class K2559356_frmBorrowReturn extends javax.swing.JFrame {

    private final K2559356_LibraryService service = new K2559356_LibraryService();

private void setReadOnlyFields() {
    txtDueDate.setEditable(false);
    txtRecordId.setEditable(false);
    txtFineAmount.setEditable(false);
}

private void loadBorrowRecordsTable() {
    DefaultTableModel m = (DefaultTableModel) tblBorrowRecords.getModel();
    m.setRowCount(0);

    for (K2559356_BorrowRecord r : service.ds().borrowRecords) {
        m.addRow(new Object[]{
                r.getRecordId(),
                r.getUserId(),
                r.getBookId(),
                r.getBorrowDate(),
                r.getDueDate(),
                r.getReturnDate(),
                r.getOverdueDays(),
                r.getFine()
        });
    }
}

private void clearBorrowFields() {
    txtBorrowUserId.setText("");
    txtBorrowBookId.setText("");
    txtBorrowDate.setText("");
    txtDueDate.setText("");
    txtBorrowUserId.requestFocus();
}

private void clearReturnFields() {
    txtRecordId.setText("");
    txtReturnUserId.setText("");
    txtReturnBookId.setText("");
    txtReturnDate.setText("");
    txtOverdueDays.setText("");
    txtFineAmount.setText("");
}

private K2559356_BorrowRecord findRecordById(String recordId) {
    for (K2559356_BorrowRecord r : service.ds().borrowRecords) {
        if (r.getRecordId().equalsIgnoreCase(recordId)) return r;
    }
    return null;
}

private void fillReturnFieldsFromSelectedRow() {
    int row = tblBorrowRecords.getSelectedRow();
    if (row < 0) return;

    String recordId = String.valueOf(tblBorrowRecords.getValueAt(row, 0));
    String userId = String.valueOf(tblBorrowRecords.getValueAt(row, 1));
    String bookId = String.valueOf(tblBorrowRecords.getValueAt(row, 2));

    txtRecordId.setText(recordId);
    txtReturnUserId.setText(userId);
    txtReturnBookId.setText(bookId);

    // If already returned, show data too
    txtReturnDate.setText(String.valueOf(tblBorrowRecords.getValueAt(row, 5)));
    txtOverdueDays.setText(String.valueOf(tblBorrowRecords.getValueAt(row, 6)));
    txtFineAmount.setText(String.valueOf(tblBorrowRecords.getValueAt(row, 7)));
}

private void wireBorrowReturnTextFieldVersion() {

    btnDeleteRecord.addActionListener(e -> deleteSelectedBorrowRecord());

    btnBackToMenu.addActionListener(e -> dispose());

    // table click -> fill return area
    tblBorrowRecords.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) fillReturnFieldsFromSelectedRow();
    });

    // Borrow
    btnBorrow.addActionListener(e -> {
        try {
            String userId = txtBorrowUserId.getText().trim();
            String bookId = txtBorrowBookId.getText().trim();
            String borrowDate = txtBorrowDate.getText().trim();

            if (userId.isEmpty() || bookId.isEmpty() || borrowDate.isEmpty()) {
                throw new IllegalArgumentException("Please enter User ID, Book ID and Borrow Date.");
            }

            K2559356_User u = service.findUser(userId);
            if (u == null) throw new IllegalArgumentException("User not found: " + userId);

            K2559356_Book b = service.findBook(bookId);
            if (b == null) throw new IllegalArgumentException("Book not found: " + bookId);

            // Show due date preview (nice UI)
            String dueText = service.computeDueDateText(borrowDate, u.getDueDays());
            txtDueDate.setText(dueText);

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Confirm Borrow?\nUser: " + userId + "\nBook: " + bookId + "\nDue: " + dueText,
                    "Confirm Borrow",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm != JOptionPane.YES_OPTION) return;

            service.borrowBook(userId, bookId, borrowDate);

            loadBorrowRecordsTable();
            clearBorrowFields();

            JOptionPane.showMessageDialog(this, "Borrow successful!", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    btnBorrowClear.addActionListener(e -> {
        clearBorrowFields();
        JOptionPane.showMessageDialog(this, "Borrow fields cleared.", "Info", JOptionPane.INFORMATION_MESSAGE);
    });

    // Return (by Record ID)
    btnReturn.addActionListener(e -> {
        try {
            String recordId = txtRecordId.getText().trim();
            String userId = txtReturnUserId.getText().trim();
            String bookId = txtReturnBookId.getText().trim();
            String returnDate = txtReturnDate.getText().trim();
            String overdueStr = txtOverdueDays.getText().trim();

            if (recordId.isEmpty()) throw new IllegalArgumentException("Please select a record from the table (Record ID).");
            if (userId.isEmpty() || bookId.isEmpty() || returnDate.isEmpty())
                throw new IllegalArgumentException("Please fill User ID, Book ID and Return Date.");
            if (overdueStr.isEmpty()) overdueStr = "0";

            int overdueDays;
            try {
                overdueDays = Integer.parseInt(overdueStr);
                if (overdueDays < 0) throw new NumberFormatException();
            } catch (NumberFormatException nfe) {
                throw new IllegalArgumentException("Overdue Days must be a valid number (0 or more).");
            }

            K2559356_BorrowRecord r = findRecordById(recordId);
            if (r == null) throw new IllegalArgumentException("Record not found: " + recordId);
            if (r.isReturned()) throw new IllegalArgumentException("This record is already returned.");

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Confirm Return?\nRecord: " + recordId + "\nUser: " + userId + "\nBook: " + bookId,
                    "Confirm Return",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm != JOptionPane.YES_OPTION) return;

            double fine = service.returnBook(userId, bookId, returnDate, overdueDays);
            txtFineAmount.setText(String.valueOf(fine));

            loadBorrowRecordsTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Return successful!\nFine: LKR " + fine,
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    btnReturnClear.addActionListener(e -> {
        clearReturnFields();
        JOptionPane.showMessageDialog(this, "Return fields cleared.", "Info", JOptionPane.INFORMATION_MESSAGE);
    });

}

private void deleteSelectedBorrowRecord() {
    try {
        int row = tblBorrowRecords.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this,
                    "Please select a record from the table to delete.",
                    "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String recordId = String.valueOf(tblBorrowRecords.getValueAt(row, 0));

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete Record: " + recordId + " ?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm != JOptionPane.YES_OPTION) return;

        // Find record in datastore
        K2559356_BorrowRecord target = null;
        for (K2559356_BorrowRecord r : service.ds().borrowRecords) {
            if (r.getRecordId().equalsIgnoreCase(recordId)) {
                target = r;
                break;
            }
        }

        if (target == null) {
            JOptionPane.showMessageDialog(this,
                    "Record not found in memory.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // If record not returned, set book back to Available
        if (!target.isReturned()) {
            K2559356_Book b = service.findBook(target.getBookId());
            if (b != null && "Borrowed".equalsIgnoreCase(b.getState())) {
                b.setState("Available");
            }
        }

        // Remove record
        service.ds().borrowRecords.remove(target);

        // Refresh UI
        loadBorrowRecordsTable();
        clearReturnFields();   // optional
        JOptionPane.showMessageDialog(this,
                "Borrow record deleted successfully!",
                "Success", JOptionPane.INFORMATION_MESSAGE);

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}



    /**
     * Creates new form K2559356_frmBorrowReturn
     */
    public K2559356_frmBorrowReturn() {
        initComponents();
        txtDueDate.setEditable(false);
txtFineAmount.setEditable(false);

setReadOnlyFields();
wireBorrowReturnTextFieldVersion();
loadBorrowRecordsTable();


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
        btnBackToMenu = new javax.swing.JButton();
        pnlBorrow = new javax.swing.JPanel();
        lblTitle2 = new javax.swing.JLabel();
        lblBorrowUserId = new javax.swing.JLabel();
        lblBorrowBookId = new javax.swing.JLabel();
        lblBorrowDate = new javax.swing.JLabel();
        lblDueDate = new javax.swing.JLabel();
        txtBorrowDate = new javax.swing.JTextField();
        txtDueDate = new javax.swing.JTextField();
        btnBorrow = new javax.swing.JButton();
        txtBorrowUserId = new javax.swing.JTextField();
        txtBorrowBookId = new javax.swing.JTextField();
        btnBorrowClear = new javax.swing.JButton();
        pnlReturn = new javax.swing.JPanel();
        lblTitle4 = new javax.swing.JLabel();
        lblRecordId = new javax.swing.JLabel();
        lblReturnBookId = new javax.swing.JLabel();
        lblReturnDate = new javax.swing.JLabel();
        lblFineAmount = new javax.swing.JLabel();
        txtReturnDate = new javax.swing.JTextField();
        txtFineAmount = new javax.swing.JTextField();
        btnReturn = new javax.swing.JButton();
        txtRecordId = new javax.swing.JTextField();
        txtReturnBookId = new javax.swing.JTextField();
        lblOverdueDays = new javax.swing.JLabel();
        txtOverdueDays = new javax.swing.JTextField();
        lblReturnUserId = new javax.swing.JLabel();
        txtReturnUserId = new javax.swing.JTextField();
        btnReturnClear = new javax.swing.JButton();
        btnDeleteRecord = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBorrowRecords = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitle.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        lblTitle.setText("Borrow and Return");

        btnBackToMenu.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnBackToMenu.setText("Back To Menu");

        lblTitle2.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        lblTitle2.setText("Borrow Book");

        lblBorrowUserId.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblBorrowUserId.setText("User ID");

        lblBorrowBookId.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblBorrowBookId.setText("Book ID");

        lblBorrowDate.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblBorrowDate.setText("Borrow Date");

        lblDueDate.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblDueDate.setText("Due Date");

        btnBorrow.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnBorrow.setText("Borrow");

        txtBorrowUserId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBorrowUserIdActionPerformed(evt);
            }
        });

        btnBorrowClear.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnBorrowClear.setText("Clear");

        javax.swing.GroupLayout pnlBorrowLayout = new javax.swing.GroupLayout(pnlBorrow);
        pnlBorrow.setLayout(pnlBorrowLayout);
        pnlBorrowLayout.setHorizontalGroup(
            pnlBorrowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBorrowLayout.createSequentialGroup()
                .addGroup(pnlBorrowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlBorrowLayout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addGroup(pnlBorrowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblBorrowBookId)
                            .addComponent(lblBorrowUserId)
                            .addComponent(lblDueDate)
                            .addComponent(lblBorrowDate))
                        .addGap(83, 83, 83)
                        .addGroup(pnlBorrowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtBorrowDate)
                            .addComponent(txtDueDate)
                            .addComponent(txtBorrowUserId)
                            .addComponent(txtBorrowBookId, javax.swing.GroupLayout.DEFAULT_SIZE, 132, Short.MAX_VALUE)))
                    .addGroup(pnlBorrowLayout.createSequentialGroup()
                        .addGap(86, 86, 86)
                        .addComponent(btnBorrow)
                        .addGap(83, 83, 83)
                        .addComponent(btnBorrowClear))
                    .addGroup(pnlBorrowLayout.createSequentialGroup()
                        .addGap(96, 96, 96)
                        .addComponent(lblTitle2)))
                .addContainerGap(74, Short.MAX_VALUE))
        );
        pnlBorrowLayout.setVerticalGroup(
            pnlBorrowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBorrowLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitle2)
                .addGap(30, 30, 30)
                .addGroup(pnlBorrowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBorrowUserId)
                    .addComponent(txtBorrowUserId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(pnlBorrowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBorrowBookId)
                    .addComponent(txtBorrowBookId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(pnlBorrowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBorrowDate)
                    .addComponent(txtBorrowDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(pnlBorrowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDueDate)
                    .addComponent(txtDueDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(41, 41, 41)
                .addGroup(pnlBorrowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBorrow)
                    .addComponent(btnBorrowClear))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lblTitle4.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        lblTitle4.setText("Return Book");

        lblRecordId.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblRecordId.setText("Record ID");

        lblReturnBookId.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblReturnBookId.setText("Book ID");

        lblReturnDate.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblReturnDate.setText("Return Date");

        lblFineAmount.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblFineAmount.setText("Fine Amount");

        btnReturn.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnReturn.setText("Return");

        txtReturnBookId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtReturnBookIdActionPerformed(evt);
            }
        });

        lblOverdueDays.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblOverdueDays.setText("Overdue Days");

        lblReturnUserId.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblReturnUserId.setText("User ID");

        btnReturnClear.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnReturnClear.setText("Clear");

        btnDeleteRecord.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnDeleteRecord.setText("Delete");

        javax.swing.GroupLayout pnlReturnLayout = new javax.swing.GroupLayout(pnlReturn);
        pnlReturn.setLayout(pnlReturnLayout);
        pnlReturnLayout.setHorizontalGroup(
            pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlReturnLayout.createSequentialGroup()
                .addGap(97, 97, 97)
                .addGroup(pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblReturnBookId)
                        .addComponent(lblReturnDate)
                        .addComponent(lblRecordId, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblOverdueDays)
                        .addComponent(lblReturnUserId))
                    .addGroup(pnlReturnLayout.createSequentialGroup()
                        .addComponent(lblFineAmount)
                        .addGap(4, 4, 4)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txtReturnDate)
                        .addComponent(txtFineAmount)
                        .addGroup(pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtReturnBookId, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 143, Short.MAX_VALUE)
                            .addComponent(txtRecordId, javax.swing.GroupLayout.Alignment.LEADING))
                        .addComponent(txtOverdueDays, javax.swing.GroupLayout.DEFAULT_SIZE, 152, Short.MAX_VALUE))
                    .addComponent(txtReturnUserId, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
            .addGroup(pnlReturnLayout.createSequentialGroup()
                .addGap(106, 106, 106)
                .addGroup(pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblTitle4)
                    .addComponent(btnReturn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 86, Short.MAX_VALUE)
                .addGroup(pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlReturnLayout.createSequentialGroup()
                        .addComponent(btnReturnClear)
                        .addGap(74, 74, 74))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlReturnLayout.createSequentialGroup()
                        .addComponent(btnDeleteRecord)
                        .addGap(29, 29, 29))))
        );
        pnlReturnLayout.setVerticalGroup(
            pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlReturnLayout.createSequentialGroup()
                .addGroup(pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlReturnLayout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(btnDeleteRecord)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtReturnUserId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtReturnBookId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlReturnLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(lblTitle4)
                        .addGap(18, 18, 18)
                        .addGroup(pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblRecordId)
                            .addComponent(txtRecordId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(lblReturnUserId)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                        .addComponent(lblReturnBookId)))
                .addGap(18, 18, 18)
                .addGroup(pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblReturnDate)
                    .addComponent(txtReturnDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOverdueDays)
                    .addComponent(txtOverdueDays, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFineAmount)
                    .addComponent(txtFineAmount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnReturn)
                    .addComponent(btnReturnClear))
                .addGap(29, 29, 29))
        );

        tblBorrowRecords.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Record Id", "User ID", "Book ID", "Borrow Date", "Due date", "Return Date", "Overdue days", "Fine"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblBorrowRecords);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pnlBorrow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pnlReturn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(115, 115, 115)
                        .addComponent(btnBackToMenu)
                        .addGap(118, 118, 118))))
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBackToMenu)
                    .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(pnlBorrow, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlReturn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtBorrowUserIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBorrowUserIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBorrowUserIdActionPerformed

    private void txtReturnBookIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtReturnBookIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtReturnBookIdActionPerformed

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
            java.util.logging.Logger.getLogger(K2559356_frmBorrowReturn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(K2559356_frmBorrowReturn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(K2559356_frmBorrowReturn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(K2559356_frmBorrowReturn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new K2559356_frmBorrowReturn().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LblDueDate1;
    private javax.swing.JButton btnBackToMenu;
    private javax.swing.JButton btnBorrow;
    private javax.swing.JButton btnBorrow1;
    private javax.swing.JButton btnBorrowClear;
    private javax.swing.JButton btnDeleteRecord;
    private javax.swing.JButton btnReturn;
    private javax.swing.JButton btnReturnClear;
    private javax.swing.JComboBox cmbBorrowBook1;
    private javax.swing.JComboBox cmbBorrowUser1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblBorrowBook1;
    private javax.swing.JLabel lblBorrowBookId;
    private javax.swing.JLabel lblBorrowDate;
    private javax.swing.JLabel lblBorrowDate1;
    private javax.swing.JLabel lblBorrowUser1;
    private javax.swing.JLabel lblBorrowUserId;
    private javax.swing.JLabel lblDueDate;
    private javax.swing.JLabel lblFineAmount;
    private javax.swing.JLabel lblOverdueDays;
    private javax.swing.JLabel lblRecordId;
    private javax.swing.JLabel lblReturnBookId;
    private javax.swing.JLabel lblReturnDate;
    private javax.swing.JLabel lblReturnUserId;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTitle2;
    private javax.swing.JLabel lblTitle3;
    private javax.swing.JLabel lblTitle4;
    private javax.swing.JPanel pnlBorrow;
    private javax.swing.JPanel pnlBorrow1;
    private javax.swing.JPanel pnlReturn;
    private javax.swing.JTable tblBorrowRecords;
    private javax.swing.JTextField txtBorrowBookId;
    private javax.swing.JTextField txtBorrowDate;
    private javax.swing.JTextField txtBorrowUserId;
    private javax.swing.JTextField txtDueDate;
    private javax.swing.JTextField txtFineAmount;
    private javax.swing.JTextField txtFineAmount1;
    private javax.swing.JTextField txtOverdueDays;
    private javax.swing.JTextField txtRecordId;
    private javax.swing.JTextField txtReturnBookId;
    private javax.swing.JTextField txtReturnDate;
    private javax.swing.JTextField txtReturnDate1;
    private javax.swing.JTextField txtReturnUserId;
    // End of variables declaration//GEN-END:variables
}
