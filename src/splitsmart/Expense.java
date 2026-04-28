package splitsmart;

import java.io.Serializable;
import java.util.List;

public class Expense implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String payer;
    private double amount;
    private List<String> participants;

    public Expense(String payer, double amount, List<String> participants) {
        this.payer = payer;
        this.amount = amount;
        this.participants = participants;
    }

    public String getPayer() { 
        return payer; 
    }
    
    public double getAmount() { 
        return amount; 
    }
    
    public List<String> getParticipants() { 
        return participants; 
    }
}
