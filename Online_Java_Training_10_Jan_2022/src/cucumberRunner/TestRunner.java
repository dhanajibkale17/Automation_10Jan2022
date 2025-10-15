package cucumberRunner;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(
		
		features = "cucumberFeatures\\loginPage.feature", 
		glue = { "cucumberStepDefinitions" }, 
		tags = {"@tag1" },
		plugin = { "pretty", "json:target/cucumber-reports/testReports.json"},
		//plugin = { "pretty","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" },
		dryRun = false, monochrome = true)

public class TestRunner {

}
