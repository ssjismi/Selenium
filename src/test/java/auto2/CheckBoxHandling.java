package auto2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CheckBoxHandling extends Base {
	public void checkbox() {
		driver.navigate().to("https://selenium.qabible.in/check-box-demo.php");
		WebElement checkbox=driver.findElement(By.xpath("//input[@id='gridCheck']"));
		checkbox.click();
	}
	public void isSelectedCheckbox() {
		driver.navigate().to("https://selenium.qabible.in/check-box-demo.php");
		WebElement checkbox=driver.findElement(By.xpath("//input[@id='gridCheck']"));
		if(checkbox.isSelected()) {
			System.out.println("checkbox is already clicked");
		}
		else
		{
			checkbox.click();
		}
	}

	public static void main(String[] args) {
		CheckBoxHandling q1=new CheckBoxHandling();
		q1.browserInitialization();
		q1.checkbox();
		q1.isSelectedCheckbox();
	
	}

}
