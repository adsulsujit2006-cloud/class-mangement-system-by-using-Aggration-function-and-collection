package com.Mangementsystem.impl;

import java.util.Scanner;
import java.util.regex.Pattern;

public class ValidationChekars {
	static Scanner sc = new Scanner(System.in);

	public static String getValidName() {
		System.out.println("Enter accountet name : ");
		String name = sc.next();
		if (Pattern.matches("[A-Za-z]+", name)) {
			System.out.println("Valid name");
		} else {
			System.out.println("Invalied name");
			return getValidName();
		}

		return name;
	}
	public static String getvaliedPanCardNumber() {
		System.out.println("Enter Pan Card Number : ");
		String PanCardNo = sc.next();
		if (Pattern.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}", PanCardNo)) {
			System.out.println("Valid Pan Card Number");
		}else {
			System.out.println("Invalied Pan Card Number");
			return getvaliedPanCardNumber();
		}
		return PanCardNo;
	}
	public static long getValidMobileno() {
		System.out.println("Enter mobail no : ");
		long mobileNo = sc.nextLong();
		String mobnoStr = String.valueOf(mobileNo);
		if(Pattern.matches("[7-9]{1}[0-9]{9}",mobnoStr) && mobnoStr.length()==10) {
			System.out.println("Valied Mobaile Number ");
		}else {
			System.out.println("Invalied Mobaile Number");
			return getValidMobileno();
		}
		return mobileNo;
	}

}
