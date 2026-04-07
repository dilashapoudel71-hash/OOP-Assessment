package week3workshop;

public class Customer {

	    private int customerId;
	    private String name;
	    private BankAccount account;

	    public Customer(int id, String name, BankAccount acc) {
	        this.customerId = id;
	        this.name = name;
	        this.account = acc;
	    }

	    public int getCustomerId() { return customerId; }
	    public String getName() { return name; }
	    public BankAccount getAccount() { return account; }

	    public void setName(String name) { this.name = name; }
	}
