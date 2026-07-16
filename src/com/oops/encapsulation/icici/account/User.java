package com.oops.encapsulation.icici.account;

import java.util.*;

public class User {

	public static void main(String[] args) {

		Account acc = new Account();
		System.out.println("Acc balance before Modification : " + acc.getBalance());
		// acc.balance = 1000;// we can't modify directly

		acc.setBalance(-1000);
		acc.setBalance(118000);

		System.out.println("Acc balance after Modification : " + acc.getBalance());

		List<String> cards = new ArrayList<>();
		cards.add("Credit Card");
		cards.add("Debit Card");
		acc.setCards(cards);// setting the cards details;

		List<String> res = acc.getCards();
		System.out.println(res);
		res.clear();
		System.out.println(res);

	}

}
