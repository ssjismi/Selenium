package auto2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropdownHandling extends Base{
	public void visibleText() {
		driver.navigate().to("https://selenium.qabible.in/select-input.php");
		WebElement selectcolor=driver.findElement(By.xpath("//select[@id='single-input-field']"));
		//Select objname=new Select(Webelementname);
		Select obj=new Select(selectcolor);
		// 3 methods to choose values selectByVisibleText
		obj.selectByVisibleText("Red");
		
		
	}
	public void value() {
		driver.navigate().to("https://selenium.qabible.in/select-input.php");
		WebElement selectcolor=driver.findElement(By.xpath("//select[@id='single-input-field']"));
		
		Select obj1=new Select(selectcolor);
		obj1.selectByValue("Yellow");
	}
	public void index() {
			driver.navigate().to("https://selenium.qabible.in/select-input.php");
			WebElement selectcolor=driver.findElement(By.xpath("//select[@id='single-input-field']"));
			
			Select obj2=new Select(selectcolor);
			obj2.selectByIndex(3);

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DropdownHandling o=new DropdownHandling();
		o.browserInitialization();
		//o.visibleText();
		//o.value();
		o.index();
		

	}

}
