package TestNG;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Screenshot {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		TakesScreenshot Ts = (TakesScreenshot)driver;
		File LoginPage = Ts.getScreenshotAs(OutputType.FILE);
		File LoginTrg = new File("C:\\Users\\USER\\eclipse-workspace\\TechqFlow\\Screenshots\\Facebook.png");
		FileUtils.copyFile(LoginPage, LoginTrg);
		

	}

}
