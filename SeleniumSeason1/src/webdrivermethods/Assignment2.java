package webdrivermethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment2 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.linkText("Create new account")).click();
		//driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		new Select(driver.findElement(By.id("day"))).selectByValue("20");
		new Select(driver.findElement(By.id("month"))).selectByIndex(11);
		new Select(driver.findElement(By.id("year"))).selectByVisibleText("1999");



	}
}