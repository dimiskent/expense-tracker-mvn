package be.skenteridis.dao;

import be.skenteridis.model.Expense;
import be.skenteridis.util.DBUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.sql.Date;
import java.util.*;

public class ExpenseDAO {
    private static final Logger logger = LoggerFactory.getLogger(ExpenseDAO.class);
    public void addExpense(Expense e) {
        try(Connection connection = DBUtil.get();
            PreparedStatement statement = connection.prepareStatement("INSERT INTO expenses(category, amount, date) VALUES(?,?,?)")
        ) {
            statement.setString(1, e.getCategory());
            statement.setDouble(2, e.getAmount());
            statement.setDate(3, Date.valueOf(e.getDate()));
            statement.executeUpdate();
            logger.info("Added expense successfully!");
        } catch (SQLException ex) {
            logger.error("Couldn't add expense: {}", ex.getMessage());
        }
    }
    public void updateExpenseAmount(int id, double amount) {
        try(Connection connection = DBUtil.get();
            PreparedStatement statement = connection.prepareStatement("UPDATE expenses SET amount = ? WHERE id = ?")
        ) {
            statement.setDouble(1, amount);
            statement.setInt(2, id);
            statement.executeUpdate();
            logger.info("Expense updated successfully! New amount: {}", amount);
        } catch (SQLException ex) {
            logger.error("Couldn't update expense: {}", ex.getMessage());
        }
    }
    public void deleteExpense(int id) {
        try(Connection connection = DBUtil.get();
            PreparedStatement statement = connection.prepareStatement("DELETE FROM expenses WHERE id = ?")
        ) {
            statement.setInt(1, id);
            statement.executeUpdate();
            logger.info("Expense deleted successfully!");
        } catch (SQLException ex) {
            logger.error("Couldn't delete expense: {}", ex.getMessage());
        }
    }
    public List<Expense> getExpenses() {
        List<Expense> expenses = new ArrayList<>();
        try(Connection connection = DBUtil.get(); Statement statement = connection.createStatement()) {
            ResultSet set = statement.executeQuery("SELECT * FROM expenses");
            while (set.next()) {
                int id = set.getInt("id");
                String cat = set.getString("category");
                double amount = set.getDouble("amount");
                String date = set.getDate("date").toString();
                expenses.add(new Expense(id, amount, cat, date));
            }
        } catch (SQLException e) {
            logger.error("Couldn't get expenses due to an error: {}", e.getMessage());
        }
        return expenses;
    }
}
