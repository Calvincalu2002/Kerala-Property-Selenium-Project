package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.KpBaseClass;
import pagepkg.KpHomePageClass;

public class KpTestClass extends KpBaseClass {
	
	
	@Test(priority = 1)
	public void setvaluesTest() {
		ob.setVal("calvin@gmail.com", "12345678");
	}
	
	@Test(priority = 2)
	public void clickTest() {
		ob.click();
	}
	
	
}
