package testpkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import basepkg.KpBaseClass;

public class KpAddPropertyTest extends KpBaseClass {
	 WebDriver driver;
	 
	 @Test(priority = 1)
	 public void dropfilltest() {
		 addprop.dropdownfill();
	 }
	 
	 @Test(priority = 2)
	 public void filltest() {
		 addprop.fill("Calvin","20000", "20","45","This is the summary","For testing Purpose","fort kochi","C:\\Users\\anton\\Desktop\\Luminar\\resume\\Resume_calvin.pdf");
	 }
	 
	 @Test
	 public void selectcounttest() {
		 System.out.println("The drop count size :"+addprop.selectcount());
	 }
	 
	 @Test
	 public void getAllDropdownsTest() {	   
		 addprop.printAllDropdownDetails();
	 }


	
}
