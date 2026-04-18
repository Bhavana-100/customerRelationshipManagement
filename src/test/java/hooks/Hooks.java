package hooks;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseTest {

    @Before
    public void setup() {

        setDriver(new ChromeDriver());

        getDriver().manage().window().maximize();

        getDriver().manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        System.out.println("HOOK STARTED");
    }

    @After
    public void tearDown() {

        if (getDriver() != null) {
            getDriver().quit();
        }
    }
}