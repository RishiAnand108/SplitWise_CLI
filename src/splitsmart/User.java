package splitsmart;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private double totalExpenses;

    public User(String name) {
        this.name = name;
        this.totalExpenses = 0.0;
    }

    public String getName() { 
        return name; 
    }
    
    public double getTotalExpenses() { 
        return totalExpenses; 
    }
    
    public void addExpense(double amount) { 
        this.totalExpenses += amount; 
    }
}
