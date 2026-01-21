package co.trainingProject_II.hooks;

import io.github.bonigarcia.wdm.WebDriverManager;
import co.trainingProject_II.actors.ActorSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hooks {

    private WebDriver driver;

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        OnStage.theActorCalled("Juan")
                .can(BrowseTheWeb.with(driver));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
