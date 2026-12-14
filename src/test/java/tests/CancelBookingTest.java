package tests;
import org.testng.annotations.Test;
import pages.LoginClass;
import pages.MyBookingsPage;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

    public class CancelBookingTest extends TestBase {

        @Test(description = "Cancel the first available booking")
        public void cancelFirstAvailableBooking() {
            LoginClass loginPage =
                    new LoginClass(page, url, username, passwrd);

            MyBookingsPage myBookingsPage =
                    new MyBookingsPage(page);

            loginPage.Loginpage();

            // Browser navigation/checkpoint: verify successful return to Home.
            page.waitForURL(Pattern.compile("https://eventhub\\.rahulshettyacademy\\.com/?$"));

            assertThat(page).hasURL(
                    Pattern.compile("https://eventhub\\.rahulshettyacademy\\.com/?$")
            );

            assertThat(page.getByRole(
                    com.microsoft.playwright.options.AriaRole.HEADING,
                    new com.microsoft.playwright.Page.GetByRoleOptions()
                            .setName("Discover & Book Amazing Events")
            )).isVisible();

            myBookingsPage.goToMyBookings();

            String bookingId =
                    myBookingsPage.viewDetailsOfFirstAvailableBooking();

            myBookingsPage.cancelCurrentBooking();

            myBookingsPage.verifyBookingDisappeared(bookingId);
        }
    }

