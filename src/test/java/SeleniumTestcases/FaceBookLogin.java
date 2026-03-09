package SeleniumTestcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FaceBookLogin {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		String title=driver.getTitle();
		System.out.println(title);
		if(title.equals("Facebook")) {
			System.out.println("Title is matching");
		}else {
			System.out.println("Title is not matching");
		}
		WebElement email=driver.findElement(By.name("email"));
		WebElement password=driver.findElement(By.name("pass"));
		email.sendKeys("supriyak@gmail.com");
		password.sendKeys("Supriya123");
		WebElement loginbutton= driver.findElement(By.xpath("//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div/div[1]/div/span/span"));
		loginbutton.click();
		WebElement errormsg=driver.findElement(By.xpath("//*[@id=\"login_form\"]/div/div[1]/div/div[1]/div/div/div/div/div[2]/div/span"));
		String errormessage=errormsg.getText();
		if(errormessage.contains("The login information you entered is incorrect")) {
			System.out.println("Testcase is pass");
		}
		else {
			System.out.println("Testcase is failed");
		}

	}

}
