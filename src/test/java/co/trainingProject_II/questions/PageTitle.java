package co.trainingProject_II.questions;

import co.trainingProject_II.ui.HomePageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static net.serenitybdd.screenplay.questions.Text.of;

public class PageTitle implements Question<String> {

    public static PageTitle text() {
        return new PageTitle();
    }

    @Override
    public String answeredBy(Actor actor) {
        return of(HomePageUI.PAGE_TITLE).answeredBy(actor);
    }
}
