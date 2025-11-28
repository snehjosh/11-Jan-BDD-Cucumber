package Pages;
//POM classes depends on how many feature files
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//POM Class
public class Homepage 
{
WebDriver driver;   //instance variable -we can use anywhere inside class
	//1. Instance variables/ Data members should be declared  with access level private by using @Findby Annotation
	
	@FindBy(xpath="//span[text()='Shopping Cart']") private WebElement shoppingcart; //driver.findelement(xpath=""//span[text()='Shopping Cart']");
	@FindBy(xpath="//a[text()='iPhone']") private WebElement Iphone; 
	@FindBy(xpath="//a[text()='Apple']") private WebElement Brandname;
	@FindBy(xpath="//span[text()='My Account']") private WebElement MyAcc;
	@FindBy(xpath="//a[text()='Login']") private WebElement Loginoption;
	@FindBy(xpath="//input[@name='email']") private WebElement Emailadd;
	@FindBy(xpath="//input[@name='password']") private WebElement Password;
	@FindBy(xpath="//input[@class='btn btn-primary']") private WebElement Loginbutton;
	@FindBy(xpath="//h2") private WebElement MyAccountpage;
	
	
	//2. Initialize within a constructor with access level public using PageFactory Class  
	
	public Homepage(WebDriver driver)  //local variable we can declare it on class level
	{
		this.driver =driver;     //whatever info will come into driver we can store it in driver(instance variable)
		                         //and to access that variable we can use this.driver (Current class information) so that we can use it in method of class
		PageFactory.initElements(driver, this);
		//initelement(static) method using this keyword and use driver and convert current class instance variable into driver.findelement(address of element) 
	}
	  //3. Utilize within a method with access level public
	  
public String  gettitleOfpage()
{
	String Title=driver.getTitle(); //Your Store
	return Title; //Your Store
}
	
	
public boolean verifyShoppingcart()
{
	boolean Icon=shoppingcart.isDisplayed(); //true
	return Icon; //true
}

public void clickIphone()
{
	Iphone.click();
}

public String getBrandname()
{
	String brand=Brandname.getText(); //Apple
	return brand; //Apple
}

public void clickMyAccount()
{
	MyAcc.click();
}

public void clickLoginoption()
{
	Loginoption.click();
}

public void EnterEmailaddress(String emailaddress) //XYZs1234@gmail.com
{
	Emailadd.sendKeys(emailaddress); //XYZs1234@gmail.com
}

public void EnterPassword(String password) //Isha@1234
{
	Password.sendKeys(password); //Isha@1234
}

public void clickLoginbutton()
{
	Loginbutton.click();
}

public String verifyMyAccountPage()
{
	String Text=MyAccountpage.getText(); //My Account
	return Text; //My Account
}









	
	
}
