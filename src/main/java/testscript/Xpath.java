package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Xpath extends Base{
	
	 //2 types of xpath-absolute xpath and relative xpath 
 	// absolute xpath starts from root node (may break easily) 
 	// starts with / (single slash) 
 	// path is lengthy 
  
 	// relative - can start from middle or anywhere in the DOM 
 	// path is short 
 	// starts with // (double slash) 
  
 	public void relativeXpath() { 
 		// tagname[@attribute='value'] 
 		// here we can't put dot in middle of class name if class name have space inbetween them.it can be done in cssselector
 		WebElement enterdate = driver.findElement(By.xpath("//input[@id='single-input-field']")); 
 		WebElement showdate = driver.findElement(By.xpath("//button[@id='button-two']")); 
 		WebElement n5=driver.findElement(By.xpath("//input[@id='value-a']"));
 	} 
 	 
 	public void text() { 
 		//tagname[text()='value'] 
 		 
 		WebElement showmessage = driver.findElement(By.xpath("//button[text()='Show Message']")); 
 		WebElement gettotal = driver.findElement(By.xpath("//button[text()='Get Total']")); 
 		WebElement n3=driver.findElement(By.xpath("//button[text()='Get First Selected']"));
  
 	} 
 	public void containswithattribute() { 
 		//tagname[contains(@attribute,'value')] 
 		//here value can be given partially
 		 
 		WebElement entermessage=driver.findElement(By.xpath("//input[contains(@id,'gle-input-field')]")); 
 		WebElement entervalueA=driver.findElement(By.xpath("//input[contains(@id,'alue-b')]"));
 		WebElement m1=driver.findElement(By.xpath("//select[contains(@id,'single-input')]"));
 		WebElement m2=driver.findElement(By.xpath("//button[contains(@id,'button-f')]")); 		 
 	} 
 	 
 	public void containswithtext() { 
 		//tagname[contains(text(),'value')] we can give partially
 WebElement showmessage=driver.findElement(By.xpath("//button[contains(text(),'Show Mes')]")); 
 WebElement m5=driver.findElement(By.xpath("//button[contains(text(),'First Selected')]"));
 		 
 	} 
 	 
 	public void startswithattribute() 
 	{ 
 		//tagname[starts-with(@attribute,'value')] 
 		//we should give it from starting
 		WebElement entermessage=driver.findElement(By.xpath("//input[starts-with(@id,'single-input-field')]")); 
 		WebElement r1=driver.findElement(By.xpath("//select[starts-with(@id,'multi-select')]"));
 	} 
 	 
 	public void startswithtext() 
 	{ 
 		//tagname[starts-with(text(),'value')] 
 		WebElement gettotal=driver.findElement(By.xpath("//button[starts-with(text(),'Get')]")); 
 		WebElement r1=driver.findElement(By.xpath("//button[starts-with(text(),'Get All')]"));
 		//button[starts-with(text(),'Get All Selected')]
 	} 
 	 
 	public void and() 
 	{ 
 		//tagname[@attribute='value' and @attribute='value'] 
 		WebElement entermessage=driver.findElement(By.xpath("//input[@id='single-input-field' and @placeholder='Message']"));
 		WebElement r1=driver.findElement(By.xpath("//div[@id='message-one' and @class='my-2']"));
 		WebElement r2=driver.findElement(By.xpath("//label[@for='invalidCheck' and @class='form-check-label']"));
 		
 	} 
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

	}

}
