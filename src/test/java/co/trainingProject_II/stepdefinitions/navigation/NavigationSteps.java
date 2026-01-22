package co.trainingProject_II.stepdefinitions.navigation;

import co.trainingProject_II.tasks.navigation.NavigateToSection;
import co.trainingProject_II.ui.HomePageUI;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

public class NavigationSteps {

    @When("the user navigates to Add Remove Elements page")
    public void theUserNavigatesToAddRemoveElementsPage() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(
                        NavigateToSection.using(HomePageUI.ADD_REMOVE_ELEMENTS_LINK)
                );
    }
}
