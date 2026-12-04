package steps;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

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

    @After
    public void teardown() throws InterruptedException {

        if (driver != null) {
            try {
                Thread.sleep(10000);
            } finally {

                driver.quit();

                Assertions.assertNull(
                        ((RemoteWebDriver) driver).getSessionId()
                );

                System.out.println(
                        "Sesion de Chrome cerrada correctamente (driver.quit())"
                );

                driver = null;
            }
        }
    }
}