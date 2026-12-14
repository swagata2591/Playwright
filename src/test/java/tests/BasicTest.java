//package tests;
//
//import com.microsoft.playwright.*;
//import com.microsoft.playwright.assertions.LocatorAssertions;
//import com.microsoft.playwright.options.AriaRole;
//import org.testng.Assert;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Test;
//
//import java.security.SecureRandom;
//
//import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
//
//public class BasicTest {
//    Page page;
//    Playwright play;
//    Browser br;
//    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
//    private static final SecureRandom RANDOM = new SecureRandom();
//    private String title = RANDOM.ints(8, 0, ALPHABET.length()).mapToObj(i -> String.valueOf(ALPHABET.charAt(i)))
//            .collect(java.util.stream.Collectors.joining());
//    String no_of_seats;
//
//    @BeforeMethod
//    public void setup(){
//         play = Playwright.create();
//         br =play.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
//         page = br.newPage();
//         page.navigate("https://eventhub.rahulshettyacademy.com/login");
//        page.getByLabel("Email").fill("rahulshetty1@yahoo.com");
//        page.getByLabel("Password").fill("Magiclife1!");
//        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in")).click();
//    }
//
//    @Test
//    public void DemoTest1(){
//
//        System.out.println(page.title());
//       // assertThat(page).hasTitle("EventHub — Discover & Book Events");
//        assertThat( page.getByText("Discover & Book")).isVisible();
//        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
//        System.out.println("QA"+title);
//        page.locator("#event-title-input").fill("QA"+""+title);
//        page.locator("//textarea[@placeholder='Describe the event…']").fill("Practice testing");
//        page.locator("#category").selectOption("Workshop");
//        page.getByLabel("City").fill("Kolkata");
//        page.getByLabel("Venue").fill("Saltlake");
//        page.getByLabel("Event Date & Time").fill("2026-12-30T01:03");
//       // page.waitForTimeout(3000);
//        page.getByLabel("Price ($)").fill("250",new Locator.FillOptions().setTimeout(3000));
//        page.getByLabel("Total Seats").fill("25");
//        page.locator("#add-event-btn").click();
//        assertThat(page.getByText("Event Created")).isVisible();
//
//
//    }
//    @Test
//    public void DemoTest2(){
//
//
//        // page.waitForTimeout(3000);
//
//        no_of_seats = target_card.getByText("seats").innerText();
//        System.out.println(no_of_seats);
//        target_card.getByText("Book Now").click();
//        page.locator("#customerName").fill("Company");
//        page.locator("#customer-email").fill("abc@gmail.com");
//        page.getByLabel("phone").fill("4578900567", new Locator.FillOptions().setTimeout(1000));
//        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
//        assertThat(page.getByText("Your tickets are reserved.")).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(1000));
//        String booking_ref = page.locator(".booking-ref").innerText();
//        page.locator("#nav-bookings").click();
//        Locator booking_card = page.locator(".booking-ref");
//        Locator target_book_card = booking_card.filter(new Locator.FilterOptions().setHasText(booking_ref));
//        assertThat(target_book_card).isVisible();
//
//    }
//    @Test
//    public void seatcount(){
//        page.locator("#nav-events").click();
//        Locator event_card_afterbook = page.getByTestId("event-card");
//        System.out.println(event_card_afterbook);
//         page.waitForTimeout(2000);
//        Locator target_card_afterbook = event_card_afterbook.filter(new Locator.FilterOptions().setHasText("QA"+title));
//        assertThat(target_card_afterbook).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
//        String no_of_seats_afterbook = target_card_afterbook.getByText("seats").innerText();
//        //System.out.println("Number seats after book"+no_of_seats_afterbook);
//        // compare seats
//        int seat_beforebook = Integer.parseInt(no_of_seats.split(" ")[0]);
//        System.out.println("seats before book"+seat_beforebook);
//        int seat_afterbook = Integer.parseInt(no_of_seats_afterbook.split(" ")[0]);
//        System.out.println("seats after book"+seat_afterbook);
//        Assert.assertTrue(seat_beforebook > seat_afterbook);
//
//    }
//}
