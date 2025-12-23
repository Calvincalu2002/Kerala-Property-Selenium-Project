package pagepkg;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KpHomePageClass {
	WebDriver driver;
	 
	@FindBy(xpath="/html/body/div[3]/div/div/div[2]/div/div[1]/h2")
	WebElement propertytext;
	
	@FindBy(xpath="/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")
	WebElement addpropbtn;
	WebDriverWait wait;
	
	public KpHomePageClass(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
		wait= new WebDriverWait(driver,Duration.ofSeconds(4));
	}
	
	public String titleverfication() {
		return driver.getTitle();
	}
	
	public boolean isdisplay() {
		wait.until(ExpectedConditions.visibilityOf(addpropbtn));
		return propertytext.isDisplayed();
	}
	
	public void clickaddproperty() {
		addpropbtn.click();
	}
	
	public  String validation() {
		return driver.getCurrentUrl();
	}

}
