package auto2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class RadioButton extends Base{
	public void radio() {
		driver.navigate().to("https://selenium.qabible.in/radio-button-demo.php");
		WebElement r=driver.findElement(By.xpath("//input[@id='inlineRadio2']"));
		r.click();
		WebElement selected=driver.findElement(By.id("button-one"));
		selected.click();
	}
	public void radioHandling() {
		driver.navigate().to("https://selenium.qabible.in/radio-button-demo.php");
		WebElement r=driver.findElement(By.xpath("//input[@id='inlineRadio2']"));
		if(r.isSelected()) {
			System.out.println("Female radioButton is already checked");
		}
		else
		{
			r.click();
		}
	}

	public static void main(String[] args) {
		RadioButton n=new RadioButton();
		n.browserInitialization();
		//n.radio();
		n.radioHandling();
		

	}

}
