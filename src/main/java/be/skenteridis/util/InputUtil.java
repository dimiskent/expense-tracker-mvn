package be.skenteridis.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

public class InputUtil {
    private final Scanner scanner;
    private final Logger logger = LoggerFactory.getLogger(InputUtil.class);

    public InputUtil() {
        scanner = new Scanner(System.in);
    }
    public String getValidString(String prompt) {
        String s;
        while (true) {
            System.out.print(prompt + ": ");
            s = scanner.nextLine();
            if(s.isEmpty()) logger.warn("Valid value required!");
            else break;
        }
        return s;
    }
    public double getValidDouble(String prompt) {
        double n;
        while (true) {
            try {
                n = Double.parseDouble(getValidString(prompt));
                break;
            } catch (NumberFormatException e) {
                logger.warn("Please enter a valid number!");
            }
        }
        return n;
    }
    public int getInt(String prompt) {
        int n;
        while (true) {
            try {
                n = Integer.parseInt(getValidString(prompt));
                break;
            } catch (NumberFormatException e) {
                logger.warn("Please enter a valid whole number!");
            }
        }
        return n;
    }
    public void close() {
        scanner.close();
    }
}
