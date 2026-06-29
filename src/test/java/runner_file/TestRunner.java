package runner_file;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(
		features= "src/test/resources/FeatureFile/Login.feature",
		glue= "step_definition",
plugin= {"pretty"},
		monochrome=true
		)

public class TestRunner extends AbstractTestNGCucumberTests{
	
}

