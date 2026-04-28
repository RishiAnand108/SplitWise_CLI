package splitsmart;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class BalanceService implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Map of user -> (Map of user -> amount)
    // If balances.get("A").get("B") = 50, it means A owes B 50.
    private Map<String, Map<String, Double>> balances;

    public BalanceService() {
        this.balances = new HashMap<>();
    }

    /**
     * Updates the balance between a borrower and a lender.
     * Subtracts from reverse debt if it exists.
     */
    public void updateBalance(String borrower, String lender, double amount) {
        double currentBorrowerOwesLender = getAmountOwed(borrower, lender);
        double currentLenderOwesBorrower = getAmountOwed(lender, borrower);
        
        if (currentLenderOwesBorrower > 0) {
            // The lender actually owes the borrower currently. Let's net the amounts.
            if (amount >= currentLenderOwesBorrower) {
                // The new debt covers and exceeds the reverse debt
                setAmountOwed(lender, borrower, 0);
                double remaining = amount - currentLenderOwesBorrower;
                if (remaining > 0) {
                    setAmountOwed(borrower, lender, currentBorrowerOwesLender + remaining);
                }
            } else {
                // The new debt just reduces the reverse debt
                setAmountOwed(lender, borrower, currentLenderOwesBorrower - amount);
            }
        } else {
            // Normal case, borrower just adds onto their debt to lender
            setAmountOwed(borrower, lender, currentBorrowerOwesLender + amount);
        }
    }

    private double getAmountOwed(String borrower, String lender) {
        if (!balances.containsKey(borrower)) return 0.0;
        return balances.get(borrower).getOrDefault(lender, 0.0);
    }

    private void setAmountOwed(String borrower, String lender, double amount) {
        balances.putIfAbsent(borrower, new HashMap<>());
        // We can do proper formatting to avoid floating point issues (e.g. 0.000000001)
        amount = Math.round(amount * 100.0) / 100.0;
        
        if (amount <= 0.0) {
            balances.get(borrower).remove(lender);
        } else {
            balances.get(borrower).put(lender, amount);
        }
    }

    public void showBalances() {
        boolean noBalances = true;
        for (String borrower : balances.keySet()) {
            for (Map.Entry<String, Double> entry : balances.get(borrower).entrySet()) {
                String lender = entry.getKey();
                // Ensure we don't pick up floating point zeroes
                double amount = Math.round(entry.getValue() * 100.0) / 100.0;
                if (amount > 0) {
                    // Output format: "B owes A ₹100"
                    System.out.printf("%s owes %s ₹%.2f\n", borrower, lender, amount);
                    noBalances = false;
                }
            }
        }
        if (noBalances) {
            System.out.println("No balances to show.");
        }
    }

    // Setters and Getters for File Serialization
    public void setBalances(Map<String, Map<String, Double>> newBalances) {
        this.balances = newBalances;
    }

    public Map<String, Map<String, Double>> getBalances() {
        return balances;
    }

    public void clearBalances() {
        balances.clear();
    }
}
