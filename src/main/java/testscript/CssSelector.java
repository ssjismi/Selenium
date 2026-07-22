package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

//1.Tag and ID(tag#id)
// 2.Tag and Class(tag.class)
//3.Tag and Attribute(tag.classname[attribute=value]
//4.Tag, class, and Attribute(tag.classname[attribute=value]

public class CssSelector extends Base{
	public void tagandID() {
		WebElement showmessage=driver.findElement(By.cssSelector("button#button-one"));
		
	}
	public void tagAndClassName() {
		// 2.Tag and class(tag.classname) 
		  
		 		// same for 3 input fields-so we should not take this. 
		 		// If we want to enter value in the second field, if this value is given 
		 		// as the locator, it will assign value to the first field. 
		 		// WebElement 
		 		// datepicker=driver.findElement(By.cssSelector("input.form-control")); 
		// WebElement 
		 		// datepicker=driver.findElement(By.cssSelector("input.form-control")); 
		  
		 		// WebElement datepicker=driver.findElement(By.cssSelector("button.btn.btn-primary")); 
		  
		 		// btn btn-primary has space in between btn btn- 
		 		// so to identify the element, add a dot in place of space 
		 		// that is btn.btn-primary => 
		 		WebElement datepicker = driver.findElement(By.cssSelector("button.btn.btn-primary")); 
		 		// but here also 2 buttons have the same value-so we cannot take it. 
		  
		 		// accepted 
		 		WebElement enterdate = driver.findElement(By.cssSelector("input.form-control.datepicker")); 
		 		// https://selenium.qabible.in/jquery-dual-list.php 
		 		WebElement add = driver.findElement(By.cssSelector("button.btn.btn-sm.btn-block.btn-info.add")); 
		 		WebElement addall = driver.findElement(By.cssSelector("button.btn.btn-sm.btn-block.btn-success.addAll")); 
		 		WebElement remove = driver.findElement(By.cssSelector("button.btn.btn-sm.btn-block.btn-warning.remove")); 
		 		WebElement removeall = driver.findElement(By.cssSelector("button.btn.btn-sm.btn-block.btn-warning.remove"));
		WebElement message=driver.findElement(By.cssSelector("input.form-control"));
		WebElement j=driver.findElement(By.cssSelector("button.navbar-toggler"));
		
		
	}
	public void tagAndAttribut() {
		// 3.Tag and Attribute(tag[attribute=value] 
		 		WebElement showdate = driver.findElement(By.cssSelector("button[id='button-one']")); 
		 		WebElement enterdates = driver.findElement(By.cssSelector("input[name='daterange']")); 
		 		WebElement n2=driver.findElement(By.cssSelector("input[placeholder='Message']"));
		
	}
	public void tagClassAndAttribute() {
		// 4.Tag,class,and Attribute-(tag.classname[attribute=value] 
		 		WebElement enterdate = driver.findElement(By.cssSelector("input.form-control.datepicker[id='single-input-field']")); 
		 		WebElement showdate = driver.findElement(By.cssSelector("button.btn.btn-primary[id='button-one']")); 
		 		WebElement n4=driver.findElement((By.cssSelector("input.form-control[id='value-a']"));
		 		WebElement n5=driver.findElement(By.cssSelector("input.form-control[id='value-b']"));
		 		WebElement n6=driver.findElement(By.cssSelector("button.btn.btn-primary[id='button-two']"));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
