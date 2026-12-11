package com.lucienrowan.financemanager.gui;

import com.lucienrowan.financemanager.db.retrieval.SqliteFinanceTypeRetrieval;
import com.lucienrowan.financemanager.gui.listcellrenderers.FinanceTypeListCellRenderer;
import com.lucienrowan.financemanager.objects.BudgetPercentages;
import com.lucienrowan.financemanager.objects.FinanceType;

import javax.swing.*;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class ManageBudgetFrame extends javax.swing.JFrame {
    private JPanel manageBudgetPanel;
    private JTextField budgetPercentageField;
    private JTable spendingTable;
    private JButton createButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton saveAndCloseButton;
    private JTextField incomeField;
    private JButton saveButton;
    private JComboBox financeTypeComboBox;
    private BudgetPercentages budgetPercentages;
    private LinkedList<FinanceType> financeTypeList;

    public ManageBudgetFrame(BudgetPercentages budgetPercentages, double totalIncome) {
        try {
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setBudgetPercentages(budgetPercentages);
            setContentPane(manageBudgetPanel);
            setTitle("Fiancé - Manage Budget");

            // prepare finance type combo box
            financeTypeComboBox.setRenderer(new FinanceTypeListCellRenderer("getName"));
            prepareFinanceTypes();

            // set text fields
            budgetPercentageField.setText(String.valueOf(budgetPercentages.getPercentage()));
            incomeField.setText(String.valueOf(totalIncome * budgetPercentages.getPercentage()));

            // "Remaining" (Type-0) finance types must never be edited.
            if (budgetPercentages.getFinanceType().getId() == 0) {
                financeTypeComboBox.setEnabled(false);
                financeTypeComboBox.setSelectedIndex(0);
                budgetPercentageField.setEditable(false);
            }

            else {
                for (int i = 0; i < financeTypeList.size(); i++) {
                    FinanceType financeType = financeTypeList.get(i);

                    if (financeType.getId() == budgetPercentages.getFinanceType().getId()) {
                        financeTypeComboBox.setSelectedIndex(financeTypeList.indexOf(financeType));
                        break;
                    }
                }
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

    private void prepareFinanceTypes() {
        financeTypeList = SqliteFinanceTypeRetrieval.retrieveFinanceTypes();

        if (budgetPercentages.getFinanceType().getId() == 0) {
            financeTypeComboBox.addItem(budgetPercentages.getFinanceType());
        }

        else if (!financeTypeList.isEmpty()) {
            for (FinanceType financeType : financeTypeList) {
                financeTypeComboBox.addItem(financeType);
            }
        }

        else  {
            JOptionPane.showMessageDialog(this,
                    "There are no finance types. Please create one using the finance type dialogues in " +
                            "the main menu. This window will be closed...", "Error",  JOptionPane.ERROR_MESSAGE);

            dispose();
        }
    }

    private void saveBudgetPercentage() {
        if (budgetPercentages.getFinanceType().getId() != 0) {
            budgetPercentages.setPercentage(Double.parseDouble(budgetPercentageField.getText()));
        }
    }
}
