package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.KpAddPropertyPage;
import pagepkg.KpHomePageClass;
import pagepkg.KpPageClass;

public class KpBaseClass {
	public static WebDriver driver;
	public static KpPageClass ob;
	public static KpHomePageClass home;
	public static KpAddPropertyPage addprop;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://keralaproperty.in/member/login/");
	}
	
	@BeforeMethod
	public void objcall() {
		ob=new KpPageClass(driver);
		home=new KpHomePageClass(driver);
		addprop=new KpAddPropertyPage(driver);
	}
}
