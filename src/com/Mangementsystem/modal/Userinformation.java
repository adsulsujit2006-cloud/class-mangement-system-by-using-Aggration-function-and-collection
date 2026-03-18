package com.Mangementsystem.modal;

public class Userinformation {
	private String firstName;
	private String lastName;
	private String adharNo;
	private String Panno;
	private long mobailno;
	//private String gmail;
	private int userId;
	private int pwdInNumber;

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getAdharNo() {
		return adharNo;
	}

	public String getPanno() {
		return Panno;
	}

	public long getMobailno() {
		return mobailno;
	}

//	public String getGmail() {
//		return gmail;
//	}

	public int getUserId() {
		return userId;
	}

	public int getPwdInNumber() {
		return pwdInNumber;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public void setAdharNo(String adharNo) {
		this.adharNo = adharNo;
	}

	public void setPanno(String panno) {
		Panno = panno;
	}

	public void setMobailno(long mobailno) {
		this.mobailno = mobailno;
	}

//	public void setGmail(String gmail) {
//		this.gmail = gmail;
//	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public void setPwdInNumber(int pwdInNumber) {
		this.pwdInNumber = pwdInNumber;
	}

	@Override
	public String toString() {
		return "Userinformation [firstName=" + firstName + ", lastName=" + lastName + ", adharNo=" + adharNo
				+ ", Panno=" + Panno + ", mobailno=" + mobailno  + ", userId=" + userId
				+ ", pwdInNumber=" + pwdInNumber + "]";
	}

}
