package com.lucienrowan.financemanager.gui;

import com.lucienrowan.financemanager.objects.BudgetPercentages;

import javax.swing.*;
import java.sql.SQLException;

public class ManageBudgetFrame extends javax.swing.JFrame {
    private JPanel manageBudgetPanel;
    private BudgetPercentages budgetPercentages;

    public ManageBudgetFrame(BudgetPercentages budgetPercentages) {
        try {
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setBudgetPercentages(budgetPercentages);

            setTitle(
                    "Fiancé - Manage Budget for " + budgetPercentages.getFinanceType().getName() + " in " +
                            budgetPercentages.getTimeGroup().getMonth().toString() + " " +
                            budgetPercentages.getTimeGroup().getYear() + ", Iteration " +
                            budgetPercentages.getTimeGroup().getIteration());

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
