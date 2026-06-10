package com.mycompany.smartbillsplitter;

import java.util.ArrayList;
import javax.swing.*;


public class SmartBillSplitter extends javax.swing.JFrame {
    private ArrayList<JTextField> personFields = new ArrayList<>();
    private ArrayList<JButton> removeButtons = new ArrayList<>();
    private ArrayList<Order> orders = new ArrayList<>();
    private ArrayList<JCheckBox> personCheckBoxes = new ArrayList<>();
    private ArrayList<JTextField> orderNameFields = new ArrayList<>();
    private ArrayList<JTextField> orderAmountFields = new ArrayList<>();
    private ArrayList<JTextField> paymentFields = new ArrayList<>();
    
    private int peopleCount = 1;
    
    private class Order {

        String name;
        double amount;
        ArrayList<Integer> sharedPeople;

        public Order(String name,
                     double amount,
                     ArrayList<Integer> sharedPeople) {

            this.name = name;
            this.amount = amount;
            this.sharedPeople = sharedPeople;
        }
    }
    
    public SmartBillSplitter() {
        initComponents();
        
        jScrollPane2.setPreferredSize(
        new java.awt.Dimension(400, 120));

        jScrollPane3.setPreferredSize(
        new java.awt.Dimension(400, 220));
        
        pnlUnequal.setVisible(false);
        pack();
        
        ButtonGroup group = new ButtonGroup();
        group.add(rdEqualSplit);
        group.add(rdUnequalSplit);

        addPersonField();
        addPersonField();
    }

    private void addPersonField() {
    JPanel row = new JPanel(
            new java.awt.FlowLayout(
                    java.awt.FlowLayout.LEFT));

    JTextField txt = new JTextField(10);

    txt.getDocument().addDocumentListener(
            new javax.swing.event.DocumentListener() {

        public void insertUpdate(
                javax.swing.event.DocumentEvent e) {
            refreshOrderNames();
        }

        public void removeUpdate(
                javax.swing.event.DocumentEvent e) {
            refreshOrderNames();
        }

        public void changedUpdate(
                javax.swing.event.DocumentEvent e) {
            refreshOrderNames();
        }
    });

    JLabel lblPaid = new JLabel("Paid:");

    JTextField txtPaid = new JTextField(6);

    JButton btnX = new JButton("X");

    personFields.add(txt);
    paymentFields.add(txtPaid);
    removeButtons.add(btnX);

    row.add(txt);
    row.add(lblPaid);
    row.add(txtPaid);
    row.add(btnX);

    btnX.addActionListener(e -> {

        personFields.remove(txt);
        paymentFields.remove(txtPaid);
        removeButtons.remove(btnX);

        pnlPeopleList.remove(row);

        pnlPeopleList.revalidate();
        pnlPeopleList.repaint();
    });

    pnlPeopleList.add(row);

    pnlPeopleList.revalidate();
    pnlPeopleList.repaint();

    for (java.awt.Component comp :
            pnlOrdersList.getComponents()) {

        if (comp instanceof JPanel orderRow) {

            JPanel chkPanel = new JPanel(
                    new java.awt.FlowLayout(
                            java.awt.FlowLayout.LEFT));

            JCheckBox chk =
                    new JCheckBox(txt.getText());

            chkPanel.add(chk);

            orderRow.add(chkPanel);
        }
    }

    pnlOrdersList.revalidate();
    pnlOrdersList.repaint();

    txt.requestFocus();
    txt.selectAll();

    javax.swing.SwingUtilities.invokeLater(() -> {
        row.scrollRectToVisible(row.getBounds());
    });


}
   
    private void reloadOrderPeople() {

    refreshOrderNames();
}
    
    
    private void refreshOrderNames() {
        for (java.awt.Component comp :
            pnlOrdersList.getComponents()) {

        if (comp instanceof JPanel orderRow) {

            ArrayList<JCheckBox> selected =
                    new ArrayList<>();

            // Save current selections
            for (java.awt.Component c :
                    orderRow.getComponents()) {

                if (c instanceof JPanel panel) {

                    for (java.awt.Component inner :
                            panel.getComponents()) {

                        if (inner instanceof JCheckBox chk) {

                            if (chk.isSelected()) {
                                selected.add(chk);
                            }
                        }
                    }
                }
            }

            // Remove old checkbox panels
            java.awt.Component[] components =
                    orderRow.getComponents();

            for (java.awt.Component c : components) {

                if (c instanceof JPanel panel) {

                    for (java.awt.Component inner :
                            panel.getComponents()) {

                        if (inner instanceof JCheckBox) {

                            orderRow.remove(panel);
                            break;
                        }
                    }
                }
            }

            // Create new checkboxes
            for (JTextField person : personFields) {

                JPanel chkPanel = new JPanel(
                        new java.awt.FlowLayout(
                                java.awt.FlowLayout.LEFT));

                JCheckBox chk =
                        new JCheckBox(
                                person.getText());

                // Restore selections if possible
                for (JCheckBox oldChk : selected) {

                    if (oldChk.getText().equals(
                            person.getText())) {

                        chk.setSelected(
                                oldChk.isSelected());
                    }
                }

                chkPanel.add(chk);

                orderRow.add(chkPanel);
            }
        }
    }

    pnlOrdersList.revalidate();
    pnlOrdersList.repaint();
}
    private void addOrderField() {

    JPanel orderRow = new JPanel();
    orderRow.setLayout(new BoxLayout(orderRow, BoxLayout.Y_AXIS));
    orderRow.setAlignmentX(LEFT_ALIGNMENT);

    orderRow.setBorder(
    javax.swing.BorderFactory.createTitledBorder(
        "Order"));

    JTextField txtName = new JTextField(20);
    JTextField txtAmount = new JTextField(10);

    orderNameFields.add(txtName);
    orderAmountFields.add(txtAmount);

    JPanel topPanel = new JPanel(
            new java.awt.FlowLayout(
                    java.awt.FlowLayout.LEFT));

    JButton btnRemoveOrder = new JButton("X");

    topPanel.add(btnRemoveOrder);

    orderRow.add(topPanel);

    JPanel nameLabelPanel = new JPanel(
            new java.awt.FlowLayout(
                    java.awt.FlowLayout.LEFT));
    nameLabelPanel.add(new JLabel("Order Name"));
    orderRow.add(nameLabelPanel);

    JPanel namePanel = new JPanel(
            new java.awt.FlowLayout(
                    java.awt.FlowLayout.LEFT));
    namePanel.add(txtName);
    orderRow.add(namePanel);

    JPanel amountLabelPanel = new JPanel(
            new java.awt.FlowLayout(
                    java.awt.FlowLayout.LEFT));
    amountLabelPanel.add(new JLabel("Amount"));
    orderRow.add(amountLabelPanel);

    JPanel amountPanel = new JPanel(
            new java.awt.FlowLayout(
                    java.awt.FlowLayout.LEFT));
    amountPanel.add(txtAmount);
    orderRow.add(amountPanel);

    JPanel sharedLabelPanel = new JPanel(
            new java.awt.FlowLayout(
                    java.awt.FlowLayout.LEFT));
    sharedLabelPanel.add(new JLabel("Shared By"));
    orderRow.add(sharedLabelPanel);

    for (JTextField person : personFields) {

        JCheckBox chk =
                new JCheckBox(person.getText());

        JPanel chkPanel = new JPanel(
                new java.awt.FlowLayout(
                        java.awt.FlowLayout.LEFT));

        chkPanel.add(chk);

        orderRow.add(chkPanel);
}

    btnRemoveOrder.addActionListener(e -> {

        orderNameFields.remove(txtName);
        orderAmountFields.remove(txtAmount);

        pnlOrdersList.remove(orderRow);

        renumberOrders();

        pnlOrdersList.revalidate();
        pnlOrdersList.repaint();
    });

    pnlOrdersList.add(orderRow);
    renumberOrders();
    pnlOrdersList.revalidate();
    pnlOrdersList.repaint();


}
    
    private void renumberOrders() {

    int number = 1;

    for (java.awt.Component comp :
            pnlOrdersList.getComponents()) {

        if (comp instanceof JPanel orderRow) {

            javax.swing.border.TitledBorder border =
                    (javax.swing.border.TitledBorder)
                            orderRow.getBorder();

            border.setTitle(
                    "Order " + number);

            number++;
        }
    }

    pnlOrdersList.revalidate();
    pnlOrdersList.repaint();
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlInfo = new javax.swing.JPanel();
        lblServices = new javax.swing.JLabel();
        txtBillAmount = new javax.swing.JTextField();
        lblBillAmount = new javax.swing.JLabel();
        txtServices = new javax.swing.JTextField();
        lblTax = new javax.swing.JLabel();
        txtTax = new javax.swing.JTextField();
        lblSplitType = new javax.swing.JLabel();
        rdEqualSplit = new javax.swing.JRadioButton();
        pnlEqualSplit = new javax.swing.JPanel();
        lblNumofPep = new javax.swing.JLabel();
        btnMinus = new javax.swing.JButton();
        lblPersonNum = new javax.swing.JLabel();
        btnPlus = new javax.swing.JButton();
        rdUnequalSplit = new javax.swing.JRadioButton();
        btnCalculate = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtResult = new javax.swing.JTextArea();
        pnlUnequal = new javax.swing.JPanel();
        pnlPeople = new javax.swing.JPanel();
        btnSavePeople = new javax.swing.JButton();
        btnAdd1 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        pnlPeopleList = new javax.swing.JPanel();
        pnlOrderDetails = new javax.swing.JPanel();
        btnAddOrder = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        pnlOrdersList = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Smart Bill Splitter");
        setResizable(false);

        pnlInfo.setBorder(javax.swing.BorderFactory.createTitledBorder("Info"));

        lblServices.setText("Services");

        txtBillAmount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBillAmountActionPerformed(evt);
            }
        });

        lblBillAmount.setText("Bill Amount");

        lblTax.setText("Tax");

        javax.swing.GroupLayout pnlInfoLayout = new javax.swing.GroupLayout(pnlInfo);
        pnlInfo.setLayout(pnlInfoLayout);
        pnlInfoLayout.setHorizontalGroup(
            pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoLayout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblServices)
                    .addComponent(txtServices, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 80, Short.MAX_VALUE)
                .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtTax, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTax, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInfoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblBillAmount)
                    .addComponent(txtBillAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(143, 143, 143))
        );
        pnlInfoLayout.setVerticalGroup(
            pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblBillAmount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtBillAmount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTax)
                    .addComponent(lblServices))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtServices, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTax, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        lblSplitType.setText("Split Type:");

        rdEqualSplit.setSelected(true);
        rdEqualSplit.setText("Equal Split");
        rdEqualSplit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdEqualSplitActionPerformed(evt);
            }
        });

        pnlEqualSplit.setBorder(javax.swing.BorderFactory.createTitledBorder("Number of People"));

        btnMinus.setText("-");
        btnMinus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMinusActionPerformed(evt);
            }
        });

        lblPersonNum.setText("1 Person");

        btnPlus.setText("+");
        btnPlus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPlusActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlEqualSplitLayout = new javax.swing.GroupLayout(pnlEqualSplit);
        pnlEqualSplit.setLayout(pnlEqualSplitLayout);
        pnlEqualSplitLayout.setHorizontalGroup(
            pnlEqualSplitLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEqualSplitLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNumofPep)
                .addGap(44, 44, 44)
                .addComponent(btnMinus)
                .addGap(18, 18, 18)
                .addComponent(lblPersonNum)
                .addGap(18, 18, 18)
                .addComponent(btnPlus)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlEqualSplitLayout.setVerticalGroup(
            pnlEqualSplitLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEqualSplitLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlEqualSplitLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNumofPep)
                    .addComponent(btnMinus)
                    .addComponent(lblPersonNum)
                    .addComponent(btnPlus))
                .addContainerGap())
        );

        rdUnequalSplit.setText("Unequal Split");
        rdUnequalSplit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdUnequalSplitActionPerformed(evt);
            }
        });

        btnCalculate.setBackground(new java.awt.Color(153, 255, 255));
        btnCalculate.setText("Calculate");
        btnCalculate.setBorder(null);
        btnCalculate.setBorderPainted(false);
        btnCalculate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalculateActionPerformed(evt);
            }
        });

        txtResult.setEditable(false);
        txtResult.setColumns(20);
        txtResult.setRows(5);
        jScrollPane1.setViewportView(txtResult);

        pnlPeople.setBorder(javax.swing.BorderFactory.createTitledBorder("People"));

        btnSavePeople.setText("Save");
        btnSavePeople.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSavePeopleActionPerformed(evt);
            }
        });

        btnAdd1.setText("Add");
        btnAdd1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdd1ActionPerformed(evt);
            }
        });

        pnlPeopleList.setLayout(new javax.swing.BoxLayout(pnlPeopleList, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane2.setViewportView(pnlPeopleList);

        javax.swing.GroupLayout pnlPeopleLayout = new javax.swing.GroupLayout(pnlPeople);
        pnlPeople.setLayout(pnlPeopleLayout);
        pnlPeopleLayout.setHorizontalGroup(
            pnlPeopleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPeopleLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnSavePeople)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnAdd1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane2)
        );
        pnlPeopleLayout.setVerticalGroup(
            pnlPeopleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPeopleLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlPeopleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSavePeople)
                    .addComponent(btnAdd1)))
        );

        pnlOrderDetails.setBorder(javax.swing.BorderFactory.createTitledBorder("Order Details"));

        btnAddOrder.setText("Add Order");
        btnAddOrder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddOrderActionPerformed(evt);
            }
        });

        pnlOrdersList.setLayout(new javax.swing.BoxLayout(pnlOrdersList, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane3.setViewportView(pnlOrdersList);

        javax.swing.GroupLayout pnlOrderDetailsLayout = new javax.swing.GroupLayout(pnlOrderDetails);
        pnlOrderDetails.setLayout(pnlOrderDetailsLayout);
        pnlOrderDetailsLayout.setHorizontalGroup(
            pnlOrderDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlOrderDetailsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnAddOrder)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        pnlOrderDetailsLayout.setVerticalGroup(
            pnlOrderDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlOrderDetailsLayout.createSequentialGroup()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 237, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnAddOrder))
        );

        javax.swing.GroupLayout pnlUnequalLayout = new javax.swing.GroupLayout(pnlUnequal);
        pnlUnequal.setLayout(pnlUnequalLayout);
        pnlUnequalLayout.setHorizontalGroup(
            pnlUnequalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUnequalLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlUnequalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlPeople, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlOrderDetails, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlUnequalLayout.setVerticalGroup(
            pnlUnequalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUnequalLayout.createSequentialGroup()
                .addComponent(pnlPeople, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlOrderDetails, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlInfo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlEqualSplit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlUnequal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSplitType)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(rdEqualSplit)
                                    .addComponent(rdUnequalSplit))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnCalculate, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(143, 143, 143))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblSplitType)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rdEqualSplit)
                .addGap(1, 1, 1)
                .addComponent(pnlInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlEqualSplit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rdUnequalSplit)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlUnequal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCalculate, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtBillAmountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBillAmountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBillAmountActionPerformed

    private void rdEqualSplitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdEqualSplitActionPerformed
        pnlInfo.setVisible(true);
        pnlEqualSplit.setVisible(true);
        pnlUnequal.setVisible(false);
        
        pack();
    }//GEN-LAST:event_rdEqualSplitActionPerformed

    private void btnPlusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlusActionPerformed
        peopleCount++;
        lblPersonNum.setText(peopleCount + " Person");
    }//GEN-LAST:event_btnPlusActionPerformed

    private void btnMinusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMinusActionPerformed
        if (peopleCount > 1) {
        peopleCount--;
        lblPersonNum.setText(peopleCount + " Person");
        }
    }//GEN-LAST:event_btnMinusActionPerformed

    private void btnCalculateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalculateActionPerformed
        try {

        if (rdUnequalSplit.isSelected()) {

            for (int i = 0; i < personFields.size(); i++) {

                if (personFields.get(i)
                        .getText()
                        .trim()
                        .isEmpty()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Please enter a name for Person "
                            + (i + 1));

                    return;
                }
            }
        }

        if (rdEqualSplit.isSelected()) {

            if (txtBillAmount.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter Bill Amount");

                return;
            }

            double bill =
                    Double.parseDouble(
                            txtBillAmount.getText());

            double service =
                    txtServices.getText().isEmpty()
                    ? 0
                    : Double.parseDouble(
                            txtServices.getText());

            double tax =
                    txtTax.getText().isEmpty()
                    ? 0
                    : Double.parseDouble(
                            txtTax.getText());

            double total =
                    bill + service + tax;

            double perPerson =
                    total / peopleCount;

            txtResult.setText(
                    String.format(
                            "Each Person Pays: %.2f JD",
                            perPerson));
        }

        else if (rdUnequalSplit.isSelected()) {

            for (java.awt.Component comp :
                    pnlOrdersList.getComponents()) {

                JPanel orderRow = (JPanel) comp;

                JTextField orderName = null;
                JTextField orderAmount = null;

                for (java.awt.Component c :
                        orderRow.getComponents()) {

                    if (c instanceof JPanel panel) {

                        for (java.awt.Component inner :
                                panel.getComponents()) {

                            if (inner instanceof JTextField tf) {

                                if (orderName == null)
                                    orderName = tf;
                                else
                                    orderAmount = tf;
                            }
                        }
                    }
                }

                if (orderName == null ||
                    orderName.getText().trim().isEmpty()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Please enter all Order Names");

                    return;
                }

                if (orderAmount == null ||
                    orderAmount.getText().trim().isEmpty()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Please enter all Order Amounts");

                    return;
                }

                double amount =
                        Double.parseDouble(
                                orderAmount.getText());

                if (amount <= 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Order Amount must be greater than 0");

                    return;
                }
            }
            double[] totals =
            new double[personFields.size()];

            for (java.awt.Component comp :
            pnlOrdersList.getComponents()) {


            JPanel orderRow = (JPanel) comp;

            JTextField orderAmount = null;

            ArrayList<JCheckBox> selected =
                    new ArrayList<>();

            for (java.awt.Component c :
                    orderRow.getComponents()) {

                if (c instanceof JPanel panel) {

                    for (java.awt.Component inner :
                            panel.getComponents()) {

                        if (inner instanceof JTextField tf) {

                            orderAmount = tf;
                        }

                        if (inner instanceof JCheckBox chk) {

                            if (chk.isSelected()) {
                                selected.add(chk);
                            }
                        }
                    }
                }
            }

            if (selected.isEmpty()) {

            JOptionPane.showMessageDialog(this,"Please select at least one person for every order");

            return;
            }

            double amount =
                    Double.parseDouble(
                            orderAmount.getText());

            double share =
                    amount / selected.size();

            for (JCheckBox chk : selected) {

                for (int i = 0;
                     i < personFields.size();
                     i++) {

                    if (chk.getText().equals(
                            personFields.get(i).getText())) {

                        totals[i] += share;
                    }
                }
            }


            }

            String result = "";

            for (int i = 0;
            i < personFields.size();
            i++) {


            String name =
                    personFields.get(i).getText();

            if (name.isBlank()) {
                name = "Person " + (i + 1);
            }

            double paid = 0;

            try {

                paid = Double.parseDouble(
                        paymentFields
                                .get(i)
                                .getText());

            } catch (Exception ex) {

                paid = 0;
            }

            double balance =
                    paid - totals[i];

            if (balance > 0) {

                result += name
                        + " should receive: "
                        + String.format(
                                "%.2f JD",
                                balance)
                        + "\n";

            } else if (balance < 0) {

                result += name
                        + " should pay: "
                        + String.format(
                                "%.2f JD",
                                Math.abs(balance))
                        + "\n";

            } else {

                result += name
                        + " is settled\n";
            }


            }

            txtResult.setText(result);


            }


        } catch (Exception e) {


        JOptionPane.showMessageDialog(
                this,
                "Please enter valid numbers");


}

    }//GEN-LAST:event_btnCalculateActionPerformed

    private void btnSavePeopleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSavePeopleActionPerformed
      reloadOrderPeople();
    }//GEN-LAST:event_btnSavePeopleActionPerformed

    private void rdUnequalSplitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdUnequalSplitActionPerformed
       pnlUnequal.setVisible(true);
       pnlEqualSplit.setVisible(false);
       pnlInfo.setVisible(false);
       
       pack();
    }//GEN-LAST:event_rdUnequalSplitActionPerformed

    private void btnAddOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddOrderActionPerformed
     addOrderField();
    }//GEN-LAST:event_btnAddOrderActionPerformed

    private void btnAdd1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdd1ActionPerformed
       addPersonField();
    }//GEN-LAST:event_btnAdd1ActionPerformed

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
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(SmartBillSplitter.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SmartBillSplitter.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SmartBillSplitter.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SmartBillSplitter.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new SmartBillSplitter().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd1;
    private javax.swing.JButton btnAddOrder;
    private javax.swing.JButton btnCalculate;
    private javax.swing.JButton btnMinus;
    private javax.swing.JButton btnPlus;
    private javax.swing.JButton btnSavePeople;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblBillAmount;
    private javax.swing.JLabel lblNumofPep;
    private javax.swing.JLabel lblPersonNum;
    private javax.swing.JLabel lblServices;
    private javax.swing.JLabel lblSplitType;
    private javax.swing.JLabel lblTax;
    private javax.swing.JPanel pnlEqualSplit;
    private javax.swing.JPanel pnlInfo;
    private javax.swing.JPanel pnlOrderDetails;
    private javax.swing.JPanel pnlOrdersList;
    private javax.swing.JPanel pnlPeople;
    private javax.swing.JPanel pnlPeopleList;
    private javax.swing.JPanel pnlUnequal;
    private javax.swing.JRadioButton rdEqualSplit;
    private javax.swing.JRadioButton rdUnequalSplit;
    private javax.swing.JTextField txtBillAmount;
    private javax.swing.JTextArea txtResult;
    private javax.swing.JTextField txtServices;
    private javax.swing.JTextField txtTax;
    // End of variables declaration//GEN-END:variables
}
