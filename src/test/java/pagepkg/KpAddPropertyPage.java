package pagepkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KpAddPropertyPage {

	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath="//*[@id=\"proptype\"]")
	WebElement propertyforDrop;
	
	@FindBy(xpath="//*[@id=\"listtype\"]")
	WebElement listingplandrop;
	
	@FindBy(xpath="//*[@id=\"proplabel\"]")
	WebElement proplabel;
	
	@FindBy(xpath="//*[@id=\"propcategory\"]")
	WebElement categorydrop;
	
	@FindBy(xpath="//*[@id=\"propcost\"]")
	WebElement pricedrop;
	
	@FindBy(xpath="//*[@id=\"propbeds\"]")
	WebElement bednum;
	
	@FindBy(xpath="//*[@id=\"propbaths\"]")
	WebElement bathnum;
	
	@FindBy(xpath="//*[@id=\"district\"]")
	WebElement districtdrop;
	
	@FindBy(xpath="/html/body/div[3]/div/div/div[2]/form/div[6]/div[2]/div[1]/span/select")
	WebElement locationdrop;
	
	@FindBy(xpath = "//*[@id='frm_property']/div[9]/div/div/iframe")
	WebElement summaryIframe;
	
	@FindBy(xpath = "//*[contains(@class,'form-control textarea wysihtml5-editor')]")
	WebElement summaryBody;
	
	
	@FindBy(xpath="//*[@id=\"introlabel\"]")
	WebElement titletext;
	
	@FindBy(xpath="//*[@id=\"propaddress\"]")
	WebElement addrtext;
	
	@FindBy(xpath = "//*[@id=\"userfile\"]")
	WebElement fileupload;
	
	public KpAddPropertyPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
		wait=new  WebDriverWait(driver, Duration.ofSeconds(3));
	}
	
	public void dropdownfill() {
		Select propertyfor=new Select(propertyforDrop);
		propertyfor.selectByIndex(1);
		
		Select listingplan=new Select(listingplandrop);
		listingplan.selectByIndex(1);
		
		Select category=new Select(categorydrop);
		category.selectByIndex(3);
		
		Select district=new Select(districtdrop);
		district.selectByIndex(2);
		
		wait.until(ExpectedConditions.visibilityOf(locationdrop));
		Select location=new Select(locationdrop);
		location.selectByIndex(2);
		
		
	}
	
	public void fill(String label, String price, String bedsnum, String bathsnum, String summary, String title,String address,String file) {
	    proplabel.sendKeys(label);
	    pricedrop.sendKeys(price);
	    bednum.sendKeys(bedsnum);
	    bathnum.sendKeys(bathsnum);

	    
	    driver.switchTo().frame(summaryIframe);
	    WebElement body = driver.findElement(By.xpath("/html/body"));
	    body.click();
	    body.clear();
	    body.sendKeys(summary);
	    driver.switchTo().defaultContent();

	    titletext.sendKeys(title);
	    addrtext.sendKeys(address);
	    fileupload.sendKeys(file);
	    
	}
	
	public int selectcount() {
		return driver.findElements(By.tagName("select")).size();
	}
	

	
	public void printAllDropdownDetails() {

	    List<WebElement> dropdowns = driver.findElements(By.tagName("select"));

	    for (WebElement drop : dropdowns) {

	        String dropName = drop.getAttribute("name");
	        if (dropName == null || dropName.isEmpty()) {
	            dropName = drop.getAttribute("id");
	        }

	        System.out.println("Dropdown Name: " + dropName);

	        Select s = new Select(drop);

	        System.out.println("Option Count: " + s.getOptions().size());

	        for (WebElement option : s.getOptions()) {
	            System.out.println(" - " + option.getText());
	        }

	        System.out.println("----------------------------------------");
	    }
	}


	


	
	
}
