package co.trainingProject_II.ui;

import net.serenitybdd.screenplay.targets.Target;

public class AbTestingPageUI {

    public static final Target PAGE_TITLE =
            Target.the("A/B Testing page title")
                    .locatedBy("#content h3");
}
