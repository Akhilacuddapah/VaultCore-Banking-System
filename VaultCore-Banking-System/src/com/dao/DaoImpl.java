package com.dao;
import com.dto.*;
import com.connector.DBConnection;
import java.util.*;
import java.sql.*;
public class DaoImpl implements dao{
	static Scanner sc=new Scanner(System.in);
	static Connection con=null;
	public static void main(String[] args) {
		DaoImpl obj = new DaoImpl();
	        obj.start();
	    }

	    // Establish connection and display menu
	    public void start() {
	        try {
	            con = DBConnection.getConnection();
	            System.out.println("=================================");
	            System.out.println("      VAULTCORE BANKING SYSTEM       ");
	            System.out.println("=================================");
	            int choice;
	            do {
	                System.out.println("\n1. Add Account");
	                System.out.println("2. Transfer Money");
	                System.out.println("3. Check Balance");
	                System.out.println("4. Change PIN");
	                System.out.println("5. Deposit Amount");
	                System.out.println("6. Exit");

	                System.out.print("Enter your choice: ");
	                choice = readNumber();

	                switch(choice) {

	                    case 1:
	                        add_details();
	                        break;

	                    case 2:
	                        transfer_money();
	                        break;

	                    case 3:
	                        check_balance();
	                        break;

	                    case 4:
	                        change_pin();
	                        break;

	                    case 5:
	                        deposite_amount();
	                        break;

	                    case 6:
	                        System.out.println("Thank you for visiting!");
	                        break;

	                    default:
	                        System.out.println("Invalid choice!");
	                }

	            } while(choice != 6);

	            con.close();
	        }
	        catch(Exception e) {
	            System.out.println("Connection error: " + e.getMessage());
	        }
	    }


	    // METHOD TO READ VALID INTEGER

	    public static int readNumber() {
	        while(true) {
	            try {
	                return Integer.parseInt(sc.nextLine().trim());
	            }
	            catch(NumberFormatException e) {
	                System.out.print("Enter a valid number: ");
	            }
	        }
	    }


	    // ACCOUNT NUMBER VALIDATION

	    public static String readAccountNumber() {

	        while(true) {
	            System.out.print("Enter 6 digit account number: ");
	            String account1 = sc.nextLine().trim();

	            if(account1.matches("[0-9]{6}")) {
	                return account1;
	            }
	            else {
	                System.out.println("Account number must contain exactly 6 digits.");
	            }
	        }
	    }


	    // PIN VALIDATION

	    public static String readPin() {
	        while(true) {
	            System.out.print("Enter 4 digit PIN: ");
	            String pin = sc.nextLine().trim();

	            if(pin.matches("[0-9]{4}")) {
	                return pin;
	            }
	            else {
	                System.out.println("PIN must contain exactly 4 digits.");
	            }
	        }
	    }


	    // 1. ADD ACCOUNT

	    public void add_details() {
	        try {
	            System.out.println("\n------ CREATE ACCOUNT ------");

	            String account_num = readAccountNumber();
	            String pin = readPin();
	            System.out.print("Enter account holder name: ");
	            String holder_name = sc.nextLine().trim();

	            if(holder_name.isEmpty()) {
	                System.out.println("Name cannot be empty.");
	                return;
	            }
	            System.out.print("Enter minimum balance (1000 or more): ");
	            int balance = readNumber();

	            if(balance < 1000 || balance > 3000000) {
	                System.out.println("Invalid balance amount.");
	                return;
	            }

	            // Creating BankAccount object
	            AccountDetails account = new AccountDetails(
	                account_num, pin, holder_name, balance
	            );

	            String sql = "INSERT INTO AccountDetails VALUES(?,?,?,?)";

	            PreparedStatement pstmt = con.prepareStatement(sql);

	            pstmt.setString(1, account.getAccountNum());
	            pstmt.setString(2, account.getPin());
	            pstmt.setString(3, account.getHolderName());
	            pstmt.setInt(4, account.getBalance());
	            pstmt.executeUpdate();
	            pstmt.close();
	            System.out.println("Account created successfully!");
	            System.out.println("Account Number: " + account.getAccountNum());
	        }
	        catch(SQLIntegrityConstraintViolationException e) {
	            System.out.println("Account number already exists.");
	        }
	        catch(SQLException e) {
	            System.out.println("Error in adding account.");
	            e.printStackTrace();
	        }
	    }


	    // 2. TRANSFER MONEY

	    public void transfer_money() {
	        try {
	            System.out.println("\n------ MONEY TRANSFER ------");

	            String account_num = readAccountNumber();
	            String pin = readPin();

	            // Checking sender account

	            PreparedStatement pstmt = con.prepareStatement(
	                "SELECT balance FROM AccountDetails WHERE account_num=? AND pin=?"
	            );

	            pstmt.setString(1, account_num);
	            pstmt.setString(2, pin);

	            ResultSet res = pstmt.executeQuery();

	            if(!res.next()) {
	                System.out.println("Invalid account number or PIN.");
	                return;
	            }

	            int sender_balance = res.getInt("balance");
	            res.close();
	            pstmt.close();

	            System.out.println("Available balance: " + sender_balance);

	            // Getting receiver account

	            String receiver_num = readAccountNumber();

	            if(account_num.equals(receiver_num)) {
	                System.out.println("Cannot transfer money to your own account.");
	                return;
	            }

	            PreparedStatement pstmt1 = con.prepareStatement(
	                "SELECT balance FROM AccountDetails WHERE account_num=?"
	            );

	            pstmt1.setString(1, receiver_num);

	            ResultSet res1 = pstmt1.executeQuery();

	            if(!res1.next()) {
	                System.out.println("Receiver account does not exist.");
	                return;
	            }

	            int receiver_balance = res1.getInt("balance");

	            res1.close();
	            pstmt1.close();

	            System.out.print("Enter amount to transfer: ");
	            int amount = readNumber();

	            if(amount <= 0) {
	                System.out.println("Enter a valid positive amount.");
	                return;
	            }

	            if(sender_balance - amount < 1000) {
	                System.out.println("Insufficient balance. Minimum 1000 must remain.");
	                return;
	            }

	            if(receiver_balance + amount > 3000000) {
	                System.out.println("Receiver maximum balance limit exceeded.");
	                return;
	            }

	            // Transaction management

	            con.setAutoCommit(false);

	            try {

	                PreparedStatement pstmt2 = con.prepareStatement(
	                    "UPDATE AccountDetails SET balance=balance-? WHERE account_num=?"
	                );

	                pstmt2.setInt(1, amount);
	                pstmt2.setString(2, account_num);
	                pstmt2.executeUpdate();
	                pstmt2.close();

	                PreparedStatement pstmt3 = con.prepareStatement(
	                    "UPDATE AccountDetails SET balance=balance+? WHERE account_num=?"
	                );

	                pstmt3.setInt(1, amount);
	                pstmt3.setString(2, receiver_num);
	                pstmt3.executeUpdate();
	                pstmt3.close();

	                con.commit();

	                System.out.println("Money transferred successfully!");
	                System.out.println("Transferred amount: " + amount);

	            }
	            catch(SQLException e) {
	                con.rollback();
	                System.out.println("Transfer failed. Transaction rolled back.");
	                e.printStackTrace();
	            }
	            finally {
	                con.setAutoCommit(true);
	            }

	        }
	        catch(SQLException e) {
	            System.out.println("Error in money transfer.");
	            e.printStackTrace();
	        }
	    }


	    // 3. CHECK BALANCE

	    public void check_balance() {

	        try {

	            System.out.println("\n------ CHECK BALANCE ------");

	            String account_num = readAccountNumber();
	            String pin = readPin();

	            PreparedStatement pstmt = con.prepareStatement(
	                "SELECT holder_name,balance FROM AccountDetails WHERE account_num=? AND pin=?"
	            );

	            pstmt.setString(1, account_num);
	            pstmt.setString(2, pin);

	            ResultSet res = pstmt.executeQuery();

	            if(res.next()) {

	                System.out.println("Account Holder: " +
	                    res.getString("holder_name"));

	                System.out.println("Current Balance: Rs." +
	                    res.getInt("balance"));
	            }
	            else {
	                System.out.println("Invalid account number or PIN.");
	            }

	            res.close();
	            pstmt.close();

	        }
	        catch(SQLException e) {
	            System.out.println("Error in checking balance.");
	            e.printStackTrace();
	        }
	    }


	    // 4. CHANGE PIN

	    public void change_pin() {

	        try {

	            System.out.println("\n------ CHANGE PIN ------");

	            String account_num = readAccountNumber();

	            System.out.println("Enter old PIN:");
	            String old_pin = readPin();

	            System.out.println("Enter new PIN:");
	            String new_pin = readPin();

	            if(old_pin.equals(new_pin)) {
	                System.out.println("New PIN must be different from old PIN.");
	                return;
	            }

	            PreparedStatement pstmt = con.prepareStatement(
	                "UPDATE AccountDetails SET pin=? WHERE account_num=? AND pin=?"
	            );

	            pstmt.setString(1, new_pin);
	            pstmt.setString(2, account_num);
	            pstmt.setString(3, old_pin);

	            int rows = pstmt.executeUpdate();

	            if(rows > 0) {
	                System.out.println("PIN changed successfully!");
	            }
	            else {
	                System.out.println("Invalid account number or old PIN.");
	            }

	            pstmt.close();

	        }
	        catch(SQLException e) {
	            System.out.println("Error in changing PIN.");
	            e.printStackTrace();
	        }
	    }


	    // 5. DEPOSIT AMOUNT

	    public void deposite_amount() {
	        try {
	            System.out.println("\n------ DEPOSIT MONEY ------");

	            String account_num = readAccountNumber();
	            String pin = readPin();

	            System.out.print("Enter amount to deposit: ");
	            int amount = readNumber();

	            if(amount <= 0) {
	                System.out.println("Enter a valid positive amount.");
	                return;
	            }

	            // Checking account and current balance

	            PreparedStatement pstmt = con.prepareStatement(
	                "SELECT balance FROM AccountDetails WHERE account_num=? AND pin=?"
	            );

	            pstmt.setString(1, account_num);
	            pstmt.setString(2, pin);

	            ResultSet res = pstmt.executeQuery();

	            if(!res.next()) {
	                System.out.println("Invalid account number or PIN.");
	                return;
	            }

	            int balance = res.getInt("balance");

	            res.close();
	            pstmt.close();

	            if(balance + amount > 3000000) {
	                System.out.println("Maximum balance limit exceeded.");
	                return;
	            }

	            PreparedStatement pstmt1 = con.prepareStatement(
	                "UPDATE AccountDetails SET balance=balance+? WHERE account_num=?"
	            );

	            pstmt1.setInt(1, amount);
	            pstmt1.setString(2, account_num);
	            pstmt1.executeUpdate();
	            pstmt1.close();
	            System.out.println("Amount deposited successfully!");
	            System.out.println("Deposited amount: " + amount);
	            System.out.println("New balance: " + (balance + amount));

	        }
	        catch(SQLException e) {
	            System.out.println("Error in deposit section.");
	            e.printStackTrace();
	        }
	    }

		
	}
