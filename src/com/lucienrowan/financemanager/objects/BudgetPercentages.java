package com.lucienrowan.financemanager.objects;

import com.lucienrowan.financemanager.db.retrieval.SqliteFinanceTypeRetrieval;
import com.lucienrowan.financemanager.db.retrieval.SqliteTimeGroupRetrieval;

import java.sql.SQLException;

public class BudgetPercentages {
    private int id;
    private int timeGroupId;
    private int financeTypeId;
    private double percentage;
    private FinanceType financeType;

    public BudgetPercentages(int timeGroupId, int financeTypeId, double percentage) {
        this.setTimeGroupId(timeGroupId);
        this.financeTypeId = financeTypeId;
        this.setPercentage(percentage);
    }

    public BudgetPercentages(int timeGroupId, int financeTypeId, double percentage, int id) {
        this.setTimeGroupId(timeGroupId);
        this.financeTypeId = financeTypeId;
        this.setPercentage(percentage);
        this.setId(id);
        //this.setFinanceType(SqliteFinanceTypeRetrieval.retrieveFinanceType(financeTypeId));
    }

    public void setPercentage(double percentage) throws IllegalArgumentException {
        if (percentage > 0 && percentage <= 1) {
            this.percentage = percentage;
        }

        else {
            throw new IllegalArgumentException("Percentage must be between 0 and 1.");
        }
    }

    public FinanceType getFinanceType() {
        if (financeTypeId == 0) {
            return new FinanceType(0, "Remaining");
        }

        return SqliteFinanceTypeRetrieval.retrieveFinanceType(financeTypeId);
    }

//    public void setFinanceType(FinanceType financeType) {
//        this.financeType = financeType;
//        //this.financeTypeId = financeType.getId();
//    }

    public double getPercentage() {
        return percentage;
    }

    public int getTimeGroupId() {
        return timeGroupId;
    }

    public void setTimeGroupId(int timeGroupId) {
        this.timeGroupId = timeGroupId;
    }

    public TimeGroup getTimeGroup() throws SQLException {
        return SqliteTimeGroupRetrieval.retrieveTimeGroup(timeGroupId);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
