package BankAccountApp.io;
import java.util.*;


import Account.io.DailyLimitExceedException;
import Account.io.InsufficientBalanceException;
import Account.io.InvalidAccountException;
import Account.io.InvalidAmountException;

public class BankApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Bank bank = new Bank();
		bank.addAccount(new BankAccounts(101,"Vikas" , 80000));
		bank.addAccount(new BankAccounts(102,"Vishnu" , 50000));
		
		try {
			System.out.println("Enter sender Account Number");
			int sender = sc.nextInt();
			System.out.println("Enter receiver Account Number");
			int receiver = sc.nextInt();
			System.out.println("Enter tranfer Amount");
			double amount = sc.nextDouble();
			
			BankAccounts senderobj = bank.searchAccount(sender);
			BankAccounts receiverobj = bank.searchAccount(receiver);
			senderobj.transfer(receiverobj , amount);
			senderobj.display();
			receiverobj.display();
		}
		catch(InvalidAmountException am) {
			System.out.println(am.getMessage());
		}
		catch(InsufficientBalanceException in) {
			System.out.println(in.getMessage());
		}
		catch(InvalidAccountException ina) {
			System.err.println(ina.getMessage());
		}
		catch(DailyLimitExceedException d) {
			System.err.println(d.getMessage());
		}
		
	}
}
