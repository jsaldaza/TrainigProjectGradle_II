package co.trainingProject_II.questions;

import co.trainingProject_II.ui.HomePageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PageTitle implements Question<String> {

    public static PageTitle text() {
        return new PageTitle();
    }

    @Override
    public String answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(HomePageUI.PAGE_TITLE, isVisible())
                        .forNoMoreThan(10).seconds()
        );
        return Text.of(HomePageUI.PAGE_TITLE).answeredBy(actor);
    }
}
