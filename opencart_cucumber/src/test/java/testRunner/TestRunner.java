package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
					//features= {".//Features/"},
					//features= {".//Features/Login.feature"},
					//features= {".//Features/Registration.feature"},
		
					 //features= {".//Features/LoginDDTExcel.feature"},
					features= {".//Features/Login.feature",".//Features/Registration.feature"},
					//features= {"@target/rerun.txt"},
					glue={"stepDefinitions","hooks"},
					plugin= {
								"pretty", "html:reports/myreport.html",   
								"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
								"rerun:target/rerun.txt",
							
							},
							
					dryRun=false,    // checks mapping between scenario steps and step definition methods if dryRun =false it will run stepdefinition file but if dryRun=true it will not do the execution just check all scenarios which is created in feature.file for those senarios all methods are created in step definition file or not if any method not created it will give in console 
					monochrome=true,    // to avoid junk characters in output
					publish=true   // to publish report in cucumber server for ex: if i need to share my report to my team member then i will use publish=true it will provide me the server url in the cosole where cucumber report is saved i can share same with the team to view report
					//tags="@sanity"  // this will execute scenarios tagged with @sanity /Tag cocept is same as grouping concept in testNG
					//tags="@regression"
					//tags="@sanity and @regression" //Scenarios tagged with both @sanity and @regression
					//tags="@sanity and not @regression" //Scenarios tagged with @sanity but not tagged with @regression
					//tags="@sanity or @regression" //Scenarios tagged with either @sanity or @regression
		)
public class TestRunner {

}


