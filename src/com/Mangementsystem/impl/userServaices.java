package com.Mangementsystem.impl;

import java.util.Scanner;

import com.Mangementsystem.Users;
import com.Mangementsystem.modal.Userinformation;
//import com.bank.model.Account;
import com.Mangementsystem.Users;

public class userServaices implements Users {

	boolean isAccCreated = false;
	boolean isLogin = false;

	Scanner sc = new Scanner(System.in);
	Userinformation[] accounts = new Userinformation[5];
	Userinformation currentAccount = null; // logged-in user

	@Override
	public void regestorAccount() {
		System.out.println("Enter the no of accounts user wants to create : ");
		int n = sc.nextInt();

		if (n <= accounts.length) {

			for (int i = 0; i < n; i++) {
				Userinformation user = new Userinformation();

				// System.out.println("Enter account first name : ");
				String name = ValidationChekars.getValidName();
//				String accname = sc.next();
				user.setFirstName(name);
				// System.out.println("Enter account last name : ");
				String name1 = ValidationChekars.getValidName();
				user.setLastName(name1);

				System.out.println("Enter aadhar card number : ");
				String Adharno = sc.next();
				user.setAdharNo(Adharno);

				String pan = ValidationChekars.getvaliedPanCardNumber();
				user.setPanno(pan);

				long mobno = ValidationChekars.getValidMobileno();
				user.setMobailno(mobno);

				int userid = (int) genrateUserId();
				user.setUserId(userid);
				System.out.println(" Account Number : " + user.getUserId());

				System.out.println("Set Password : ");
				int passw = sc.nextInt();
				user.setPwdInNumber(passw);

				accounts[i] = user;
				System.out.println("Account created at index " + i);

			}
			isAccCreated = true;
			System.out.println("All regestorAccount created successfully");
		} else {
			System.out.println("Account creation limit exceeds!");
		}
	}

	public long genrateUserId() {
		return (long) (Math.random() * Math.pow(10, 5));
	}

	@Override
	public void displayAccount() {
		System.out.println("All accounts details:");

		for (Userinformation accObj : accounts) {
			if (accObj != null) {
				System.out.println(accObj);
			}
		}
	}

	@Override
	public void deleteAccount() {

		if (!isAccCreated) {
			System.out.println("No accounts created yet!");
			return;
		}

		System.out.println("Enter User ID to delete account: ");
		int id = sc.nextInt();

		System.out.println("Enter Password: ");
		int pwd = sc.nextInt();

		boolean found = false;

		for (int i = 0; i < accounts.length; i++) {

			if (accounts[i] != null && accounts[i].getUserId() == id && accounts[i].getPwdInNumber() == pwd) {

				accounts[i] = null; 
				found = true;

				if (currentAccount != null && currentAccount.getUserId() == id) {
					currentAccount = null;
					isLogin = false;
				}

				System.out.println("Account deleted successfully!");
				break;
			}
		}

		if (!found) {
			System.out.println("Invalid User ID or Password!");
		}
	}

	@Override
	public void updateAccount() {
		Scanner sc = new Scanner(System.in);
		if (isAccCreated) {

		} else {
			System.out.println("Pls create Account ");
			regestorAccount();
		}
		if (isLogin) {
			long AcNo = checkregestorNumber();
			System.out.println("=========Update Menu========");
			System.out.println("1.Update First Name");
			System.out.println("2.Update Last Name");
			System.out.println("3.Update Mobail Number");
			System.out.println("4.Exit");
			System.out.println("===Enter your choice pls===");
			int ch = sc.nextInt();
			switch (ch) {
			case 1:
				System.out.println("Please enter your Name :");
				String firstname = sc.next();
				for (int i = 0; i < accounts.length; i++) {
					if (accounts[i] != null && accounts[i].getUserId() == AcNo) {
						accounts[i].setFirstName(firstname);
					}
				}
				System.out.println("First Name Updated Successfully...!");
				break;
			case 2:
				System.out.println("Please enter your Last Name :");
				String Lastname = sc.next();
				for (int i = 0; i < accounts.length; i++) {
					if (accounts[i] != null && accounts[i].getUserId() == AcNo) {
						accounts[i].setLastName(Lastname);
					}
				}
				System.out.println("Last  Name Updated Successfully...!");
				break;
			case 3:
				System.out.println("Please enter your Mobail Number :");
				long mobailNo = sc.nextLong();
				for (int i = 0; i < accounts.length; i++) {
					if (accounts[i] != null && accounts[i].getUserId() == AcNo) {
						accounts[i].setMobailno(mobailNo);
					}
				}
				System.out.println("Mobail Number  Updated Successfully...!");
				break;
			case 5:

			}

		} else {
			System.out.println("Pls Login first");
			login();
		}

	}

	private long checkregestorNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Account Number : ");
		long acNumber = sc.nextLong();
		boolean flag = false;

		for (int i = 0; i < accounts.length; i++) {
			if (accounts[i] != null && accounts[i].getUserId() == acNumber) {
				flag = true;
				return acNumber;
			}
		}
		if (!flag) {
			System.out.println("Account Not Found....!");
			checkregestorNumber();
		}
		return acNumber;
	}

	@Override
	public void login() {

		if (!isAccCreated) {
			System.out.println("Create account first!");
			regestorAccount();
		}
		if (!isLogin) {
			System.out.print("Enter UserId : ");
			int uid = sc.nextInt();

			System.out.print("Enter Password : ");
			int pwd = sc.nextInt();
			boolean flg = false;
			for (Userinformation acc : accounts) {
				if (acc != null && acc.getUserId() == uid && acc.getPwdInNumber() == pwd) {
					isLogin = true;
					flg = true;
					System.out.println("Login successful");
					currentAccount = acc;

				}
			}
			if (!flg) {
				System.out.println("Invalid UserId or Password!");
			}

		} else {
			System.out.println("Login again!!");
		}

	}

	@Override
	public void loout() {
		isLogin = false;
		System.out.println("logout Successfuly...");

	}

}
