package tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestBase {
    Page page;
    Playwright play;
    Browser br;
    String url;
    String username;
    String passwrd;

    @BeforeMethod(alwaysRun = true)
    public void setup() throws IOException {
        play = Playwright.create();
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        prop.load(fis);
        //to run through maven mvn test -PRegression -Dbrowser = chrome
        String browsername = System.getProperty("browser")!=null ? System.getProperty("browser"):prop.getProperty("browser");
      //  String browsername = prop.getProperty("browser");
        if("firefox".equals(browsername)){
            br = play.firefox().launch();

        }else if("safari".equals(browsername)) {
            br = play.webkit().launch();

        }else {
          //  br =play.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            br = play.chromium().launch();
        }

        page = br.newPage();
         url = prop.getProperty("qa_url");
         username = prop.getProperty("user_name");
         passwrd = prop.getProperty("password");
      //  page.navigate(url);

    }
}
