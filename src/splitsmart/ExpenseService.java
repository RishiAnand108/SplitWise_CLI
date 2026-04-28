package splitsmart;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExpenseService implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Map<String, User> users;
    private List<Expense> expenses;
    private transient BalanceService balanceService; // We load balances explicitly

    public ExpenseService(BalanceService balanceService) {
        this.users = new HashMap<>();
        this.expenses = new ArrayList<>();
        this.balanceService = balanceService;
    }

    public void setBalanceService(BalanceService balanceService) {
        this.balanceService = balanceService;
    }

    public void addUser(String name) {
        if (!users.containsKey(name)) {
            users.put(name, new User(name));
            System.out.println("User '" + name + "' added successfully.");
        } else {
            System.out.println("User '" + name + "' already exists.");
        }
    }

    public void addExpense(String payer, double amount, List<String> participants) {
        if (!users.containsKey(payer)) {
            System.out.println("Payer does not exist! Please add the user first.");
            return;
        }
        for (String p : participants) {
            if (!users.containsKey(p)) {
                System.out.println("Participant '" + p + "' does not exist! Please add the user first.");
                return;
            }
        }

        if (participants.isEmpty()) {
            System.out.println("No participants to split with.");
            return;
        }

        // Divide amount equally among all given participants
        double splitAmount = amount / participants.size();

        Expense expense = new Expense(payer, amount, participants);
        expenses.add(expense);
        
        users.get(payer).addExpense(amount);

        // Update balances: everyone besides the payer owes the payer 'splitAmount'
        for (String participant : participants) {
            if (!participant.equals(payer)) {
                balanceService.updateBalance(participant, payer, splitAmount);
            }
        }

        System.out.println("Expense added and divided equally.");
    }

    public void resetData() {
        users.clear();
        expenses.clear();
        balanceService.clearBalances();
        System.out.println("All data reset successfully.");
    }
    
    public void showTotalExpenses() {
        System.out.println("--- Total Expenses by Users (Paid) ---");
        boolean hasRecords = false;
        for (User u : users.values()) {
            if(u.getTotalExpenses() > 0) {
                System.out.printf("%s: ₹%.2f\n", u.getName(), u.getTotalExpenses());
                hasRecords = true;
            }
        }
        if(!hasRecords) System.out.println("No expenses recorded yet.");
    }

    // Setters and Getters for File Serialization
    public Map<String, User> getUsers() { return users; }
    public void setUsers(Map<String, User> users) { this.users = users; }
    public List<Expense> getExpenses() { return expenses; }
    public void setExpenses(List<Expense> expenses) { this.expenses = expenses; }
}
