package com.Mangementsystem.user;

import java.util.Scanner;

import com.Mangementsystem.Users;
import com.Mangementsystem.impl.userServaices;


public class usersController {
	public static void main(String[] args) {
		System.out.println("==== Bank Application Start ====");

		Users users = new userServaices();
		Scanner sc = new Scanner(System.in);

		boolean flg = true;
		

			while (flg) {

				System.out.println("\n***** MENU *****");
				System.out.println("1. regestorAccount");
				System.out.println("2. displayAccount");
				System.out.println("3. Login");
				System.out.println("4. deleteAccount");
				System.out.println("5. updateAccount");
				System.out.println("8. Logout");
				System.out.println("9. Exit");

				System.out.print("Enter your choice : ");
				//m1();
				int ch = sc.nextInt();

				switch (ch) {

				case 1:
					users.regestorAccount();
					break;

				case 2:
					users.displayAccount();
					break;

				case 3:
					users.login();
					break;

				case 4:
					users.deleteAccount();
					break;

				case 5:
					users.updateAccount();
					break;

				case 9:
					System.out.println("User Exit");
					flg = false;
					break;

				default:
					System.out.println("Invalid Choice!");
					break;

				}

			}
	}
	}


