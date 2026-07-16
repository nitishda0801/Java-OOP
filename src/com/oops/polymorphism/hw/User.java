package com.oops.polymorphism.hw;
/*
 * Overloading don't care about return type. it only care about , 
 * 
 * no of parameter, type of parameter & order of parameter.
 * 
 * **/
class TicketBooking{
	
	public void bookTicket(String name) {
		System.out.println("Ticket booked successfully vai name!!");
	}
	public boolean bookTicket(String name, String email) {
		System.out.println("Ticket booked successfully vai name & email!!");
		return true;
	}
	
	public void bookTicket(String name, long phone) {
		System.out.println("Ticket booked successfully vai name & phoneNo!!");
	}
}
public class User {

	public static void main(String[] args) {
		
		TicketBooking tkts = new TicketBooking();
		tkts.bookTicket("Nks");
		tkts.bookTicket("Nks","nks@gmail.com");
		tkts.bookTicket("Nks",1234567890);

	}

}
