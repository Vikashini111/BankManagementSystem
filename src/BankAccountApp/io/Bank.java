package BankAccountApp.io;

import Account.io.InvalidAccountException;


public class Bank {
	private BankAccounts[] accounts;
	private int count;
	public Bank() {
		accounts = new BankAccounts[10];
		count = 0;
	}
	public void addAccount(BankAccounts account) {
		accounts[count++] = account;
	}
	public BankAccounts searchAccount(int accountNumber) throws InvalidAccountException{
		for(int i=0;i<count;i++) {
			if(accounts[i].getAccountNumber() == accountNumber)
				return accounts[i];
		}
		throw new InvalidAccountException("Account not Found");
	}
	
}
