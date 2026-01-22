package co.trainingProject_II.tasks;

import co.trainingProject_II.ui.HomePageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class NavigateToAbTesting implements Task {

    public static NavigateToAbTesting now() {
        return instrumented(NavigateToAbTesting.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(

                WaitUntil.the(HomePageUI.PAGE_TITLE, isVisible())
                        .forNoMoreThan(10).seconds(),


                WaitUntil.the(HomePageUI.AB_TESTING_LINK, isVisible())
                        .forNoMoreThan(10).seconds(),

                Click.on(HomePageUI.AB_TESTING_LINK)
        );
    }
}
