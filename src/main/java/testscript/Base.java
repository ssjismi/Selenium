package testscript;

import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Base {
	public WebDriver driver; // otherwise driver can't be used in browserfitandClose()
	public void browserInitialization() {
		//WebDriver driver=new ChromeDriver();
	    driver=new EdgeDriver();  //here this is global driver
		driver.get("https://selenium.qabible.in/");
		driver.manage().window().maximize();//to maximize the page
		
	}
	public void browserfitandClose() {
		 driver.quit();// to close the window(closes entire window)
		//driver.close(); closes parent window only
		
	}

	public static void main(String[] args) {
		Base ob=new Base();
		ob.browserInitialization();
		
		// TODO Auto-generated method stub

	}

}
