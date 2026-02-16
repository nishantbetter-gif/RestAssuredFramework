package api.endpoint;

import static io.restassured.RestAssured.*;
// userEndPoints.java 
// perform CRUD 

import io.restassured.response.Response;
import static org.hamcrest.Matchers.*;

import api.payload.Booking;
import api.payload.TokenGenerate;

public class BookingEndpoints {
	
	
	public static Response TokenGeneration(TokenGenerate token)
	{
		Response res=(Response) given()
				.contentType("application/json")
				.body(token)
				.when()
				.post(Routes.AUTH);
		
		return res;
	}

    public static Response createBooking(Booking payload) {
        Response res= given()
                .contentType("application/json")
                .body(payload)
        .when()
                .post(Routes.CREATE_BOOKING);
        
        return res;
    }

    public static Response getBookingById(int bookingId) {
        return given()
                .pathParam("id", bookingId)
        .when()
                .get(Routes.GET_BOOKING_BY_ID);
    }

    public static Response getAllBookings() {
        return given()
        .when()
                .get(Routes.GET_ALL_BOOKINGS);
    }
    
    public static Response getBookingByName(String FName,String LName) {
        return given()
        		.queryParam("firstname", FName)
        		.queryParam("lastname", LName)
        .when()
                .get(Routes.GET_BOOKING_BY_NAME);
    }
    

    public static Response updateBooking(int bookingId, Booking payload, String token) {
        return given()
                .contentType("application/json")
                .cookie("token", token)
                .pathParam("id", bookingId)
                .body(payload)
        .when()
                .put(Routes.UPDATE_BOOKING);
    }

    public static Response deleteBooking(int bookingId, String token) {
        return given()
                .cookie("token", token)
                .pathParam("id", bookingId)
        .when()
                .delete(Routes.DELETE_BOOKING);
    }
}
