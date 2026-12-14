package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MorePlaywrightTest {
    Page page;
    Playwright play;
    Browser br;
    BrowserContext context;



@BeforeMethod
    public void setup(){
    play = Playwright.create();
    br = play.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    context = br.newContext();
    page = context.newPage();
    page.navigate("https://rahulshettyacademy.com/loginpagePractise/");
}
@Test
    public void children_window(){
    Locator blinking_text = page.locator(".blinkingText");
    Page newpage = context.waitForPage(()-> blinking_text.first().click());
    newpage.waitForLoadState();
    String wholetext = newpage.locator("//p[@class = 'im-para red']").textContent();
    String email_id =  wholetext.split("at")[1].split(" ")[0];
    page.getByLabel("Username:").fill(email_id);
    page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("User"));
    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Okay"));
    page.getByRole(AriaRole.CHECKBOX,new Page.GetByRoleOptions().setName("I Agree to the terms and conditions")).
            check(new Locator.CheckOptions().setTimeout(2000));

}


}
