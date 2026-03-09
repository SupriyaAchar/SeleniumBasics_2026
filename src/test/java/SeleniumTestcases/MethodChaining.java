package SeleniumTestcases;

import org.openqa.selenium.chrome.ChromeDriver;

public class MethodChaining {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		String str = "Hello World";
		System.out.println(str);
		String replaceStr = str.replace("e","o");
		System.out.println(replaceStr);
		String lowerCase=replaceStr.toLowerCase();
		System.out.println(lowerCase);
		System.out.println(str.replace("e","o").toLowerCase());
		driver.get("https://google.com");
		System.out.println("Title: "+driver.getTitle());
		System.out.println("url: " + driver.getCurrentUrl());
	}

	

}
