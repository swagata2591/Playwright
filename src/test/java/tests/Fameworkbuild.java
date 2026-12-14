package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.Test;
import pages.EventsPage;
import pages.LoginClass;
import pages.ManageAdminEvents;

import java.security.SecureRandom;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Fameworkbuild extends TestBase{


    @Test(description= "creation of an event")
    public void creation_of_events(){
        ManageAdminEvents adminpage = new ManageAdminEvents(page);
        LoginClass loginclass = new LoginClass(page,url,username,passwrd);
        EventsPage events = new EventsPage(page);

        loginclass.Loginpage();
        // assertThat(page).hasTitle("EventHub — Discover & Book Events");
        adminpage.Admin_goto();
        adminpage.Create_event("Practice testing","Workshop","Kolkata","Saltlake",
                "2027-12-30T01:03","250", "25");

        events.Go_to_events();
        events.Go_to_particularevents(adminpage.getTitle());
        events.book_the_event("Company", "abc@gmail.com", "4578900567");
        events.Get_seat_countandcompare(adminpage.getTitle());

    }

}
