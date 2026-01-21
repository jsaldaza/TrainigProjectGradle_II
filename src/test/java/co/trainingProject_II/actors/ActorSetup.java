package co.trainingProject_II.actors;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class ActorSetup {

    public static Actor juan() {
        OnStage.setTheStage(new OnlineCast());
        return OnStage.theActorCalled("Juan");
    }
}
