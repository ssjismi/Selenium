package auto2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Contact{
	public void fill() {
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://webdriveruniversity.com/Contact-Us/contactus.html");
		driver.manage().window().maximize();
		WebElement fname=driver.findElement(By.xpath("//input[@name='first_name']"));
		fname.sendKeys("Jismi");
		WebElement lname=driver.findElement(By.xpath("//input[@name='last_name']"));
		lname.sendKeys("s.s");
		WebElement email=driver.findElement(By.xpath("//input[@name='email']"));
		email.sendKeys("jis@gmail.com");
		WebElement comment=driver.findElement(By.xpath("//textarea[@name='message']"));
		comment.sendKeys("Hi i am jismi");
//		WebElement submit=driver.findElement(By.xpath("//input[@value='SUBMIT']"));
//		submit.click();
		WebElement cancel=driver.findElement(By.xpath("//input[@value='RESET']"));
		cancel.click();
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Contact o=new Contact();
		o.fill();

	}

}
