package com.lucienrowan.financemanager.gui;

import com.lucienrowan.financemanager.objects.BudgetPercentages;
import com.lucienrowan.financemanager.objects.Income;

import javax.swing.*;
import java.sql.SQLException;
import java.util.LinkedList;

public class ManageBudgetFrame extends javax.swing.JFrame {
    private JPanel manageBudgetPanel;
    private JTextField budgetNameField;
    private JTextField budgetPercentageField;
    private JTable spendingTable;
    private JButton createButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton saveAndCloseButton;
    private JTextField incomeField;
    private JButton saveButton;
    private BudgetPercentages budgetPercentages;

    public ManageBudgetFrame(BudgetPercentages budgetPercentages, double totalIncome) {
        try {
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setBudgetPercentages(budgetPercentages);
            setContentPane(manageBudgetPanel);
            setTitle("Fiancé - Manage Budget");

            // set text fields
            budgetNameField.setText(budgetPercentages.getFinanceType().getName());
            budgetPercentageField.setText(String.valueOf(budgetPercentages.getPercentage()));
            incomeField.setText(String.valueOf(totalIncome));

            // "Remaining" (Type-0) finance types must never be edited.
            if (budgetPercentages.getFinanceType().getId() == 0) {
                budgetNameField.setEditable(false);
                budgetPercentageField.setEditable(false);
            }

            setMinimumSize(new java.awt.Dimension(500, 500));
            setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "The budget is invalid: " + e.getMessage() + "\nThis window will be closed.",
                    "Error", JOptionPane.ERROR_MESSAGE);

            dispose();
        }
    }

    private void setBudgetPercentages(BudgetPercentages budgetPercentages) throws SQLException, NullPointerException,
            IllegalArgumentException {
        if (budgetPercentages == null) {
            throw new NullPointerException("Budget percentages can't be null");
        }

        if (budgetPercentages.getTimeGroup() == null) {
            throw new IllegalArgumentException("Time group can't be null");
        }

        this.budgetPercentages = budgetPercentages;
    }
}
