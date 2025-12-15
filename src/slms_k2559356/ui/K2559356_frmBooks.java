/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package slms_k2559356.ui;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import slms_k2559356.model.K2559356_Book;
import slms_k2559356.service.K2559356_LibraryService;


/**
 *
 * @author User
 */
public class K2559356_frmBooks extends javax.swing.JFrame {

    private final K2559356_LibraryService service = new K2559356_LibraryService();

    private void loadBooksTable() {
    DefaultTableModel m = (DefaultTableModel) tblBooks.getModel();
    m.setRowCount(0);
    for (K2559356_Book b : service.ds().books) {
        m.addRow(new Object[]{b.getBookId(), b.getTitle(), b.getAuthor(), b.getCategory(),
                b.getIsbn(), b.getState(), b.getFeatures()});
    }
}

private void clearBookFields() {
    txtBookID.setText("");
    txtBookTitle.setText("");
    txtBookAuthor.setText("");
    txtBookISBN.setText("");
    cmbBookCategory.setSelectedIndex(0);
    cmbBookState.setSelectedIndex(0);
    chkFeatured.setSelected(false);
    chkRecommended.setSelected(false);
    chkSpecialEdition.setSelected(false);
    txtBookID.requestFocus();
}

private String featuresText() {
    return service.buildFeatures(chkFeatured.isSelected(), chkRecommended.isSelected(), chkSpecialEdition.isSelected());
}

private void fillFieldsFromSelectedRow() {
    int row = tblBooks.getSelectedRow();
    if (row < 0) return;

    txtBookID.setText(String.valueOf(tblBooks.getValueAt(row, 0)));
    txtBookTitle.setText(String.valueOf(tblBooks.getValueAt(row, 1)));
    txtBookAuthor.setText(String.valueOf(tblBooks.getValueAt(row, 2)));
    cmbBookCategory.setSelectedItem(String.valueOf(tblBooks.getValueAt(row, 3)));
    txtBookISBN.setText(String.valueOf(tblBooks.getValueAt(row, 4)));
    cmbBookState.setSelectedItem(String.valueOf(tblBooks.getValueAt(row, 5)));

    String f = String.valueOf(tblBooks.getValueAt(row, 6));
    chkFeatured.setSelected(f.contains("Featured"));
    chkRecommended.setSelected(f.contains("Recommended"));
    chkSpecialEdition.setSelected(f.contains("Special"));
}

private void wireBooks() {
    btnBackToMenu.addActionListener(e -> dispose());

    tblBooks.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) fillFieldsFromSelectedRow();
    });

    btnBookAdd.addActionListener(e -> {
        try {
            String id = txtBookID.getText().trim();
            String title = txtBookTitle.getText().trim();
            String author = txtBookAuthor.getText().trim();
            String category = String.valueOf(cmbBookCategory.getSelectedItem());
            String isbn = txtBookISBN.getText().trim();
            String state = String.valueOf(cmbBookState.getSelectedItem());
            String features = featuresText();

            if (id.isEmpty() || title.isEmpty())
                throw new IllegalArgumentException("Book ID and Book Title are required.");

            service.addBook (new K2559356_Book(id, title, author, category, isbn, state, features));
            loadBooksTable();
            clearBookFields();
            JOptionPane.showMessageDialog(this, "Book added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    btnBookUpdate.addActionListener(e -> {
        try {
            String id = txtBookID.getText().trim();
            if (id.isEmpty()) throw new IllegalArgumentException("Select a book (or enter Book ID) to update.");

            String title = txtBookTitle.getText().trim();
            String author = txtBookAuthor.getText().trim();
            String category = String.valueOf(cmbBookCategory.getSelectedItem());
            String isbn = txtBookISBN.getText().trim();
            String state = String.valueOf(cmbBookState.getSelectedItem());
            String features = featuresText();

            service.updateBook(new K2559356_Book(id, title, author, category, isbn, state, features));
            loadBooksTable();
            JOptionPane.showMessageDialog(this, "Book updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    btnBookRemove.addActionListener(e -> {
        try {
            int row = tblBooks.getSelectedRow();
            String bookId = (row >= 0) ? String.valueOf(tblBooks.getValueAt(row, 0)) : txtBookID.getText().trim();
            if (bookId.isEmpty()) throw new IllegalArgumentException("Select a book from the table to remove.");

            int confirm = JOptionPane.showConfirmDialog(
                    this, "Remove book: " + bookId + " ?", "Confirm Remove", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                service.removeBook(bookId);
                loadBooksTable();
                clearBookFields();
                JOptionPane.showMessageDialog(this, "Book removed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    btnBookClear.addActionListener(e -> {
        clearBookFields();
        JOptionPane.showMessageDialog(this, "Fields cleared.", "Info", JOptionPane.INFORMATION_MESSAGE);
    });
}


    /**
     * Creates new form K2559356_frmBooks
     */
    public K2559356_frmBooks() {
        initComponents(); 
        wireBooks();
        loadBooksTable();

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
        jPanel1 = new javax.swing.JPanel();
        lblPageTitle = new javax.swing.JLabel();
        btnBackToMenu = new javax.swing.JButton();
        pnlBookForm = new javax.swing.JPanel();
        lblBookID = new javax.swing.JLabel();
        lblBookTitle = new javax.swing.JLabel();
        txtBookID = new javax.swing.JTextField();
        txtBookTitle = new javax.swing.JTextField();
        lblBookAuthor = new javax.swing.JLabel();
        txtBookAuthor = new javax.swing.JTextField();
        lblBookCategory = new javax.swing.JLabel();
        cmbBookState = new javax.swing.JComboBox();
        lblBookISBN = new javax.swing.JLabel();
        txtBookISBN = new javax.swing.JTextField();
        lblBookState = new javax.swing.JLabel();
        cmbBookCategory = new javax.swing.JComboBox();
        lblTitle = new javax.swing.JLabel();
        pnlBookFeatures = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        chkFeatured = new javax.swing.JCheckBox();
        chkRecommended = new javax.swing.JCheckBox();
        chkSpecialEdition = new javax.swing.JCheckBox();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblBooks = new javax.swing.JTable();
        btnBookUpdate = new javax.swing.JButton();
        btnBookAdd = new javax.swing.JButton();
        btnBookRemove = new javax.swing.JButton();
        btnBookClear = new javax.swing.JButton();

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

        lblPageTitle.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        lblPageTitle.setText("Books Management");

        btnBackToMenu.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnBackToMenu.setText("Back to Menu");
        btnBackToMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackToMenuActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(234, 234, 234)
                .addComponent(lblPageTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 314, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(62, 62, 62)
                .addComponent(btnBackToMenu)
                .addContainerGap(355, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPageTitle)
                    .addComponent(btnBackToMenu)))
        );

        lblBookID.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblBookID.setText("Book ID");

        lblBookTitle.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblBookTitle.setText("Book Title");

        lblBookAuthor.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblBookAuthor.setText("Book Author");

        lblBookCategory.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblBookCategory.setText("Catergory");

        cmbBookState.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Available ", "Borrowed", "Reserverd" }));

        lblBookISBN.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblBookISBN.setText("ISBN");

        lblBookState.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblBookState.setText("Book State");

        cmbBookCategory.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "IT", "Science", "Maths", "History", "Novel", "Others" }));

        lblTitle.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        lblTitle.setText("Book Details");

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel1.setText("Book Features");

        chkFeatured.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        chkFeatured.setText("Feartured");

        chkRecommended.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        chkRecommended.setText("Recommened");

        chkSpecialEdition.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        chkSpecialEdition.setText("Special Edition");

        javax.swing.GroupLayout pnlBookFeaturesLayout = new javax.swing.GroupLayout(pnlBookFeatures);
        pnlBookFeatures.setLayout(pnlBookFeaturesLayout);
        pnlBookFeaturesLayout.setHorizontalGroup(
            pnlBookFeaturesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBookFeaturesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlBookFeaturesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlBookFeaturesLayout.createSequentialGroup()
                        .addComponent(chkFeatured)
                        .addGap(59, 59, 59)
                        .addComponent(chkRecommended)
                        .addGap(55, 55, 55)
                        .addComponent(chkSpecialEdition))
                    .addComponent(jLabel1))
                .addContainerGap(116, Short.MAX_VALUE))
        );
        pnlBookFeaturesLayout.setVerticalGroup(
            pnlBookFeaturesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBookFeaturesLayout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(pnlBookFeaturesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(chkFeatured)
                    .addComponent(chkRecommended)
                    .addComponent(chkSpecialEdition))
                .addGap(0, 15, Short.MAX_VALUE))
        );

        tblBooks.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        tblBooks.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Book ID", "Title", "Author", "Caterory", "ISBN", "State", "Features"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblBooks);

        btnBookUpdate.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnBookUpdate.setText("Update");

        btnBookAdd.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnBookAdd.setText("Add");
        btnBookAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBookAddActionPerformed(evt);
            }
        });

        btnBookRemove.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnBookRemove.setText("Remove");

        btnBookClear.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnBookClear.setText("Clear");

        javax.swing.GroupLayout pnlBookFormLayout = new javax.swing.GroupLayout(pnlBookForm);
        pnlBookForm.setLayout(pnlBookFormLayout);
        pnlBookFormLayout.setHorizontalGroup(
            pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBookFormLayout.createSequentialGroup()
                .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlBookFeatures, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 763, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlBookFormLayout.createSequentialGroup()
                        .addGap(166, 166, 166)
                        .addComponent(lblTitle)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBookFormLayout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(lblBookState)
                        .addComponent(lblBookTitle)
                        .addComponent(lblBookID)
                        .addGroup(pnlBookFormLayout.createSequentialGroup()
                            .addComponent(lblBookISBN)
                            .addGap(9, 9, 9)))
                    .addGroup(pnlBookFormLayout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblBookCategory)
                            .addComponent(lblBookAuthor))))
                .addGap(167, 167, 167)
                .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtBookAuthor, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(cmbBookState, 0, 130, Short.MAX_VALUE)
                        .addComponent(txtBookISBN)
                        .addComponent(txtBookTitle)
                        .addComponent(cmbBookCategory, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtBookID)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnBookAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBookClear, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBookUpdate)
                    .addComponent(btnBookRemove))
                .addGap(113, 113, 113))
        );
        pnlBookFormLayout.setVerticalGroup(
            pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBookFormLayout.createSequentialGroup()
                .addComponent(lblTitle)
                .addGap(21, 21, 21)
                .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBookID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBookID))
                .addGap(12, 12, 12)
                .addComponent(btnBookAdd)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBookTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBookTitle))
                .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlBookFormLayout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblBookAuthor)
                            .addComponent(txtBookAuthor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(28, 28, 28)
                        .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlBookFormLayout.createSequentialGroup()
                                .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(cmbBookCategory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblBookCategory))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(pnlBookFormLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                                .addComponent(btnBookRemove)
                                .addGap(30, 30, 30)))
                        .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlBookFormLayout.createSequentialGroup()
                                .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblBookISBN)
                                    .addComponent(btnBookClear))
                                .addGap(18, 18, 18))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBookFormLayout.createSequentialGroup()
                                .addComponent(txtBookISBN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(32, 32, 32)))
                        .addGroup(pnlBookFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbBookState, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblBookState))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 62, Short.MAX_VALUE)
                        .addComponent(pnlBookFeatures, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(pnlBookFormLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(btnBookUpdate)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addComponent(pnlBookForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlBookForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackToMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackToMenuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnBackToMenuActionPerformed

    private void btnBookAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBookAddActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnBookAddActionPerformed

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
            java.util.logging.Logger.getLogger(K2559356_frmBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(K2559356_frmBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(K2559356_frmBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(K2559356_frmBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new K2559356_frmBooks().setVisible(true);
            }
        });
    }
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBackToMenu;
    private javax.swing.JButton btnBookAdd;
    private javax.swing.JButton btnBookClear;
    private javax.swing.JButton btnBookRemove;
    private javax.swing.JButton btnBookUpdate;
    private javax.swing.JCheckBox chkFeatured;
    private javax.swing.JCheckBox chkRecommended;
    private javax.swing.JCheckBox chkSpecialEdition;
    private javax.swing.JComboBox cmbBookCategory;
    private javax.swing.JComboBox cmbBookState;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblBookAuthor;
    private javax.swing.JLabel lblBookCategory;
    private javax.swing.JLabel lblBookID;
    private javax.swing.JLabel lblBookISBN;
    private javax.swing.JLabel lblBookState;
    private javax.swing.JLabel lblBookTitle;
    private javax.swing.JLabel lblPageTitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlBookFeatures;
    private javax.swing.JPanel pnlBookForm;
    private javax.swing.JTable tblBooks;
    private javax.swing.JTextField txtBookAuthor;
    private javax.swing.JTextField txtBookID;
    private javax.swing.JTextField txtBookISBN;
    private javax.swing.JTextField txtBookTitle;
    // End of variables declaration//GEN-END:variables
}
