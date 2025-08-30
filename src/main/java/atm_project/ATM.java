package atm_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ATM {
  Scanner scanner = new Scanner(System.in);
	public Connection getDBConnection() {
		Connection connection=null;
		try {
			connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/atm_db","root","root");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			return	connection;
	}
	
	public void createAccount() {
		Connection connection=getDBConnection();
		try {
			PreparedStatement preparedStatement=connection.prepareStatement("INSERT INTO account values(?,?,?,?)");
			System.out.println("enter teh accno: ");
			String accno=scanner.next();
			
			System.out.println("Enter the name: ");
			String name=scanner.next();
			
			System.out.println("Enter 4 digit pin");
			int pin =scanner.nextInt();
			
			preparedStatement.setString(1, accno);
			preparedStatement.setString(2, name);
			preparedStatement.setInt(3, pin);
			preparedStatement.setDouble(4,0.0);
			
		int rows=	preparedStatement.executeUpdate();
		if(rows!=0) {
			System.out.println("ACCOUNT CREATED SUCCESSFULLY!...YOUR ACCOUNT NUMBER IS: "+accno);
		}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
			System.out.println("ACCOUNT ALREADY EXISTS!");
		}
	}
	
	public void depositMoney() {
		Connection connection=getDBConnection();
		String querry="UPDATE account SET balance= balance+? WHERE accno=? and pin=?";
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(querry);
			System.out.println("Enter the account number where money has to be deposited: ");
			String accno=scanner.next();
			
			System.out.println("Enter the PIN");
			int pin =scanner.nextInt();
			
			System.out.println("enter the amount to be deposited: ");
			double amount = scanner.nextDouble();
			
			prepareStatement.setDouble(1,amount);
			prepareStatement.setString(2, accno);
			prepareStatement.setInt(3,pin);
			
			int rows=prepareStatement.executeUpdate();
			if(rows!=0) {
				System.out.println("AMOUNT DEPOSITED SUCCESSFULLY!");
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			
			System.out.println("ACCOUNT NUMBER OR PIN IS INCORRECT");	
			
			
//			e.printStackTrace();
		}
	}
	
	public void WithdrawMoney() {
		Connection connection=getDBConnection();
		
		try {
			
			System.out.println("Enter the account number where money has to be withdrawn: ");
			String accno=scanner.next();
			
			System.out.println("Enter the PIN");
			int pin =scanner.nextInt();
			
			System.out.println("enter the amount to be withdrawn: ");
			double amount = scanner.nextDouble();
			String querry1="SELECT 	balance from account WHERE accno=? and pin=?";
			PreparedStatement prepareStatement2=connection.prepareStatement(querry1);
			prepareStatement2.setString(1, accno);
			prepareStatement2.setInt(2,pin);
			
			ResultSet resultSet=prepareStatement2.executeQuery();
			if(resultSet.next()) {
				double balance=resultSet.getDouble("balance");
				
				if(balance>=amount) {
					String querry="UPDATE account SET balance=balance-? WHERE accno=? and pin=?";
					PreparedStatement prepareStatement=connection.prepareStatement(querry);
					prepareStatement.setDouble(1,amount);
					prepareStatement.setString(2, accno);
					prepareStatement.setInt(3,pin);
					
					prepareStatement.executeUpdate();
					System.out.println("WITHDRAW SUCCESSFULL! REMAINING BALANCE IS: "+(balance-amount));
					
				}else {
					System.out.println("INSUFFICIENT BALANCE...");
				}
			}
			else {
				System.out.println("NO DATA,INVALID ACCOUNT OR PIN");
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			
			System.out.println("ACCOUNT NUMBER OR PIN IS INCORRECT");	
			
			
//			e.printStackTrace();
		}
	}
	
	public void checkBalance() {
		
		try {
			Connection connection=getDBConnection();
			String querry="SELECT 	balance from account WHERE accno=? and pin=?";
			PreparedStatement preparedStatement=connection.prepareStatement(querry);
			System.out.println("Enter the account number where money has to be withdrawn: ");
			String accno=scanner.next();
			
			System.out.println("Enter the PIN");
			int pin =scanner.nextInt();
			
	;
			preparedStatement.setString(1, accno);
			preparedStatement.setInt(2,pin);
			ResultSet resultSet= preparedStatement.executeQuery();
			if(resultSet.next()) {
				System.out.println("YOUR CURRENT ACCOUNT BALANCE IS: "+resultSet.getDouble("balance"));
			}else {
				System.out.println("INVALID ACCOUNT NUMBER OR PIN");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
