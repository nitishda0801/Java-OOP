package com.oops.encapsulation.icici.account;

import java.util.*;

public class Account {

	private double balance; // private attribute
	private List<String> cards = new ArrayList<>();

	public List<String> getCards() {
		return new ArrayList<>(this.cards);
	}

	public void setCards(List<String> cards) {
		this.cards = cards;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		if (balance > 0) {
			this.balance = balance;
		}
	}

}
