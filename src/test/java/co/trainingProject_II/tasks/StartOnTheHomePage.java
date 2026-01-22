package co.trainingProject_II.tasks;

import co.trainingProject_II.ui.HomePageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class StartOnTheHomePage implements Task {

    public static StartOnTheHomePage now() {
        return instrumented(StartOnTheHomePage.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.browserOn().the(HomePageUI.class)
        );
    }
}
