package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EventsPage {
    Page page;
    String no_of_seats;
    Locator target_card;
    public EventsPage(Page page) {
        this.page = page;
    }
    public void Go_to_events(){
        page.locator("#nav-events").click();
    }
    public void Go_to_particularevents(String title){
        Locator event_card = page.getByTestId("event-card");
        System.out.println(event_card);
        target_card = event_card.filter(new Locator.FilterOptions().setHasText(title));
        assertThat(target_card).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
    }
    public void book_the_event(String custname, String email, String phnum){
        no_of_seats = target_card.getByText("seats").innerText();
        System.out.println(no_of_seats);
        target_card.getByText("Book Now").click();
        page.locator("#customerName").fill(custname);
        page.locator("#customer-email").fill(email);
        page.getByLabel("phone").fill(phnum, new Locator.FillOptions().setTimeout(1000));
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
        assertThat(page.getByText("Your tickets are reserved.")).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(1000));
        String booking_ref = page.locator(".booking-ref").innerText();
        page.locator("#nav-bookings").click();
        Locator booking_card = page.locator(".booking-ref");
        Locator target_book_card = booking_card.filter(new Locator.FilterOptions().setHasText(booking_ref));
        assertThat(target_book_card).isVisible();
    }
    public void Get_seat_countandcompare(String title){
        page.locator("#nav-events").click();
        Locator event_card_afterbook = page.getByTestId("event-card");
        System.out.println(event_card_afterbook);
         page.waitForTimeout(2000);
        Locator target_card_afterbook = event_card_afterbook.filter(new Locator.FilterOptions().setHasText(title));
        assertThat(target_card_afterbook).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
        String no_of_seats_afterbook = target_card_afterbook.getByText("seats").innerText();

        // compare seats
        int seat_beforebook = Integer.parseInt(no_of_seats.split(" ")[0]);
        System.out.println("seats before book"+seat_beforebook);
        int seat_afterbook = Integer.parseInt(no_of_seats_afterbook.split(" ")[0]);
        System.out.println("seats after book"+seat_afterbook);
        Assert.assertTrue(seat_beforebook > seat_afterbook);

    }
}
