package atm_project;

import java.util.Scanner;

public class ATM_main {
public static void main(String[] args) {
	ATM atm = new ATM();
	System.out.println(atm.getDBConnection());
	
	Scanner scanner = new Scanner(System.in);
	while(true) {
		System.out.println("***ATM SYSTEM***");
		System.out.println("1.CREATE ACCOUNT\n2.DEPOSIT MONEY\n3.WITHDRAW MONEY\n4.CHECK BALANCE\n5.EXIT");
		System.out.println("Choose an option");
		int choice = scanner.nextInt();
		switch(choice) {
		case 1:atm.createAccount();
			break;
			
		case 2: atm.depositMoney();
			break;
			
		case 3:atm.WithdrawMoney();
			break;
			
		case 4:atm.checkBalance();
			break;
			
		case 5:
			System.out.println("Thank you...");
			System.exit(0);
			break;
			
			default:
				try {
				throw new InvalidChoiceException("Enter proper choice...");
				}catch(InvalidChoiceException e){
					e.printStackTrace();
				}
		}
	}
}
}
