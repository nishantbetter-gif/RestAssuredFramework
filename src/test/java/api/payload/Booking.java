package api.payload;

import java.util.HashMap;

public class Booking {
	
	String firstname;
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public int getTotalprice() {
		return totalprice;
	}
	public void setTotalprice(int totalprice) {
		this.totalprice = totalprice;
	}
	public boolean isDepositpaid() {
		return depositpaid;
	}
	public void setDepositpaid(boolean depositpaid) {
		this.depositpaid = depositpaid;
	}
	public String getAdditionalneeds() {
		return additionalneeds;
	}
	public void setAdditionalneeds(String additionalneeds) {
		this.additionalneeds = additionalneeds;
	}
	public HashMap<String, String> getBookingdates() {
		return bookingdates;
	}
	public void setBookingdates(HashMap<String, String> bookingdates) {
		this.bookingdates = bookingdates;
	}
	String lastname;
	int totalprice;
	boolean depositpaid;
	String additionalneeds;
	HashMap<String,String> bookingdates;

}
