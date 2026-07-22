package testscript;

public class NavigationCommands extends Base {
	public void navigationCommands() {
		driver.navigate().to("https://www.amazon.in/");//navigate to another URL
		driver.navigate().back();//go to previous page
		driver.navigate().forward();// navigate to next page
		driver.navigate().refresh();
	}
	

	public static void main(String[] args) {
		NavigationCommands o=new NavigationCommands();
		o.browserInitialization();
		o.navigationCommands();
		//o.browserfitandClose();
	}

}
