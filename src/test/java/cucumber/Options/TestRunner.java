package cucumber.Options;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;

import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(features="src/test/java/features",glue= {"stepDefinitions"},
plugin= {"json","json:target/jsonReports/jason-report.json"})

public class TestRunner {

	public TestRunner() {
		// TODO Auto-generated constructor stub
	}

}
