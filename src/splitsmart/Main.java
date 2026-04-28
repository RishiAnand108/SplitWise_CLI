package splitsmart;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BalanceService balanceService = new BalanceService();
        ExpenseService expenseService = new ExpenseService(balanceService);

        // Optional Extra: Load data on startup
        FileHandler.loadData(expenseService, balanceService);

        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 6) {
            System.out.println("\n=== SplitSmart - Expense Splitter CLI ===");
            System.out.println("1. Add User");
            System.out.println("2. Add Expense");
            System.out.println("3. Show Balances");
            System.out.println("4. Show Total Expenses per User");
            System.out.println("5. Reset Data");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number (1-6).");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter user name: ");
                    String name = scanner.nextLine().trim();
                    if (!name.isEmpty()) {
                        expenseService.addUser(name);
                    } else {
                        System.out.println("Name cannot be empty.");
                    }
                    break;
                case 2:
                    System.out.print("Enter payer name: ");
                    String payer = scanner.nextLine().trim();
                    
                    System.out.print("Enter total amount: ");
                    double amount;
                    try {
                        amount = Double.parseDouble(scanner.nextLine());
                        if (amount <= 0) {
                            System.out.println("Amount must be greater than zero.");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount entered.");
                        break;
                    }

                    System.out.print("Enter participants separated by comma (e.g., A,B,C): ");
                    String partsInput = scanner.nextLine();
                    String[] partsArr = partsInput.split(",");
                    List<String> participants = new ArrayList<>();
                    for (String p : partsArr) {
                        String pName = p.trim();
                        if (!pName.isEmpty() && !participants.contains(pName)) {
                            participants.add(pName);
                        }
                    }

                    expenseService.addExpense(payer, amount, participants);
                    break;
                case 3:
                    System.out.println("\n--- Current Balances ---");
                    balanceService.showBalances();
                    break;
                case 4:
                    System.out.println();
                    expenseService.showTotalExpenses();
                    break;
                case 5:
                    expenseService.resetData();
                    break;
                case 6:
                    System.out.println("\nSaving data...");
                    // Optional Extra: Save data to a file upon exiting
                    FileHandler.saveData(expenseService, balanceService);
                    System.out.println("Goodbye! Data saved.");
                    break;
                default:
                    System.out.println("Invalid choice. Please select from 1-6.");
            }
        }
        scanner.close();
    }
}
