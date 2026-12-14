package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginClass {
    Page page;
    String base_url;
    String username;
    String passwrd;
    public LoginClass(Page page, String base_url, String username, String passwrd) {
        this.page = page;
        this.base_url = base_url;
        this.username = username;
        this.passwrd = passwrd;
    }
    public void Loginpage() {
        page.navigate(base_url);
        page.getByLabel("Email").fill(username);
        page.getByLabel("Password").fill(passwrd);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in")).
                click(new Locator.ClickOptions().setTimeout(4000));
        System.out.println(page.title());
        assertThat( page.getByText("Discover & Book")).isVisible();

    }
}
