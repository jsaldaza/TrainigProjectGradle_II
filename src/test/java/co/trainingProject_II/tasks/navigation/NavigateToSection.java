package co.trainingProject_II.tasks.navigation;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class NavigateToSection implements Task {

    private final Target sectionLink;

    public NavigateToSection(Target sectionLink) {
        this.sectionLink = sectionLink;
    }

    public static NavigateToSection using(Target sectionLink) {
        return instrumented(NavigateToSection.class, sectionLink);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(sectionLink, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(sectionLink)
        );
    }
}
