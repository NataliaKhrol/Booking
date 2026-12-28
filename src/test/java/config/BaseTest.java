package config;

import clients.AuthClient;
import clients.BookingClient;
import org.testng.annotations.BeforeClass;
import utils.TestDataFactory;

public class BaseTest {

    protected BookingClient bookingClient;
    protected AuthClient authClient;

    @BeforeClass
    public void setUp() {

        bookingClient = new BookingClient();
        authClient = new AuthClient();
    }

    protected String getAuthToken() {

        return authClient.getToken(
                TestDataFactory.validCredentials()
        );
    }
}
