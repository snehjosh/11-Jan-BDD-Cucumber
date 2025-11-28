package QA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Driverfactory
{
//if browser(chrome/firefox) once open then information will remove that's why we make it as static so that those values becomes as it is 
	static WebDriver driver;          //we used driver object throughout the class by making it as instance variable
	
	public WebDriver initBrowser(String Browsername)
	{
		
		if(Browsername.equals("Chrome"))
		{
			 driver=new ChromeDriver();
		}
		else if(Browsername.equals("Firfox"))
		{
			driver=new FirefoxDriver();
		}
		
		return driver;  //we need driver object that' why we return it whose return type is webdriver
	}
	
	//To close browser we only need driver not initbrowser >initbrowser perform action on browser->minimize/maximize/size get
//also we need to call this methods anywhere so always we need to create object so that we are making it as static so that there is no need of object
	public static WebDriver getdriver()   //To close driver also to perform Actions we use driver
	{
		return driver;
	}
	
	
	
	
}
