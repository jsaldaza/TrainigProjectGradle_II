package co.trainingProject_II.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.Tasks;

public class OpenThePage implements Task {

    private final String url;

    public OpenThePage(String url) {
        this.url = url;
    }

    public static OpenThePage at(String url) {
        return Tasks.instrumented(OpenThePage.class, url);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(url)
        );
    }
}
