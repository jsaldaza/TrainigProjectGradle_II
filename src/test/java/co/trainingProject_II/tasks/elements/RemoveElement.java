package co.trainingProject_II.tasks.elements;

import co.trainingProject_II.ui.AddRemoveElementsPageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RemoveElement implements Task {

    public static RemoveElement first() {
        return instrumented(RemoveElement.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(AddRemoveElementsPageUI.DELETE_BUTTONS.resolveAllFor(actor).get(0))
        );
    }
}
