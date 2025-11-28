package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
(
		
	features = {"F:\\ONLY AUTOMATION_Eclipse_Downloaded\\BDD_Cucumber_Framework\\src\\test\\resources\\AppFeatures"},
	
	glue = {"Stepdefination","Hooks"},
	
	plugin= {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:","pretty"}
		
		)




public class RunnerClass extends AbstractTestNGCucumberTests
{

}


//Also we can run test suite by using Runner class when we run Runner class there is no @Test annotation in it hence in suite we are not able to see 
//Classes hence we need to add it manually in suit