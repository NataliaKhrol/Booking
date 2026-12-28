package utils;

import models.AuthRequest;
import models.Booking;
import models.BookingDates;

import java.time.LocalDate;

public class TestDataFactory {

    public static Booking createBooking() {

        return new Booking(
                "John",
                "Smith",
                150,
                true,
                new BookingDates(
                        LocalDate.now().toString(),
                        LocalDate.now().plusDays(5).toString()
                ),
                "Breakfast"
        );
    }

    public static Booking createUpdatedBooking() {

        return new Booking(
                "Alex",
                "Brown",
                250,
                false,
                new BookingDates(
                        LocalDate.now().toString(),
                        LocalDate.now().plusDays(7).toString()
                ),
                "Lunch"
        );
    }

    public static AuthRequest validCredentials() {

        return new AuthRequest("admin", "password123");
    }
}
