package tests;

import config.BaseTest;
import io.restassured.response.Response;
import models.Booking;
import org.testng.annotations.Test;
import utils.TestDataFactory;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class BookingCreateTests extends BaseTest {

    @Test
    public void createBookingTest() {

        Booking booking = TestDataFactory.createBooking();

        Response response = bookingClient.createBooking(booking);

        response.then()
                .statusCode(200)
                .body("bookingid", notNullValue())
                .body("booking.firstname", equalTo(booking.getFirstname()))
                .body("booking.lastname", equalTo(booking.getLastname()))
                .body("booking.totalprice", equalTo(booking.getTotalprice()));
    }
}
