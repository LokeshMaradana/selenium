package webdrivermethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonTesting {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getWindowHandle());
		driver.findElement(By.xpath("//a[@aria-controls='nav-flyout-accountList']")).click();

		driver.findElement(By.id("ap_email_login")).sendKeys("9908742938");
		//driver.findElement(By.id("ap_email_login")).clear();
		driver.findElement(By.className("a-button-input")).click();
		driver.findElement(By.id("ap_password")).sendKeys("9908742938");
		driver.findElement(By.id("signInSubmit")).click();

		System.out.println(driver.findElement(By.className("a-alert-content")).getText());
		System.out.println(driver.findElement(By.className("a-alert-content")).isDisplayed());
		System.out.println(driver.findElement(By.className("a-alert-content")).isEnabled());
		System.out.println(driver.getWindowHandles());
		Thread.sleep(5000);
		driver.quit();

	}


}
