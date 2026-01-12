package myTestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		//features = "features",
		//features = "features/Tagging.feature",
		features = "features/Hooks.feature",
		glue = "step_definition",
		//dryRun = true,
		plugin = {
				        "pretty",
					    "html:target/cucumber-report.html",
					    "json:target/cucumber.json"
					},
		monochrome = true
		//tags = "@SanityTest and @End2End"
		//tags = "(@SanityTest or @End2End) and not @Regression"
		)
public class TestRunner {
	
}
