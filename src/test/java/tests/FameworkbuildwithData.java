package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.EventsPage;
import pages.LoginClass;
import pages.ManageAdminEvents;
import utils.DataProviderevents;

import java.io.IOException;
import java.util.HashMap;

public class FameworkbuildwithData extends TestBase{

    @DataProvider(name="eventdata")
    public Object[][] eventdata() throws IOException {
        return DataProviderevents.JsontoHashmap("/src/test/resources/EventData.json");

    }


    @Test(dataProvider = "eventdata" ,description= "creation of an event", groups = {"smoke"})
    public void creation_of_events(HashMap<String, String> data){
        ManageAdminEvents adminpage = new ManageAdminEvents(page);
        LoginClass loginclass = new LoginClass(page,url,username,passwrd);
        EventsPage events = new EventsPage(page);

        loginclass.Loginpage();
        // assertThat(page).hasTitle("EventHub — Discover & Book Events");
        adminpage.Admin_goto();
        adminpage.Create_event(data.get("description"),data.get("category"),data.get("city"),data.get("venue"),
                data.get("event_data_time"),data.get("price"), data.get("total_seats"));

        events.Go_to_events();
        events.Go_to_particularevents(adminpage.getTitle());
        events.book_the_event(data.get("name"), data.get("email"), data.get("phone_number"));
        events.Get_seat_countandcompare(adminpage.getTitle());

    }

}
