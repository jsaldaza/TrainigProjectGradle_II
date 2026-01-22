package co.trainingProject_II.stepdefinitions;

import co.trainingProject_II.questions.PageTitle;
import co.trainingProject_II.tasks.StartOnTheHomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class HomePageSteps {

    @Given("the user opens the home page")
    public void theUserOpensTheHomePage() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(StartOnTheHomePage.now());
    }

    @Then("the page title should contain {string}")
    public void thePageTitleShouldContain(String expectedText) {
        OnStage.theActorInTheSpotlight()
                .should(
                        seeThat(PageTitle.text(), containsString(expectedText))
                );
    }
}
