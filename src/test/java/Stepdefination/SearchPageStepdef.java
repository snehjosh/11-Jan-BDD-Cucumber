package Stepdefination;

import java.util.ArrayList;

import org.testng.Assert;

import Pages.SearchPage;
import QA.Driverfactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchPageStepdef 
{
	SearchPage sp=new SearchPage(Driverfactory.getdriver()); //searchpage class constrctor having driver so need to call it from driver factory class
	
		@When("user seraches {string}")//Macbook
	public void user_seraches(String searchproduct) //Macbook
	{
	  
			sp.enterproductnameinsearch(searchproduct); //Macbook
			sp.clicksearchbutton();
	}

	@Then("User should be able to see {string}, {string} and {string}")//Macbook //macbook air/Macbook pro
	public void user_should_be_able_to_see_and(String ExpectedProduct1, String ExpectedProduct2, String ExpectedProduct3) 
	{
		ArrayList<String>  Products=sp.verifysearchproduct();
		
		String ActualProduct1=Products.get(0);
		String ActualProduct2=Products.get(1);
		String ActualProduct3=Products.get(2);
		
		Assert.assertEquals(ActualProduct1,ExpectedProduct1 );
		Assert.assertEquals(ActualProduct2,ExpectedProduct2 );
		Assert.assertEquals(ActualProduct3,ExpectedProduct3 );
	}
	
}
