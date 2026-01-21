package co.trainingProject_II.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "co.trainingProject_II.stepdefinitions",
                "co.trainingProject_II.hooks"
        },
        plugin = {"pretty"}
)
public class TestRunner {
}
