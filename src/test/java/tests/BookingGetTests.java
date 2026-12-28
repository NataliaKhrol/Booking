package tests;

import config.BaseTest;
import models.BookingResponse;
import org.testng.annotations.Test;
import utils.TestDataFactory;

import static org.hamcrest.Matchers.*;

public class BookingGetTests extends BaseTest {

    @Test
    public void getBookingListTest() {

        bookingClient.getBookingIds()
                .then()
                .statusCode(200)
                .body("$", not(empty()));
    }

    @Test
    public void getBookingByIdTest() {

        // Создаём бронирование для теста
        BookingResponse created = bookingClient
                .createBooking(TestDataFactory.createBooking())
                .then()
                .statusCode(200)
                .extract()
                .as(BookingResponse.class);

        // Получаем бронирование по ID
        bookingClient.getBooking(created.getBookingid())
                .then()
                .statusCode(200)
                .body("firstname", equalTo("John"))
                .body("lastname", equalTo("Smith"));
    }

    @Test
    public void getNonExistingBookingTest() {

        bookingClient.getBooking(999999999)
                .then()
                .statusCode(404);
    }
}
