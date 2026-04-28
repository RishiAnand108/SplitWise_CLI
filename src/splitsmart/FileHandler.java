package splitsmart;

import java.io.*;
import java.util.List;
import java.util.Map;

public class FileHandler {

    private static final String DATA_FILE = "splitsmart_data.ser";

    /**
     * Saves the application data to a file.
     */
    public static void saveData(ExpenseService expenseService, BalanceService balanceService) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(expenseService.getUsers());
            oos.writeObject(expenseService.getExpenses());
            oos.writeObject(balanceService.getBalances());
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    /**
     * Loads the saved application data on startup.
     */
    @SuppressWarnings("unchecked")
    public static void loadData(ExpenseService expenseService, BalanceService balanceService) {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            Map<String, User> users = (Map<String, User>) ois.readObject();
            List<Expense> expenses = (List<Expense>) ois.readObject();
            Map<String, Map<String, Double>> balances = (Map<String, Map<String, Double>>) ois.readObject();

            expenseService.setUsers(users);
            expenseService.setExpenses(expenses);
            balanceService.setBalances(balances);
            
            System.out.println("Previous data loaded successfully!\n");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading existing data. Starting fresh...");
        }
    }
}
