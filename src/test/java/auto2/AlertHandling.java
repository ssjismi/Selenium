package auto2;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class AlertHandling extends Base {
	public void simpleAlert() {
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement clickme=driver.findElement(By.xpath("//button[@onclick='jsAlert()']"));
		clickme.click();
		Alert alert=driver.switchTo().alert();
		alert.accept();
	}
	public void confirmationAlert() {
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement click2=driver.findElement(By.xpath("//button[@onclick='jsConfirm()']"));
		click2.click();
		Alert alert1=driver.switchTo().alert();
		//alert1.accept();
		alert1.dismiss(); // to click cancel
		
	}
	public void promptAlert() {
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement redclick=driver.findElement(By.xpath("//button[@onclick='jsPrompt()']"));
		redclick.click();
		Alert alert2=driver.switchTo().alert();
		alert2.sendKeys("Jismi");
		//alert2.accept();
		alert2.dismiss();
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AlertHandling o=new AlertHandling();
		o.browserInitialization();
		//o.simpleAlert();
		//o.confirmationAlert();
		o.promptAlert();
		

	}

}
