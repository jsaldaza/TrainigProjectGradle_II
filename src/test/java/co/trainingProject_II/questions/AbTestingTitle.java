package co.trainingProject_II.questions;

import co.trainingProject_II.ui.AbTestingPageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbTestingTitle {

    public static Question<String> text() {
        return actor -> {
            actor.attemptsTo(
                    WaitUntil.the(AbTestingPageUI.PAGE_TITLE, isVisible())
                            .forNoMoreThan(10).seconds()
            );
            return Text.of(AbTestingPageUI.PAGE_TITLE).answeredBy(actor);
        };
    }
}
