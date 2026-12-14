package pages;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

    public class MyBookingsPage {

        private final Page page;

        private final Locator myBookingsTab;
        private final Locator viewDetailsButtons;
        private final Locator cancelBookingButton;
        private final Locator confirmationDialog;
        private final Locator confirmCancellationButton;
        private final Locator myBookingsHeading;

        public MyBookingsPage(Page page) {
            this.page = page;

            myBookingsTab = page.getByTestId("nav-bookings");
            viewDetailsButtons = page.getByRole(
                    AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("View Details")
            );

            cancelBookingButton = page.getByRole(
                    AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Cancel Booking")
            );

            confirmationDialog = page.getByRole(
                    AriaRole.DIALOG,
                    new Page.GetByRoleOptions().setName("Cancel this booking?")
            );

            confirmCancellationButton =
                    page.getByTestId("confirm-dialog-yes");

            myBookingsHeading = page.getByRole(
                    AriaRole.HEADING,
                    new Page.GetByRoleOptions().setName("My Bookings")
            );
        }

        public void goToMyBookings() {
            myBookingsTab.click();
            page.waitForURL(Pattern.compile(".*/bookings/?$"));
            assertThat(myBookingsHeading).isVisible();
        }

        public String viewDetailsOfFirstAvailableBooking() {
            assertThat(viewDetailsButtons.first()).isVisible();
            viewDetailsButtons.first().click();

            page.waitForURL(Pattern.compile(".*/bookings/[0-9]+/?$"));

            assertThat(page).hasURL(
                    Pattern.compile(".*/bookings/[0-9]+/?$")
            );

            Matcher matcher =
                    Pattern.compile("/bookings/([0-9]+)")
                            .matcher(page.url());

            if (!matcher.find()) {
                throw new AssertionError(
                        "Booking ID was not found in URL: " + page.url()
                );
            }

            return matcher.group(1);
        }

        public void cancelCurrentBooking() {
            assertThat(cancelBookingButton).isVisible();
            cancelBookingButton.click();

            assertThat(confirmationDialog).isVisible();
            assertThat(confirmCancellationButton).isVisible();
            confirmCancellationButton.click();

            page.waitForURL(Pattern.compile(".*/bookings/?$"));
            assertThat(myBookingsHeading).isVisible();
        }

        public void verifyBookingDisappeared(String bookingId) {
            Locator cancelledBookingLink =
                    page.locator("a[href='/bookings/" + bookingId + "']");

            assertThat(cancelledBookingLink).hasCount(0);
        }
    }

