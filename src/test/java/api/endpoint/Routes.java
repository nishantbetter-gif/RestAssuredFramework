package api.endpoint;

/*
Auth - CreateToken
https://restful-booker.herokuapp.com/auth - 
 
Booking - GetBookingIds
https://restful-booker.herokuapp.com/booking

Booking - GetBooking
https://restful-booker.herokuapp.com/booking/:id
 
Booking - CreateBooking
https://restful-booker.herokuapp.com/booking

Booking - UpdateBooking
https://restful-booker.herokuapp.com/booking/:id

Booking - PartialUpdateBooking
https://restful-booker.herokuapp.com/booking/:id

Booking - DeleteBooking
https://restful-booker.herokuapp.com/booking/1

Ping - HealthCheck
https://restful-booker.herokuapp.com/ping

 */


public class Routes {

	

	    public static final String BASE_URL = "https://restful-booker.herokuapp.com";

	    // Auth
	    public static final String AUTH = BASE_URL+"/auth";

	    // Booking
	    public static final String CREATE_BOOKING =BASE_URL+ "/booking";
	    public static final String GET_BOOKING_BY_ID = BASE_URL+"/booking/{id}";
	    public static final String GET_BOOKING_BY_NAME = BASE_URL+"/booking";
	    public static final String GET_ALL_BOOKINGS = BASE_URL+"/booking";
	    public static final String UPDATE_BOOKING = BASE_URL+"/booking/{id}";
	    public static final String DELETE_BOOKING = BASE_URL+"/booking/{id}";
	
	
	
}
