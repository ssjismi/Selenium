package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Locators extends Base{
	public void id() {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		//WebElement webelementname=driver.findElement(By.locator("locator value"));
		WebElement message=driver.findElement(By.id("single-input-field"));
		message.sendKeys("Jismi");
		WebElement showmessage=driver.findElement(By.id("button-one"));
		showmessage.click();
		
	}
	public void name() {
		WebElement enterdates=driver.findElement(By.name("daterange"));
		WebElement enterdates2=driver.findElement(By.name("keywords"));
		WebElement enterdates3=driver.findElement(By.name("author"));
		
		
	}
	public void classname() {
		WebElement n1=driver.findElement(By.className("mt-5"));
		WebElement n2=driver.findElement(By.className("daterangepicker ltr show-calendar opensleft"));
	}
	public void tagname() {
		WebElement n3=driver.findElement(By.tagName("copyright"));
		WebElement n4=driver.findElement(By.tagName(""));
	}
	public void linktext() {
		WebElement n5=driver.findElement(By.linkText("Jquery Select2"));
	}
	public void partiallinktext() {
		WebElement n6=driver.findElement(By.partialLinkText("Simple Form D"));
	}
	public static void main(String args[]) {
		Locators oi=new Locators();
		oi.browserInitialization();
		oi.id();
	}

}
