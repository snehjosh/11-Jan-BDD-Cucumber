package Hooks;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.v135.page.model.Screenshot;

import QA.Driverfactory;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class AppHooks 
{

	Driverfactory df;  //make local variable as instance here
	WebDriver driver;
	
	@Before
	public void LaunchBrowser() throws IOException
	{
		
		FileInputStream file=new FileInputStream("F:\\ONLY AUTOMATION_Eclipse_Downloaded\\BDD_Cucumber_Framework\\src\\test\\resources\\config.properties");
		
		Properties prop=new Properties();
		
		prop.load(file);  //load is non static method it will go into file object where proprties file path stored
		
	String	BN=prop.getProperty("Browser"); //Chrome ////getproperty method is non static method hence to call it objectname.methodname
		
		//now we are giving this chrome value in Deriver factory to open browser for tht we need to create object of driver factory class
	df=new Driverfactory();
	
	 driver =df.initBrowser(BN); //chrome  //this method returns driver hence we are storing it into driver 
		
		driver.manage().window().maximize();
		
	}
	
	@After
	public void teardown()   //teardown method use to close driver
	{
		driver.quit();
	}
	
/*	@AfterStep
	public void postAction(Scenario sc)
	{
		
		byte[] Screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
		
		sc.attach(Screenshot,"image/png" , Screenshot.toString());
	}*/
	
	//to cature the screenshot of every scenario we need to add one hook that is @AfterStep
	//we can type cast screenshot into driver and by using getscreenshot as method in which we give output type here we are giving byte(for networking)
	//screenshot captured in byte format so it's return type byte array
	//now we call attach method of scenario class and create object of scenario class(sc) in which we give parameter as Objectname(screenshot) /
	//in which type and format(image/png") and Byte format screenhot (to String give name to screenshot)
	
	@AfterStep
	public void postAction(Scenario sc)
	{
		if(sc.isFailed())
		{
			
		
		byte[] Screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
		
		sc.attach(Screenshot,"image/png" , Screenshot.toString());
	
		}
}
}