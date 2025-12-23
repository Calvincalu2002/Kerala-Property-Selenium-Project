package testpkg;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.KpBaseClass;
import pagepkg.KpHomePageClass;

public class KpHomeTestClass extends KpBaseClass{
	
	
	WebDriver driver;
	
	@Test(priority = 1)
	public void verifytitletest() {
//		KpHomePageClass home=new KpHomePageClass();
		String actual="Post your Property - Login | Keralaproperty";
		String title=home.titleverfication();
		Assert.assertEquals(title,actual,"wrong titke");
		
	}
	
	@Test(priority = 2)
	public void textverify() {
//		KpHomePageClass home=new KpHomePageClass();
		boolean res=home.isdisplay();
		Assert.assertTrue(res,"The text is not there");
	}
	
	@Test(priority = 3)
	public void addpropertyclickTest() {
		home.clickaddproperty();
	}

}
