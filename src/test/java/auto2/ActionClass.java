package auto2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionClass extends Base {
	public void dragAndDrop() {
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement n1=driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
		WebElement dottedbox=driver.findElement(By.xpath("//div[@id='mydropzone']"));
		Actions obj1=new Actions(driver);
		obj1.dragAndDrop(n1, dottedbox).perform();
		
	}
	public void rightClick() {
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement n1=driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
		Actions obj2=new Actions(driver);
		obj2.contextClick(n1).perform();
	}
	public void mouseOver() {
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement others=driver.findElement(By.xpath("//a[@id='others']"));
		Actions obj2=new Actions(driver);
		obj2.moveToElement(others).perform();
		
	}
	public void doubleClick() {
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement others=driver.findElement(By.xpath("//h4[text()='Draggable Items List']"));
		Actions obj2=new Actions(driver);
		obj2.doubleClick(others).perform();
	}
	public void click() {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement message=driver.findElement(By.id("single-input-field"));
		message.sendKeys("Jismi");
		WebElement showmessage=driver.findElement(By.id("button-one"));
		showmessage.click();
		Actions obj2=new Actions(driver);
		obj2.click(showmessage).perform();//using action class click instead of normal click for using while normal click is not working
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//Actions class to perform drag and drop,mouse click, right click 
		ActionClass c1=new ActionClass();
		c1.browserInitialization();
		//c1.dragAndDrop();
		//c1.rightClick();
		//c1.mouseOver();
		//c1.doubleClick();
		c1.click();

	}

}
