package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KpPageClass {

	WebDriver driver;
	@FindBy(xpath="//*[@id=\"ulogin\"]")
	WebElement kpEmail;
	
	@FindBy(xpath="//*[@id=\"upass\"]")
	WebElement kpPass;
	
	@FindBy(xpath="//*[@id=\"sub_logbtn\"]")
	WebElement kpLoginbtn;
	
	public KpPageClass(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setVal(String email,String password) {
		kpEmail.sendKeys(email);
		kpPass.sendKeys(password);
	}
	
	public void click() {
		kpLoginbtn.click();
	}
	
	
	
	
}
