package runnerClass;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/FeatureFiles",
        glue = {"stepDefination","runnerClass", "utils"},
//        tags = "@Smoke or @Regression",
        plugin = {
                "pretty",
                "html:target/CucumberReports/HTMLReport.html"
        },
        monochrome = true
)
public class Runner extends AbstractTestNGCucumberTests {
	@Override
    @org.testng.annotations.DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

}
