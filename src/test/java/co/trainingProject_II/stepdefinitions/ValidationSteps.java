package co.trainingProject_II.stepdefinitions;

import co.trainingProject_II.questions.PageTitle;
import io.cucumber.java.en.Then;

import static co.trainingProject_II.actors.ActorSetup.juan;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class ValidationSteps {

    @Then("the page title should be displayed")
    public void thePageTitleShouldBeDisplayed() {
        juan().should(
                seeThat(
                        PageTitle.text(),
                        containsString("Welcome")
                )
        );
    }
}
