package testscript;

public class BrowserCommands extends Base {  // for not writing all the same details repeatedly
	public void browserCommands() {
//		String title=driver.getTitle();
//		System.out.println(title);
//		String currenturl=driver.getCurrentUrl();
//		System.out.println(currenturl);
		String page=driver.getPageSource();
		System.out.println(page);
	}

	public static void main(String[] args) {
		
		//should call base class at first as we need to open browser first
		BrowserCommands ob=new BrowserCommands();
		ob.browserInitialization();
		ob.browserCommands();
		// TODO Auto-generated method stub

	}

}
