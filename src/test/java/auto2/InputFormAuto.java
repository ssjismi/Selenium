package auto2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class InputFormAuto extends Base{
	public void form() {
		driver.navigate().to("https://selenium.qabible.in/form-submit.php");
		WebElement fname=driver.findElement(By.id("validationCustom01"));
		fname.sendKeys("jismi");
		WebElement lname=driver.findElement(By.id("validationCustom02"));
		lname.sendKeys("s.s");
		WebElement username=driver.findElement(By.id("validationCustomUsername"));
		username.sendKeys("ssjismi");
		WebElement city=driver.findElement(By.xpath("//input[@id='validationCustom03']"));
		city.sendKeys("TVM");
		WebElement state=driver.findElement(By.xpath("//input[@id='validationCustom04']"));
		state.sendKeys("Kerala");
		WebElement zip=driver.findElement(By.xpath("//input[@id='validationCustom05']"));
		zip.sendKeys("695608");
		WebElement condition=driver.findElement(By.xpath("//label[contains(text(),'Agree to terms and conditions')]"));
		condition.click();
		WebElement submit=driver.findElement(By.xpath("//button[contains(text(),'Submit form')]"));
		submit.click();
		
	}

	public static void main(String[] args) {
		InputFormAuto in=new InputFormAuto();
		in.browserInitialization();
		in.form();
	}

}
