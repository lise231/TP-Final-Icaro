package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features/", // Ruta a los archivos .feature
        glue = {"steps", "util"}, // Paquete donde están las Step Definitions
        //tags = "@solo",
        plugin = {"pretty", "html:target/cucumber-reports/cucumber-html-report.html"},
        monochrome = true

)
public class TestRunner extends AbstractTestNGCucumberTests {

    // Opcional: Para ejecutar escenarios en paralelo con TestNG
    @Override
    @DataProvider /*(parallel = true)*/
    public Object[][] scenarios() {
        return super.scenarios();
    }
}