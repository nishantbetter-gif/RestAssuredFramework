package api.test;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;


import api.endpoint.BookingEndpoints;
import api.payload.Booking;
import api.payload.TokenGenerate;
import io.restassured.response.Response;

public class BookingTest {
	
	public Faker faker;
	public Booking BoolPayload;
	public int id;
	public Response res;
	public String Fname;
	public String Lname;
	public TokenGenerate token;
	public String tokenVal;
	
	
	@BeforeClass
	public void Setup()
	{
		faker = new Faker();
		BoolPayload=new Booking();
		BoolPayload.setFirstname(faker.name().username());
		
		BoolPayload.setLastname(faker.name().lastName());
		
		BoolPayload.setTotalprice(faker.number().numberBetween(100,1000));
		
		BoolPayload.setDepositpaid(faker.bool().bool());
		
		// Generating Date
		HashMap<String,String> dataset=new HashMap();
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		// 1. Generate Check-in Date (e.g., within the next 10 days)
		Date checkinDate = faker.date().future(10, TimeUnit.DAYS);
		String checkinStr = sdf.format(checkinDate);
		
		// 2. Generate Check-out Date (e.g., 1 to 5 days AFTER the check-in date)
		// We use the checkinDate as the 'referenceDate'
		Date checkoutDate = faker.date().future(5, 1, TimeUnit.DAYS);
		String checkoutStr = sdf.format(checkoutDate);
		
		dataset.put("checkin", checkinStr);
		dataset.put("checkout", checkoutStr);
		BoolPayload.setBookingdates(dataset);
		
		// Amenties available
		
		String[] AMENITY_POOL = {
		        // Luxury & Wellness
		        "Spa & Massage Center", "Sauna & Steam Room", "Rooftop Infinity Pool", 
		        "Private Jacuzzi", "Heated Indoor Pool", "Ayurvedic Treatment Room", 
		        "Personal Butler Service", "Meditation & Yoga Deck", "Aromatherapy Session", "Cold Plunge Pool",
		        
		        // Dining & Food Services
		        "Complimentary Breakfast Buffet", "In-room Champagne Service", "Midnight Snack Basket", 
		        "Private Chef Experience", "Wine Tasting Access", "Organic Coffee Station", 
		        "Vegan Meal Plan", "24/7 Room Service", "Afternoon High Tea", "Poolside Bar Access",
		        
		        // Business & Productivity
		        "High-Speed Fiber Wi-Fi", "Co-working Space Access", "Private Meeting Room", 
		        "Ergonomic Workstation", "International Power Adapters", "Printing & Scanning Hub", 
		        "Soundproof Podcast Studio", "Concierge Document Handling", "Dual-Monitor Setup", "Quiet Zone Library",
		        
		        // Outdoors & Adventure
		        "Guided City Sightseeing", "Mountain Bike Rental", "Kayaking Equipment", 
		        "Rooftop Garden Access", "Private Balcony with View", "Ski-in/Ski-out Access", 
		        "Outdoor Fire Pit", "Snorkeling Gear", "Tennis Court Booking", "Pet-Friendly Play Area",
		        
		        // Convenience & Tech
		        "Early Check-in", "Late Check-out", "Smart Room Automation", 
		        "Tesla/EV Charging Station", "Valet Parking Service", "Airport Shuttle Transfer", 
		        "Laundry & Dry Cleaning", "Virtual Reality Gaming Hub", "Pillow Menu Selection", "Baby Sitting Service"
		    };
		// Pick one random item from the pool
		String selectedAmenity = faker.options().option(AMENITY_POOL);

		BoolPayload.setAdditionalneeds(selectedAmenity);
		
		token = new TokenGenerate();
		token.setUsername("admin");
		token.setPassword("password123");

	
		
		
	}
	
	@Test(priority=1)
	public void testpostBooking()
	{
		 res = BookingEndpoints.createBooking(BoolPayload);
		res.then().log().all();
		id=res.path("bookingid");
		Fname=res.path("booking.firstname");
		Lname=res.path("booking.lastname");
		System.out.println(Fname+" "+Lname);
		 Assert.assertNotNull(id, "Booking ID should not be null");
	}
	
	@BeforeClass
	public void TokenGen()
	{
		res=BookingEndpoints.TokenGeneration(token);
		tokenVal = res.path("token");
		System.out.println(tokenVal);
		
	}
	
	@Test (dependsOnMethods = "testpostBooking")
	public void testGetBookingById() {

	    res = BookingEndpoints.getBookingById(id);
	    res.then()
	       .statusCode(200)
	       .log().all();
	}
	
	@Test (dependsOnMethods = "testpostBooking")
	public void testGetBookingByName() {

	    res = BookingEndpoints.getBookingByName(Fname, Lname);
	    res.then()
	       .statusCode(200)
	       .log().all();
	}
	
	//@Test(dependsOnMethods="testpostBooking")
	public void ListAllBooking()
	{
		res=BookingEndpoints.getAllBookings();
		res.then().statusCode(200).log().all();
	}
	
	
}
