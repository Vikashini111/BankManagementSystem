package BankAccountApp.io;

import Account.io.DailyLimitExceedException;
import Account.io.InsufficientBalanceException;
import Account.io.InvalidAccountException;
import Account.io.InvalidAmountException;

public class BankAccounts {
	private int accountNumber;
	private String accountHolder;
	private double balance;
	
	static final double DAILY_LIMIT = 50000;

	public BankAccounts(int accountNumber, String accountHolder, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
	}

	public int getAccountNumber() {
		return accountNumber;
	}
	
	public String getAccountHolder() {
		return accountHolder;
	}

	public double getBalance() {
		return balance;
	}

	public void deposit(double amount) throws InvalidAmountException{
		if(amount <= 0) {
			throw new InvalidAmountException("deposit amount must be greater than zero !!");
		}
			
		balance += amount;
			
		System.out.println("deposit successfully");
		System.out.println("Current balance" + balance);
			
		
	}
	public void withdraw(double amount) throws InvalidAccountException,InvalidAmountException,InsufficientBalanceException,DailyLimitExceedException {
		if(amount <= 0) 
			throw new InvalidAmountException("Withdraw amount must be greater");
		if(amount > DAILY_LIMIT) 
			throw new DailyLimitExceedException("Daily Limit Exceed");
		if(amount > balance) 
			throw new InsufficientBalanceException("Insuffient Balance");
		
		balance -= amount;
		
		System.out.println("Withdraw of Rs"+ amount+"successful");
		System.out.println("Current balance" + balance);
		
	}
	public void transfer(BankAccounts receiver , double amount)throws InvalidAccountException,InvalidAmountException,InsufficientBalanceException,DailyLimitExceedException{
		withdraw(amount);
		receiver.balance += amount;
		System.out.println("Transfer Sucessfully");
	}
	public void display() {
		System.out.println("================================================");
		System.out.println("Account No : "+ accountNumber+"\nAccount Holder: "+accountHolder+"\nBalance: "+ balance);
	}
	
}
