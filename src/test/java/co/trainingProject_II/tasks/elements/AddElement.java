package co.trainingProject_II.tasks.elements;

import co.trainingProject_II.ui.AddRemoveElementsPageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AddElement implements Task {

    public static AddElement once() {
        return instrumented(AddElement.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(AddRemoveElementsPageUI.ADD_ELEMENT_BUTTON)
        );
    }
}
