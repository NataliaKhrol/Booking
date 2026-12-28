package tests;

import config.BaseTest;
import models.Booking;
import models.BookingResponse;
import org.testng.annotations.Test;
import utils.TestDataFactory;

import static org.hamcrest.Matchers.equalTo;

public class BookingUpdateTests extends BaseTest {

    @Test
    public void updateBookingTest() {

        // Создаём бронирование
        BookingResponse created = bookingClient
                .createBooking(TestDataFactory.createBooking())
                .then()
                .statusCode(200)
                .extract()
                .as(BookingResponse.class);

        int bookingId = created.getBookingid();

        // Получаем токен
        String token = getAuthToken();

        // Обновляем бронирование
        Booking updatedBooking = TestDataFactory.createUpdatedBooking();

        bookingClient.updateBooking(bookingId, token, updatedBooking)
                .then()
                .statusCode(200)
                .body("firstname", equalTo("Alex"))
                .body("lastname", equalTo("Brown"));

        // Проверяем сохранённые изменения
        bookingClient.getBooking(bookingId)
                .then()
                .statusCode(200)
                .body("firstname", equalTo("Alex"))
                .body("totalprice", equalTo(250));
    }
}
