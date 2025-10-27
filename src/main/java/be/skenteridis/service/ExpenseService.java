package be.skenteridis.service;

import be.skenteridis.dao.ExpenseDAO;
import be.skenteridis.model.Expense;

import java.util.List;

public class ExpenseService {
    private final ExpenseDAO dao = new ExpenseDAO();
    public void deleteExpense(int id) {
        dao.deleteExpense(id);
    }
    public void updateExpenseAmount(int id, double amount) {
        dao.updateExpenseAmount(id, amount);
    }
    public void addExpense(double amount, String category, String date) {
        dao.addExpense(new Expense(0, amount, category, date));
    }
    public List<Expense> getExpenses() {
        return dao.getExpenses();
    }
}
