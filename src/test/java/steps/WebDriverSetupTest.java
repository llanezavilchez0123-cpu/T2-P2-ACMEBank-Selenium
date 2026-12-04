package steps;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WebDriverSetupTest {

    @Test
    void shouldOpenLoginPage() throws InterruptedException {

        GlobalSteps global = new GlobalSteps();

        try {
            global.setup();

            assertEquals(
                    "ACME Bank - Login",
                    global.driver.getTitle()
            );

            Thread.sleep(10000);

        } finally {
            if (global.driver != null) {
                global.driver.quit();
            }
        }
    }
}