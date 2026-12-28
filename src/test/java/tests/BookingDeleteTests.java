package tests;

import config.BaseTest;
import models.BookingResponse;
import org.testng.annotations.Test;
import utils.TestDataFactory;

public class BookingDeleteTests extends BaseTest {
    @Test
    public void deleteBookingTest() {

        // Создаём бронирование
        BookingResponse created = bookingClient
                .createBooking(TestDataFactory.createBooking())
                .then()
                .statusCode(200)
                .extract()
                .as(BookingResponse.class);

        String token = getAuthToken();

        // Удаляем бронирование
        bookingClient.deleteBooking(created.getBookingid(), token)
                .then()
                .statusCode(201);

        // Проверяем, что бронирование удалено
        bookingClient.getBooking(created.getBookingid())
                .then()
                .statusCode(404);
    }
}
