package com.oops.polymorphism.hw;

class Notification {
	void sendNotification() {
		System.out.println("Notification sent!!!!");

	}
}

class EmailNotification extends Notification {

	@Override
	void sendNotification() {
		System.out.println("Email Notification sent!!!!");

	}
}

class PhoneNotification extends Notification {

	@Override
	void sendNotification() {
		System.out.println("Phone Notification sent!!!!");
	}
}

public class Driver {

	public static void main(String[] args) {

		Notification obj = new Notification();

		obj.sendNotification();

		obj = new EmailNotification();
		obj.sendNotification();

		obj = new PhoneNotification();
		obj.sendNotification();

	}

}
