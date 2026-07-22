package auto2;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Login {
	public void loginPage() {
		WebDriver driver=new EdgeDriver();
		driver.get("https://webdriveruniversity.com/Login-Portal/index.html");
		driver.manage().window().maximize();
		WebElement user=driver.findElement(By.xpath("//input[@placeholder='Username']"));
		user.sendKeys("jismi");
		WebElement pass=driver.findElement(By.xpath("//input[@placeholder='Password']"));
		pass.sendKeys("jis@123");
		WebElement submit=driver.findElement(By.xpath("//button[@id='login-button']"));
		submit.click();
		Alert c1=driver.switchTo().alert();
		c1.accept();
		
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Login o=new Login();
		o.loginPage();

	}

}
