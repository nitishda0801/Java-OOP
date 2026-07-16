package com.oops.constructor.chaining;

class Database {

	private String dbName, user, password;

	public Database() {
		this("myDb", "root", "admin123");

	}

	public Database(String dbName, String user, String password) {
		this.dbName = dbName;
		this.user = user;
		this.password = password;
		connect();
	}

	void connect() {
		System.out.println("Connection to db: " + dbName + "as " + user);
	}

}

public class Driver {

	public static void main(String[] args) {

		Database db = new Database();// used default value

//		db.connect();

		Database db1 = new Database("admin", "nks", "123456");// used default value

//		db1.connect();

	}

}
