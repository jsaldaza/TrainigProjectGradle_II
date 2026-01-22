package co.trainingProject_II.stepdefinitions.elements;

import co.trainingProject_II.questions.ElementCount;
import co.trainingProject_II.tasks.elements.AddElement;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class AddRemoveElementsSteps {

    @When("the user adds an element")
    public void theUserAddsAnElement() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(
                        AddElement.once()
                );
    }

    @Then("one delete button should be displayed")
    public void oneDeleteButtonShouldBeDisplayed() {
        OnStage.theActorInTheSpotlight()
                .should(
                        seeThat(ElementCount.displayed(), equalTo(1))
                );
    }
}
