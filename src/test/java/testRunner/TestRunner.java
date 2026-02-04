package testRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C://Users//parth//IdeaProjects//CucumberJava//Features//OrangeHRMLogin.feature",
glue="stepDefenitions")

public class TestRunner {
}
