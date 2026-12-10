package com.lucienrowan.financemanager.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.lucienrowan.financemanager.db.SqliteDelete;
import com.lucienrowan.financemanager.db.retrieval.SqliteBudgetPercentageRetrieval;
import com.lucienrowan.financemanager.db.retrieval.SqliteIncomeRetrieval;
import com.lucienrowan.financemanager.db.retrieval.SqliteTimeGroupRetrieval;
import com.lucienrowan.financemanager.events.ISubscriber;
import com.lucienrowan.financemanager.events.args.DoubleEvent;
import com.lucienrowan.financemanager.objects.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.util.LinkedList;

public class IterationManager extends JFrame implements ISubscriber<DoubleEvent> {
    private JPanel iterationManagerPanel;
    private JTextField incomeTextField;
    private JButton manageIncomeBtn;
    private JTable budgetTable;
    private JButton deleteBudgetButton;
    private JButton manageBudgetButton;
    private JButton createBudgetButton;
    private double totalIncome;
    LinkedList<BudgetPercentages> budgetPercentagesList;

    private TimeGroup timeGroup;

    public IterationManager(TimeGroup timeGroup) throws SQLException {
        setContentPane(iterationManagerPanel);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setTitle("Fiancé - " + timeGroup.getMonth() + " " + timeGroup.getYear() +
                ", Iteration " + timeGroup.getIteration());

        setTimeGroup(timeGroup);
        setMinimumSize(new Dimension(600, 400));
        retrieveData();
        setVisible(true);

        manageIncomeBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                IncomeManagerFrame incomeManagerFrame = new IncomeManagerFrame(timeGroup);
                incomeManagerFrame.getPublisher().subscribe(IterationManager.this);
            }
        });

        createBudgetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                CreateBudgetFrame createBudgetFrame = new CreateBudgetFrame(timeGroup);

                createBudgetFrame.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent e) {
                        try {
                            retrieveData();
                        } catch (SQLException ex) {
                            JOptionPane.showMessageDialog(IterationManager.this, ex.getMessage(),
                                    "SQL Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                });
            }
        });

        deleteBudgetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    BudgetPercentages budget = budgetPercentagesList.get(budgetTable.getSelectedRow());

                    if (budget == null) {
                        JOptionPane.showMessageDialog(IterationManager.this,
                                "There is no selected budget to delete.", "Error", JOptionPane.ERROR_MESSAGE);
                    }

                    else if (budget.getFinanceType().getId() == 0) {
                        JOptionPane.showMessageDialog(IterationManager.this,
                                "The remaining budget cannot be deleted.", "Notice",
                                JOptionPane.INFORMATION_MESSAGE);
                    }

                    else {
                        int deleteConfirmation = JOptionPane.showConfirmDialog(IterationManager.this,
                                "Are you sure you want to delete the selected budget?", "Question",
                                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

                        if (deleteConfirmation == JOptionPane.YES_OPTION) {
                            SqliteDelete.deleteBudgetPercentage(budget);
                            retrieveData();
                        }
                    }
                } catch (IndexOutOfBoundsException ex) {
                    JOptionPane.showMessageDialog(IterationManager.this,
                            "There is no selected budget to delete.", "Selection Error",
                            JOptionPane.ERROR_MESSAGE);
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(IterationManager.this, ex.getMessage(),
                            "SQL Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        manageBudgetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    BudgetPercentages budget = budgetPercentagesList.get(budgetTable.getSelectedRow());

                    if (budget == null) {
                        JOptionPane.showMessageDialog(IterationManager.this,
                                "There is no selected budget to manage.", "Error", JOptionPane.ERROR_MESSAGE);
                    }

                    else {
                        ManageBudgetFrame manageBudgetFrame = new ManageBudgetFrame(budget, totalIncome);
                    }
                } catch (IndexOutOfBoundsException ex) {
                    JOptionPane.showMessageDialog(IterationManager.this,
                            "There is no selected budget to manage.", "Selection Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private void setTimeGroup(TimeGroup timeGroup) {
        if (SqliteTimeGroupRetrieval.validateTimeGroup(timeGroup)) {
            this.timeGroup = timeGroup;
        }

        else {
            JOptionPane.showMessageDialog(this,
                    "This time group is not valid. Leaving iteration manager...");

            dispose();
        }
    }

    private void retrieveData() throws SQLException {
        retrieveTotalIncome();
        retrieveBudgets();
    }

    private void retrieveTotalIncome() {
        totalIncome = SqliteIncomeRetrieval.retrieveIncomeSum(timeGroup);
        incomeTextField.setText(String.valueOf(totalIncome));
    }

    private void retrieveBudgets() throws SQLException {
        budgetPercentagesList =
                SqliteBudgetPercentageRetrieval.retrieveBudgetPercentages(timeGroup);

        Object[] columns = new Object[]{"Finance Type", "Percentage", "Amount"};
        Object[][] rows;

        double totalPercentage = 0;

        for (int i = 0; i < budgetPercentagesList.size(); i++) {
            totalPercentage += budgetPercentagesList.get(i).getPercentage();
        }

        if (totalPercentage == 1) {
            rows = new Object[budgetPercentagesList.size()][columns.length];
        }

        else {
            rows = new Object[budgetPercentagesList.size() + 1][columns.length];
        }

        for (int i = 0; i < budgetPercentagesList.size(); i++) {
            rows[i][0] = budgetPercentagesList.get(i).getFinanceType().getName();
            rows[i][1] = budgetPercentagesList.get(i).getPercentage();
            rows[i][2] = totalIncome * budgetPercentagesList.get(i).getPercentage();
        }

        if (totalPercentage < 1) {
            budgetPercentagesList.add(new BudgetPercentages(timeGroup.getId(), 0,
                    1 - totalPercentage));

            rows[rows.length - 1][0] = "Remaining";
            rows[rows.length - 1][1] = 1 - totalPercentage;
            rows[rows.length - 1][2] = totalIncome * (1 - totalPercentage);
        }

        DefaultTableModel tableModel = new DefaultTableModel(rows, columns);
        budgetTable.setDefaultEditor(Object.class, null);
        budgetTable.setModel(tableModel);
    }

    @Override
    public void doOperation(DoubleEvent e) {
        incomeTextField.setText(String.valueOf(e.getEventDouble()));
        int rowCount = budgetTable.getRowCount();

        for (int i = 0; i < rowCount; i++) {
            budgetTable.setValueAt(
                    e.getEventDouble() * Double.parseDouble(String.valueOf(budgetTable.getValueAt(i, 1))),
                    i, 2);
        }

        e.getPublisher().unsubscribe(this);
    }
}
