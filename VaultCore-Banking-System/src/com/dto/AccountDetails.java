package com.dto;

public class AccountDetails {

	private String account_num;
	private String pin;
	private String holder_name;
	private int balance;
	
	//default constructor
	public AccountDetails() {}
	
	//parameterized constructor
	public AccountDetails(String account_num,String pin,String holder_name,int balance) {
		this.account_num=account_num;
		this.pin=pin;
		this.holder_name=holder_name;
		this.balance=balance;
	}
	
	public String getAccountNum() {
		return account_num;
	}
	public void setAccountNum(String account_num) {
		this.account_num=account_num;
	}
	public String getPin() {
		return pin;
	}
	public void setPin(String pin) {
		this.pin=pin;
	}
	public String getHolderName() {
		return holder_name;
	}
	public void setHolderName(String holder_name) {
		this.holder_name=holder_name;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance=balance;
	}
	
	
}
