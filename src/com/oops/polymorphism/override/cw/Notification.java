package com.oops.polymorphism.override.cw;

public class Notification {

	void sendNotification() {
		System.out.println("Default notification sent!!!!");
	}
}

class EmailNotification extends Notification {

	@Override
	public void sendNotification() {
		System.out.println("Email notification sent!!!!");
	}
}

class SMSNotification extends Notification {

	@Override
	public void sendNotification() {
		System.out.println("SMS notification sent!!!!");
	}
}

class PushNotification extends Notification {

	@Override
	void sendNotification() {
		System.out.println("Push notification sent!!!!");
	}
}
