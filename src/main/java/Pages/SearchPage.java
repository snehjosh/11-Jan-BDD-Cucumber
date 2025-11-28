package Pages;
//POM class
import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage 
{
WebDriver driver;
	//1. Instance variables/ Data members should be declared  with access level private by using @Findby Annotation
	
	@FindBy(xpath="//input[@name='search']")private WebElement Searchfield; //driver.findElement(By.xpath("("//input[@name='search']"));
	@FindBy(xpath="//button[@class='btn btn-default btn-lg']") private WebElement Searchbtn;//driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']"))
	@FindBy(xpath="//a[text()='MacBook']")private WebElement MB; //driver.findElement(By.xpath("//a[text()='MacBook']"));
	@FindBy(xpath="//a[text()='MacBook Air']")private WebElement MBA;//driver.findElement(By.xpath("//a[text()='MacBook Air']"));
	@FindBy(xpath="//a[text()='MacBook Pro']")private WebElement MCP;//driver.findElement(By.xpath("//a[text()='MacBook Pro']"));
	
	//2. Initialize within a constructor with access level public using PageFactory Class 
	
	public SearchPage(WebDriver driver)
	{
		this.driver =driver;
		PageFactory.initElements(driver, this); //using driver and this we can conver 1st step into driver.findelemnt()
	}
	
	
	//3. Utilize within a method with access level public
	public void enterproductnameinsearch(String productname)//Macbook
	{
		Searchfield.sendKeys(productname);//Macbook
	}
	
	public void clicksearchbutton()
	{
		Searchbtn.click();
	}
	
	public ArrayList<String> verifysearchproduct()
	{
		String product1=MB.getText(); //Macbook
		String product2=MBA.getText(); //MacBook Air
		String product3=MCP.getText(); //MacBook Pro
		
		ArrayList<String>al=new ArrayList<String>();
		
		al.add(product1);
		al.add(product2);
		al.add(product3);
		
		return al;////Macbook //macbook air/Macbook pro
}
	
	
	
	
	
	
}
