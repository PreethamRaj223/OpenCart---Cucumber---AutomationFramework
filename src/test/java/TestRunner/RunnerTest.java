package TestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features= "src/test/resources/features/LoginAndInvalid.feature", 
glue= {"StepDefinitionsForECom"},
monochrome=true,
plugin={"pretty","html:target/HtmlReports/Report.html"})
public class RunnerTest {

}
