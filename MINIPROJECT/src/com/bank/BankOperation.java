package com.bank;

import java.sql.*;
import java.util.Scanner;

public class BankOperation {

	void createAccount() throws Exception {

		Connection con = DBConnection.getConnection();

		String query = "INSERT INTO account VALUES (?, ?, ?)";
		PreparedStatement ps = con.prepareStatement(query);

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Account Number: ");
		int accNo = sc.nextInt();

		System.out.print("Enter Name: ");
		String name = sc.next();

		System.out.print("Enter Balance: ");
		double balance = sc.nextDouble();

		ps.setInt(1, accNo);
		ps.setString(2, name);
		ps.setDouble(3, balance);

		ps.executeUpdate();
		System.out.println("Account Created Successfully!");

		con.close();
	}

	void showAccountDetails() throws Exception {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Account Number: ");
		int accNo = sc.nextInt();

		Connection con = DBConnection.getConnection();

		String query = "SELECT * FROM account WHERE acc_no = ?";

		PreparedStatement ps = con.prepareStatement(query);
		ps.setInt(1, accNo);

		ResultSet rs = ps.executeQuery();

		if (rs.next()) {
			System.out.println("\nAccount Details");
			System.out.println("Account No : " + rs.getInt("acc_no"));
			System.out.println("Name       : " + rs.getString("acc_name"));
			System.out.println("Balance    : " + rs.getDouble("acc_balance"));

		} else {
			System.out.println("Account Not Found!");
		}

		con.close();
	}

	public void update() throws Exception {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Account Number: ");
		int accNo = sc.nextInt();

		System.out.print("Enter New Balance: ");
		double newBal = sc.nextDouble();

		Connection con = DBConnection.getConnection();

		String query = "UPDATE account SET acc_balance = ? WHERE acc_no = ?";
		PreparedStatement ps = con.prepareStatement(query);

		ps.setDouble(1, newBal);
		ps.setInt(2, accNo);

		int rows = ps.executeUpdate();
		if (rows > 0) {
			System.out.println("Balance Updated Successfully!");
		} else {
			System.out.println("Account Not Found!");
		}
		con.close();

	}

	void deleteAccount() throws Exception {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Account Number to Delete: ");
		int accNo = sc.nextInt();

		Connection con = DBConnection.getConnection();

		String query = "DELETE FROM account WHERE acc_no = ?";
		PreparedStatement ps = con.prepareStatement(query);
		ps.setInt(1, accNo);

		int rows = ps.executeUpdate();

		if (rows > 0) {
			System.out.println("Account Deleted Successfully!");
		} else {
			System.out.println("Account Not Found!");
		}

		con.close();
	}

}
