package be.skenteridis.app;

import be.skenteridis.service.ExpenseService;
import be.skenteridis.util.AppUtil;
import be.skenteridis.util.InputUtil;

public class App {

    public static void main(String[] args) {
        InputUtil util = new InputUtil();
        boolean run = true;
        do {
            System.out.println("Expense Tracker");
            System.out.println("0) Exit");
            System.out.println("1) Add Expense");
            System.out.println("2) Delete Expense");
            System.out.println("3) Update Expense Amount");
            System.out.println("4) List Expenses");
            switch (util.getInt("Choice")) {
                case 0 -> run = false;
                case 1 -> AppUtil.addExpense();
                case 2 -> AppUtil.deleteExpense();
                case 3 -> AppUtil.updateExpense();
                case 4 -> AppUtil.listExpenses();
                default -> System.out.println("Invalid option!");
            }
        } while (run);
        System.out.println("Goodbye!");
        util.close();
    }
}
