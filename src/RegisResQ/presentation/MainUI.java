/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package RegisResQ.presentation;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import RegisResQ.application.*;
import RegisResQ.persistence.*;
import javax.swing.JOptionPane;
import java.util.*;


/**
 *
 * @author 1973p
 */
public class MainUI extends javax.swing.JFrame {
    // Private variables which the main UI will take advantage of
    private List<Animal> animals = null;
    private AnimalTableModel model = new AnimalTableModel();
    private int selectedRow = -1;
    private AnimalDao database = new AnimalDao();
    
    /**
     * Creates new form MainUI
     */
    public MainUI() {
        initComponents();
        
        // Initializes all the data the UI will need to display
        animals = database.getAll();
        model.setAnimals(animals);
        animalsTbl.setModel(model);
        model.fireTableDataChanged();
        
        // Allows what can and can't be all highlighted in the UI
        animalsTbl.setColumnSelectionAllowed(false);
        animalsTbl.setRowSelectionAllowed(true);
        
        //Display and editing for all variables in MainUI
        animalsTbl.setAutoCreateRowSorter(true);
        animalsTbl.getColumnModel().getColumn(0).setPreferredWidth(1);
        animalsTbl.getColumnModel().getColumn(1).setPreferredWidth(1);
        animalsTbl.getColumnModel().getColumn(2).setPreferredWidth(1);
        animalsTbl.getColumnModel().getColumn(3).setPreferredWidth(1);
        animalsTbl.getColumnModel().getColumn(4).setPreferredWidth(1);
        nameLbl.setDisplayedMnemonic('n');
        nameLbl.setLabelFor(NameTxtFld);
        breedLbl.setDisplayedMnemonic('b');
        breedLbl.setLabelFor(BreedTxtFld);
        dateLbl.setDisplayedMnemonic('a');
        dateLbl.setLabelFor(MonthTxtFld);
        typeLbl.setDisplayedMnemonic('t');
        typeLbl.setLabelFor(typeCombo);
        sterilizedLbl.setDisplayedMnemonic('n');
        sterilizedLbl.setLabelFor(sterilizedCombo);
        addBttn.setMnemonic('a');
        modifyBttn.setMnemonic('m');
        deleteBttn.setMnemonic('d');
        exitBttn.setMnemonic('e');
        fileBttn.setMnemonic('f');
        clearBttn.setMnemonic('c');
        exitMenuItem.setMnemonic('e');
        
        // Focus Listener for the month text field in date
        MonthTxtFld.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (MonthTxtFld.getText().equals("MM"))
                    MonthTxtFld.selectAll();
            }
            @Override
            public void focusLost(FocusEvent arg0) {
                //Do nothing
            }
        });
        
        // Focus Listener for the day text field in date
        DayTxtFld.addFocusListener(new FocusListener() { 
           @Override
           public void focusGained(FocusEvent e) {
               if (DayTxtFld.getText().equals("DD"))
                   DayTxtFld.selectAll();
           }
           @Override
           public void focusLost(FocusEvent arg0) {
               //Do nothing
           }
        });
        
        // Focus Listener for the year text field in date
        YearTxtFld.addFocusListener(new FocusListener() { 
            @Override
            public void focusGained(FocusEvent e) {
                if (YearTxtFld.getText().equals("YYYY"))
                    YearTxtFld.selectAll();
            }
            @Override
            public void focusLost(FocusEvent arg0) {
                //Do nothing
            }
        });
        
        // Mouse Listener that brings up animal information based on what animal
        // was selected
        animalsTbl.addMouseListener(new java.awt.event.MouseAdapter() {
           @Override
           public void mouseClicked(java.awt.event.MouseEvent evt) {
               String date;
               String month, day, year;
               int row = animalsTbl.rowAtPoint(evt.getPoint());
               if (row >= 0) {
                   selectedRow = row;
                   BreedTxtFld.setText(model.getValueAt(row, 1).toString());
                   NameTxtFld.setText(model.getValueAt(row, 2).toString());
                   date = model.getValueAt(row, 4).toString();
                   YearTxtFld.setText(date.split("-")[0]);
                   MonthTxtFld.setText(date.split("-")[1]);
                   DayTxtFld.setText(date.split("-")[2]);
                   
                   // Adjusts the type combo box based on animal info
                   if (animals.get(row).getSpecies().equals("Dog"))
                       typeCombo.setSelectedItem("Dog");
                   else
                       typeCombo.setSelectedItem("Cat");
                   
                   // Adjusts the sterilized combo box based on animal info
                   if (animals.get(row).getSterilized() == false)
                       sterilizedCombo.setSelectedItem("No");
                   else
                       sterilizedCombo.setSelectedItem("Yes");
               }
           }
        });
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
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        animalTbl = new javax.swing.JScrollPane();
        animalsTbl = new javax.swing.JTable();
        nameLbl = new javax.swing.JLabel();
        NameTxtFld = new javax.swing.JTextField();
        breedLbl = new javax.swing.JLabel();
        BreedTxtFld = new javax.swing.JTextField();
        dateLbl = new javax.swing.JLabel();
        MonthTxtFld = new javax.swing.JTextField();
        DayTxtFld = new javax.swing.JTextField();
        YearTxtFld = new javax.swing.JTextField();
        typeLbl = new javax.swing.JLabel();
        typeCombo = new javax.swing.JComboBox<>();
        sterilizedLbl = new javax.swing.JLabel();
        sterilizedCombo = new javax.swing.JComboBox<>();
        addBttn = new javax.swing.JButton();
        modifyBttn = new javax.swing.JButton();
        deleteBttn = new javax.swing.JButton();
        exitBttn = new javax.swing.JButton();
        clearBttn = new javax.swing.JButton();
        fileMenu = new javax.swing.JMenuBar();
        fileBttn = new javax.swing.JMenu();
        exitMenuItem = new javax.swing.JMenuItem();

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

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(jTable2);

        jMenuItem1.setText("jMenuItem1");

        jMenuItem2.setText("jMenuItem2");

        jMenu2.setText("jMenu2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        animalsTbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Type", "Breed", "Name", "Sterilized", "Arrived"
            }
        ));
        animalTbl.setViewportView(animalsTbl);

        nameLbl.setText("Name");

        breedLbl.setText("Breed");

        dateLbl.setText("Arrival Date");

        MonthTxtFld.setText("MM");

        DayTxtFld.setText("DD");

        YearTxtFld.setText("YYYY");

        typeLbl.setText("Type of Animal");

        typeCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Dog", "Cat" }));

        sterilizedLbl.setText("Neutered");

        sterilizedCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Yes", "No" }));

        addBttn.setText("Add");
        addBttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addBttnActionPerformed(evt);
            }
        });

        modifyBttn.setText("Modify");
        modifyBttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                modifyBttnActionPerformed(evt);
            }
        });

        deleteBttn.setText("Delete");
        deleteBttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteBttnActionPerformed(evt);
            }
        });

        exitBttn.setText("Exit");
        exitBttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitBttnActionPerformed(evt);
            }
        });

        clearBttn.setText("Clear");
        clearBttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearBttnActionPerformed(evt);
            }
        });

        fileBttn.setText("File");

        exitMenuItem.setText("Exit");
        exitMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitMenuItemActionPerformed(evt);
            }
        });
        fileBttn.add(exitMenuItem);

        fileMenu.add(fileBttn);

        setJMenuBar(fileMenu);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(animalTbl, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(nameLbl)
                                    .addComponent(breedLbl))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(BreedTxtFld)
                                    .addComponent(NameTxtFld)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(dateLbl)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(MonthTxtFld, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(DayTxtFld, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(YearTxtFld, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(typeLbl)
                                            .addComponent(sterilizedLbl))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(sterilizedCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(typeCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(addBttn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(modifyBttn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(deleteBttn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(clearBttn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(exitBttn)
                .addContainerGap(81, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(animalTbl, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nameLbl)
                    .addComponent(NameTxtFld, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(breedLbl)
                    .addComponent(BreedTxtFld, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dateLbl)
                    .addComponent(MonthTxtFld, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DayTxtFld, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(YearTxtFld, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(typeLbl)
                    .addComponent(typeCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(sterilizedLbl)
                    .addComponent(sterilizedCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addBttn)
                    .addComponent(modifyBttn)
                    .addComponent(deleteBttn)
                    .addComponent(exitBttn)
                    .addComponent(clearBttn)))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    /**
     * Performs an exit when the exit button is clicked
     * 
     * @param evt - the action event 
     */
    private void exitBttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitBttnActionPerformed
        System.exit(0);
    }//GEN-LAST:event_exitBttnActionPerformed
    
    /**
     * Deletes an entry when the delete button is clicked
     * 
     * @param evt - the action event 
     */
    private void deleteBttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBttnActionPerformed
        if (selectedRow < 0)
            return;
        
        int selectedOption;
        Animal a;
        a = animals.get(selectedRow);
        
        selectedOption = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this animal?", "Delete Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (selectedOption == JOptionPane.YES_OPTION) {
            animals.remove(selectedRow);
            model.fireTableDataChanged();
            database.delete(a);
            selectedRow = -1;
            NameTxtFld.setText("");
            BreedTxtFld.setText("");
            MonthTxtFld.setText("MM");
            DayTxtFld.setText("DD");
            YearTxtFld.setText("YYYY");
            typeCombo.setSelectedIndex(0);
            sterilizedCombo.setSelectedIndex(0);
        }
    }//GEN-LAST:event_deleteBttnActionPerformed
    
    /**
     * Adds an entry when the add button is clicked
     * 
     * @param evt - the action event 
     */
    private void addBttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBttnActionPerformed
        Animal a;
        String date;
        boolean sterilizedValue;
        
        date = YearTxtFld.getText() + "-" + MonthTxtFld.getText()
                + "-" + DayTxtFld.getText();
        
        sterilizedValue = (boolean)(sterilizedCombo.getSelectedItem().toString().equals("Yes"));
        
        if (typeCombo.getSelectedItem().toString().equals("Dog")) {
            a = new Dog(BreedTxtFld.getText(), NameTxtFld.getText(), sterilizedValue, date);
        }
        else {
            a = new Cat(BreedTxtFld.getText(), NameTxtFld.getText(), sterilizedValue, date);
        }
        if (!a.validate()) {
            JOptionPane.showMessageDialog(null, "Error: Invalid Fields");
            return;
        }
        if (!database.add(a)) {
            JOptionPane.showMessageDialog(null, "Error: Invalid Fields");
            return;
        }
        
        animals.add(a);
        selectedRow = -1;
        model.setAnimals(animals);
        model.fireTableDataChanged();
        NameTxtFld.setText("");
        BreedTxtFld.setText("");
        MonthTxtFld.setText("MM");
        DayTxtFld.setText("DD");
        YearTxtFld.setText("YYYY");
        typeCombo.setSelectedIndex(0);
        sterilizedCombo.setSelectedIndex(0);
    }//GEN-LAST:event_addBttnActionPerformed
    
    /**
     * Modifies an entry when the modify button is clicked
     * 
     * @param evt - the action event 
     */
    private void modifyBttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_modifyBttnActionPerformed
        if (selectedRow < 0)
            return;
        
        Animal a;
        String date;
        boolean sterilizedValue;
        
        a = animals.get(selectedRow);
        a.setBreed(BreedTxtFld.getText());
        a.setName(NameTxtFld.getText());
        
        date = YearTxtFld.getText() + "-" + MonthTxtFld.getText()
                + "-" + DayTxtFld.getText();
        
        sterilizedValue = (boolean)(sterilizedCombo.getSelectedItem().toString().equals("Yes"));
        
        a.setDateArrived(date);
        a.setSterilized(sterilizedValue);
        
        if (!a.validate()) {
            JOptionPane.showMessageDialog(null, "Error: Invalid Fields");
            return;
        }
        if (!database.update(a)) {
            JOptionPane.showMessageDialog(null, "Error: Invalid Fields");
            return;
        }
        
        selectedRow = -1;
        model.fireTableDataChanged();
        NameTxtFld.setText("");
        BreedTxtFld.setText("");
        MonthTxtFld.setText("MM");
        DayTxtFld.setText("DD");
        YearTxtFld.setText("YYYY");
        typeCombo.setSelectedIndex(0);
        sterilizedCombo.setSelectedIndex(0);
    }//GEN-LAST:event_modifyBttnActionPerformed
    
    /**
     * Performs a system exit when the exit menu button is clicked
     * 
     * @param evt - the action event
     */
    private void exitMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitMenuItemActionPerformed
        System.exit(0);
    }//GEN-LAST:event_exitMenuItemActionPerformed

    /**
     * Returns all text fields and combos to their default when the clear button
     * is clicked
     * 
     * @param evt - the action event
     */
    private void clearBttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearBttnActionPerformed
       NameTxtFld.setText("");
       BreedTxtFld.setText("");
       MonthTxtFld.setText("MM");
       DayTxtFld.setText("DD");
       YearTxtFld.setText("YYYY");
       typeCombo.setSelectedIndex(0);
       sterilizedCombo.setSelectedIndex(0); 
    }//GEN-LAST:event_clearBttnActionPerformed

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
            java.util.logging.Logger.getLogger(MainUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainUI().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField BreedTxtFld;
    private javax.swing.JTextField DayTxtFld;
    private javax.swing.JTextField MonthTxtFld;
    private javax.swing.JTextField NameTxtFld;
    private javax.swing.JTextField YearTxtFld;
    private javax.swing.JButton addBttn;
    private javax.swing.JScrollPane animalTbl;
    private javax.swing.JTable animalsTbl;
    private javax.swing.JLabel breedLbl;
    private javax.swing.JButton clearBttn;
    private javax.swing.JLabel dateLbl;
    private javax.swing.JButton deleteBttn;
    private javax.swing.JButton exitBttn;
    private javax.swing.JMenuItem exitMenuItem;
    private javax.swing.JMenu fileBttn;
    private javax.swing.JMenuBar fileMenu;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JButton modifyBttn;
    private javax.swing.JLabel nameLbl;
    private javax.swing.JComboBox<String> sterilizedCombo;
    private javax.swing.JLabel sterilizedLbl;
    private javax.swing.JComboBox<String> typeCombo;
    private javax.swing.JLabel typeLbl;
    // End of variables declaration//GEN-END:variables
}
