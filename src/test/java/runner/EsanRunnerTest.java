package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources",
        glue = {"stepDefinitions","hooks"},
        plugin = {"pretty", "html:target/cucumber-esan-report.html"}
)
public class EsanRunnerTest {

}
