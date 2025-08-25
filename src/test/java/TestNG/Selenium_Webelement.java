package TestNG;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Selenium_Webelement {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		WebElement Image = driver.findElement((By.xpath("//*[@id=\"container\"]/div/div[1]/div/div/div/div/div/div/div/div/div/div[2]/div[1]/div/div[5]/div/div/div/div/div/div/div[2]/div/div/div/div[2]/div/div/div/a/div/div/div[1]/picture/img")));
		File LoginPage = Image.getScreenshotAs(OutputType.FILE);
		File LoginTrg = new File("C:\\Users\\USER\\eclipse-workspace\\TechqFlow\\Screenshots\\Flipcart.jpeg");
		FileUtils.copyFile(LoginPage, LoginTrg);
	}

}
