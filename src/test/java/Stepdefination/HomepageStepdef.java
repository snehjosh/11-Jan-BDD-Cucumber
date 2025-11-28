package Stepdefination;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import Pages.Homepage;
import QA.Driverfactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomepageStepdef 
{

	Homepage hp=new Homepage(Driverfactory.getdriver());  //constructor needs driver object that we are getting from driverfactory class
	
	@Given("user is at homepage")
	public void user_is_at_homepage() 
	{
	  WebDriver driver=Driverfactory.getdriver(); //return driver object
	  driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
	}

	@Then("page title should contain {string}") //Your Store
	public void page_title_should_contain(String ExpectedTitle) 
	{
	    String ActualTitle=hp.gettitleOfpage(); //Your Store
	    Assert.assertEquals(ActualTitle,ExpectedTitle );
	}

	@Then("shopping cart icon should be displayed")
	public void shopping_cart_icon_should_be_displayed() 
	{
	  boolean icon=hp.verifyShoppingcart(); //true
	  Assert.assertTrue(icon);
	}

	@When("user clicks on iphone")
	public void user_clicks_on_iphone() 
	{
	    hp.clickIphone();
	}

	@Then("User should able to see brandname {string}") //Apple
	public void user_should_able_to_see_brandname(String ExpectedBrandname) 
	{
	   String ActualBrandname= hp.getBrandname();
	   Assert.assertEquals(ActualBrandname,ExpectedBrandname );
	}

	@When("User click on My Account dropdown")
	public void user_click_on_my_account_dropdown() 
	{
	  hp.clickMyAccount();
	}

	@When("user click on Login option")
	public void user_click_on_login_option() 
	{
	    hp.clickLoginoption();
	}

	@When("User enters {string} and {string}")             
	public void user_enters_and(String EM, String PSW) throws InterruptedException 
	{
	 hp.EnterEmailaddress(EM); //XYZs1234@gmail.com
	 
	 Thread.sleep(2000);
	 
	 hp.EnterPassword(PSW); //Isha@1234
	}

	
	
	@When("user clicks login button")
	public void user_clicks_login_button() 
	{
	   hp.clickLoginbutton();
	}

	@Then("user should be redirected to {string} page")//My Account
	public void user_should_be_redirected_to_page(String ExpectedPage) throws InterruptedException 
	{
		Thread.sleep(2000);
	   String ActualPage=hp.verifyMyAccountPage();
	   Assert.assertEquals(ActualPage,ExpectedPage );
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
