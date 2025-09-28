package webdrivermethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://the-internet.herokuapp.com/login");

		driver.manage().window().maximize();
		driver.findElement(By.id("username")).sendKeys("tomsmith");
		driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
		driver.findElement(By.className("radius")).click();
		Thread.sleep(3000);
		System.out.println(driver.findElement(By.id("flash")).getText());
		System.out.println(driver.findElement(By.id("flash")).getCssValue("border-color"));
		Thread.sleep(3000);
		driver.findElement(By.xpath("//i[text()=' Logout']")).click();
		System.out.println(driver.findElement(By.id("flash-messages")).getText());
		driver.quit();


	}

}
