package co.trainingProject_II.ui;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;

@DefaultUrl("https://the-internet.herokuapp.com/")
public class HomePageUI extends PageObject {

    public static final Target PAGE_TITLE =
            Target.the("home page title")
                    .locatedBy("#content h1");

    public static final Target AB_TESTING_LINK =
            Target.the("A/B Testing link")
                    .locatedBy("css:a[href='/abtest']");
    public static final Target ADD_REMOVE_ELEMENTS_LINK =
            Target.the("Add/Remove Elements link")
                    .locatedBy("css:a[href='/add_remove_elements/']");

}
