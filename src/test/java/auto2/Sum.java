package auto2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Sum extends Base {
    public void navi() {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
    
        
	}
	public void id() {
		
		WebElement a=driver.findElement(By.id("value-a"));
		a.sendKeys("5");
		WebElement b=driver.findElement(By.id("value-b"));
		b.sendKeys("2");
		
		WebElement submit=driver.findElement(By.id("button-two"));
		submit.click();
	}

	public static void main(String[] args) {
		Sum o=new Sum();
		o.browserInitialization();
		o.navi();
		o.id();
		
	}

}
