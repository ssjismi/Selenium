package auto2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class NewRadio {
	public WebDriver driver;
	public void initial() {
		driver=new EdgeDriver();
		driver.get("https://webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
		driver.manage().window().maximize();
	}
	public void radio() {
		WebElement r1=driver.findElement(By.xpath("//input[@value='green']"));
		r1.click();
		
	}
	public void checkbox() {
		WebElement c1=driver.findElement(By.xpath("//input[@value='option-1']"));
		c1.click();
		WebElement c2=driver.findElement(By.xpath("//input[@value='option-2']"));
		c2.click();
		WebElement c3=driver.findElement(By.xpath("//input[@value='option-3']"));
		if(c3.isEnabled()) {
			System.out.println("is checked");
			//c3.click();
		}
	}
	public void dropdown() {
		WebElement d1=driver.findElement(By.xpath("//select[@id='fruit-selects']"));
		d1.click();
		Select ob=new Select(d1);
		ob.selectByValue("apple");
		
	}
	public void dropdownMenus() {
		WebElement dd1=driver.findElement(By.xpath("//select[@id='dropdowm-menu-1']"));
		Select o=new Select(dd1);
		o.selectByContainsVisibleText("JAVA");
		WebElement dd2=driver.findElement(By.xpath("//select[@id='dropdowm-menu-2']"));
		Select o1=new Select(dd2);
		o1.selectByIndex(2);//testNG
		WebElement dd3=driver.findElement(By.xpath("//select[@id='dropdowm-menu-3']"));
		Select o2=new Select(dd3);
		o2.selectByValue("css");
		
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NewRadio o=new NewRadio();
		o.initial();
		o.radio();
		o.checkbox();
		o.dropdown();
		o.dropdownMenus();

	}

}
