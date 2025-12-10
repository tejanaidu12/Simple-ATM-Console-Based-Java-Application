package com.ATM_MiniProject;

public class BaseATM implements ATMFunctions {
	
	protected User user;

    public BaseATM(User user) {
        this.user = user;
    }

	@Override
	public void checkBalance() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deposit(double amount) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void withdraw(double amount) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void changePIN(String newPin) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void viewTransactionHistory() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean verifyPIN(String pin) {
		// TODO Auto-generated method stub
		return false;
	}

}
