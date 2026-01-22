package co.trainingProject_II.questions;

import co.trainingProject_II.ui.AddRemoveElementsPageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ElementCount {

    public static Question<Integer> displayed() {
        return actor ->
                AddRemoveElementsPageUI.DELETE_BUTTONS.resolveAllFor(actor).size();
    }
}
