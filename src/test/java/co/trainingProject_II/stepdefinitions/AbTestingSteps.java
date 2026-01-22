package co.trainingProject_II.stepdefinitions;

import co.trainingProject_II.questions.AbTestingTitle;
import co.trainingProject_II.tasks.NavigateToAbTesting;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class AbTestingSteps {

    @When("the user navigates to the AB Testing page")
    public void theUserNavigatesToTheAbTestingPage() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(NavigateToAbTesting.now());
    }

    @Then("the experiment title should be displayed")
    public void theExperimentTitleShouldBeDisplayed() {
        OnStage.theActorInTheSpotlight()
                .should(
                        seeThat(AbTestingTitle.text(), containsString("A/B Test"))
                );
    }
}
