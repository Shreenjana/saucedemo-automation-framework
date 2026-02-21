import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

    @CucumberOptions(
            features = "src/test/java/features",
            glue = {"steps", "utils"},
            plugin = {"pretty", "html:target/cucumber-report.html"},
            monochrome = true,
            tags="@negativeScenario"
    )
    public class TestRunner extends AbstractTestNGCucumberTests {
    }

