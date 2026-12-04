package steps;

import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Objects;

public class GlobalSteps {

    WebDriver driver;

    @Before
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().deleteAllCookies();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        String url = Objects.requireNonNull(
                getClass().getResource("/login_acmebank.html")
        ).toExternalForm();

        driver.get(url);
    }
    @io.cucumber.java.After
    public void teardown() throws InterruptedException {
        if (driver != null) {
            try {
                Thread.sleep(10000);
            } finally {
                driver.quit();
            }
        }
    }
}