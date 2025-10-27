package be.skenteridis.util;

import be.skenteridis.model.Expense;
import be.skenteridis.service.ExpenseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class AppUtil {
    private static final ExpenseService service = new ExpenseService();
    private static final Logger logger = LoggerFactory.getLogger(AppUtil.class);
    private static final InputUtil input = new InputUtil();
    public static void listExpenses() {
        List<Expense> expenses = service.getExpenses();
        if(expenses.isEmpty()) {
            logger.info("No expenses found! (Add Some?)");
            return;
        }
        for(Expense expense : expenses) {
            System.out.printf("Expense %s\n", expense.getId());
            System.out.printf("Spent on %s\n", expense.getCategory());
            System.out.printf("Amount: %.2f\n", expense.getAmount());
            System.out.printf("Date: %s\n", expense.getDate());
        }
    }
    public static void updateExpense() {
        int id = input.getInt("Expense ID");
        double amount = input.getValidDouble("New amount");
        service.updateExpenseAmount(id, amount);
    }
    public static void deleteExpense() {
        int id = input.getInt("Expense ID");
        service.deleteExpense(id);
    }
    public static void addExpense() {
        String category = input.getValidString("Category");
        double amount = input.getValidDouble("Amount");
        String date = input.getValidString("Date (YYYY-MM-DD)");

        service.addExpense(amount, category, date);
    }
}
