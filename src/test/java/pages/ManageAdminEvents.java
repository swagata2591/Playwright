package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.security.SecureRandom;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ManageAdminEvents {
    Page page;
    static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
    static final SecureRandom RANDOM = new SecureRandom();
    private static String title = "QA"+" "+RANDOM.ints(8, 0, ALPHABET.length()).mapToObj(i -> String.valueOf(ALPHABET.charAt(i)))
            .collect(java.util.stream.Collectors.joining());

    public ManageAdminEvents(Page page) {
        this.page = page;
    }
    public String getTitle() {
        return title;
    }

    public void Admin_goto(){
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
    }
    public void Create_event(String desc, String category, String city, String venue, String date,
             String price, String total_seats ){
        System.out.println(title);
        page.locator("#event-title-input").fill(title);
        page.locator("//textarea[@placeholder='Describe the event…']").fill(desc);
        page.locator("#category").selectOption(category);
        page.getByLabel("City").fill(city);
        page.getByLabel("Venue").fill(venue);
        page.getByLabel("Event Date & Time").fill(date);
        // page.waitForTimeout(3000);
        page.getByLabel("Price ($)").fill(price,new Locator.FillOptions().setTimeout(3000));
        page.getByLabel("Total Seats").fill(total_seats);
        page.locator("#add-event-btn").click();
        assertThat(page.getByText("Event Created")).isVisible();
    }
}
