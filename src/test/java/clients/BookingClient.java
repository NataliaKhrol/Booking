package clients;

import io.restassured.response.Response;
import models.Booking;
import specs.Specifications;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class BookingClient {

    // Получение списка бронирований
    public Response getBookingIds() {

        return given()
                .spec(Specifications.requestSpec())
                .when()
                .get("/booking");
    }

    // Получение бронирования по ID
    public Response getBooking(int bookingId) {

        return given()
                .spec(Specifications.requestSpec())
                .pathParam("id", bookingId)
                .when()
                .get("/booking/{id}");
    }

    // Создание бронирования
    public Response createBooking(Booking booking) {

        return given()
                .spec(Specifications.requestSpec())
                .body(booking)
                .when()
                .post("/booking");
    }

    // Полное обновление
    public Response updateBooking(int bookingId,
                                  String token,
                                  Booking booking) {

        return given()
                .spec(Specifications.requestSpec())
                .cookie("token", token)
                .pathParam("id", bookingId)
                .body(booking)
                .when()
                .put("/booking/{id}");
    }

    // Частичное обновление
    public Response partialUpdateBooking(int bookingId,
                                         String token,
                                         Map<String, Object> updates) {

        return given()
                .spec(Specifications.requestSpec())
                .cookie("token", token)
                .pathParam("id", bookingId)
                .body(updates)
                .when()
                .patch("/booking/{id}");
    }

    // Удаление бронирования
    public Response deleteBooking(int bookingId, String token) {

        return given()
                .spec(Specifications.requestSpec())
                .cookie("token", token)
                .pathParam("id", bookingId)
                .when()
                .delete("/booking/{id}");
    }
}
