package auto2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SecondAuto extends Base {
	
	public void page() {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement f=driver.findElement(By.id("single-input-field"));
		f.sendKeys("jismi");
		WebElement sub=driver.findElement(By.id("button-one"));
		sub.click();
		WebElement s=driver.findElement(By.id("value-a"));
		s.sendKeys("5");
		WebElement t=driver.findElement(By.id("value-b"));
		t.sendKeys("6");
		WebElement sub2=driver.findElement(By.id("button-two"));
		sub2.click();
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SecondAuto b=new SecondAuto();
		b.browserInitialization();
		b.page();

	}

}
