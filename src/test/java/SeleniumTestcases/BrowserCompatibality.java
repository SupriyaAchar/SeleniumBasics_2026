package SeleniumTestcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserCompatibality {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String browser = "chrome";
		WebDriver driver = null;
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		}
		driver.get("https://www.selenium.dev");
		String title=driver.getTitle();
		System.out.println("Title of the page: " + title);
		if(title.equals("Selenium")) {
			System.out.println("Title is matching");
			
		}
		else {
			System.out.println("Title not matched");
		}

		driver.quit();
	}

	

}
