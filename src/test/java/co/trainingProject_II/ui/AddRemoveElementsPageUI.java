package co.trainingProject_II.ui;

import net.serenitybdd.screenplay.targets.Target;

public class AddRemoveElementsPageUI {

    public static final Target ADD_ELEMENT_BUTTON =
            Target.the("Add Element button")
                    .locatedBy("css:button[onclick='addElement()']");

    public static final Target DELETE_BUTTONS =
            Target.the("Delete buttons")
                    .locatedBy("css:#elements button");
}
