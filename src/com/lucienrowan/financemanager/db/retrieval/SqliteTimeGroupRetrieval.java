package com.lucienrowan.financemanager.db.retrieval;

import com.lucienrowan.financemanager.core.PlatformDetector;
import com.lucienrowan.financemanager.db.SqliteManager;
import com.lucienrowan.financemanager.objects.Months;
import com.lucienrowan.financemanager.objects.TimeGroup;

import javax.swing.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.LinkedList;

public class SqliteTimeGroupRetrieval {
    public static LinkedList<TimeGroup> retrieveTimeGroups() {
        Connection connection = SqliteManager.getConnection(PlatformDetector.getFilePath());
        LinkedList<TimeGroup> timeGroups = new LinkedList<>();

        String query = "SELECT * FROM TimeGroup";

        try (Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery(query);

            // process the result set
            while (resultSet.next()) {
                TimeGroup timeGroup = new TimeGroup(resultSet.getInt("id"), resultSet.getInt("year"),
                        Months.values()[resultSet.getInt("month")], resultSet.getInt("iteration"));

                timeGroups.add(timeGroup);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getLocalizedMessage(), "SQLite Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    e.getLocalizedMessage() + " This program will terminate.", "Critical error",
                    JOptionPane.ERROR_MESSAGE);

            System.exit(e.hashCode());
        }

        return timeGroups; // temporary
    }

    public static LinkedList<TimeGroup> retrieveTimeGroups(TimeGroup filterTimeGroup) {
        Connection connection = SqliteManager.getConnection(PlatformDetector.getFilePath());
        LinkedList<TimeGroup> timeGroups = new LinkedList<>();

        // We only filter based on the given month and year. We do not filter according to the id and/or the iteration.
        String query = "SELECT * FROM TimeGroup WHERE \"year\" = " + filterTimeGroup.getYear() + " AND \"month\" = " +
                filterTimeGroup.getMonth().ordinal() + ";";

        try (Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery(query);

            // process the result set
            while (resultSet.next()) {
                TimeGroup timeGroup = new TimeGroup(resultSet.getInt("id"), resultSet.getInt("year"),
                        Months.values()[resultSet.getInt("month")], resultSet.getInt("iteration"));

                timeGroups.add(timeGroup);
            }
        } catch (SQLException e) {
            // In this case, an SQL exception should not be that fatal.
            JOptionPane.showMessageDialog(null, e.getLocalizedMessage(), "SQLite Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            // Unknown exceptions are always treated as critical.
            JOptionPane.showMessageDialog(null,
                    e.getLocalizedMessage() + " This program will terminate.", "Critical error",
                    JOptionPane.ERROR_MESSAGE);

            // and therefore, they end the process.
            System.exit(e.hashCode());
        }

        return timeGroups;
    }

    public static int getLatestIterationOfTimeGroup(int year, Months month) {
        Connection connection = SqliteManager.getConnection(PlatformDetector.getFilePath());

        String query = "SELECT Iteration FROM TimeGroup " +
                "WHERE \"Year\" = " + year +
                " AND \"Month\" = " + month.ordinal() +
                " ORDER BY Iteration DESC LIMIT 1;";

        try (Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery(query);

            // process the result set
            while (resultSet.next()) {
                int iteration = resultSet.getInt("Iteration");
                return iteration;
            }
        } catch (SQLException e) {
            // In this case, an SQL exception should not be that fatal.
            JOptionPane.showMessageDialog(null, e.getLocalizedMessage(), "SQLite Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            // Unknown exceptions are always treated as critical.
            JOptionPane.showMessageDialog(null,
                    e.getLocalizedMessage() + " This program will terminate.", "Critical error",
                    JOptionPane.ERROR_MESSAGE);

            // and therefore, they end the process.
            System.exit(e.hashCode());
        }

        return 0;
    }

    public static boolean validateTimeGroup(TimeGroup timeGroup) {
        Connection connection = SqliteManager.getConnection(PlatformDetector.getFilePath());

        String query = "SELECT id FROM TimeGroup " +
                "WHERE id = " + timeGroup.getId() + ";";

        try (Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery(query);

            // process the result set
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                return id == timeGroup.getId();
            }
        } catch (SQLException e) {
            // In this case, an SQL exception should not be that fatal.
            JOptionPane.showMessageDialog(null, e.getLocalizedMessage(), "SQLite Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            // Unknown exceptions are always treated as critical.
            JOptionPane.showMessageDialog(null,
                    e.getLocalizedMessage() + " This program will terminate.", "Critical error",
                    JOptionPane.ERROR_MESSAGE);

            // and therefore, they end the process.
            System.exit(e.hashCode());
        }

        return false;
    }

    public static TimeGroup retrieveTimeGroup(int timeGroupId) throws SQLException {
        Connection connection = SqliteManager.getConnection(PlatformDetector.getFilePath());

        String query = "SELECT * FROM TimeGroup " +
                "WHERE id = " + timeGroupId + " LIMIT 1;";

        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(query);

        if (resultSet.next()) {
            int id = resultSet.getInt("id");
            int year = resultSet.getInt("year");
            Months month = Months.values()[resultSet.getInt("month")];
            int iteration = resultSet.getInt("iteration");
            return new TimeGroup(id, year, month, iteration);
        }

        else {
            return null;
        }
    }
}
