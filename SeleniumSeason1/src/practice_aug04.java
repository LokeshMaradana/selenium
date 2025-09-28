import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice_aug04 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		WebElement cc=driver.findElement(By.name("q"));
		cc.sendKeys("iphone");
		cc.clear();
		cc.sendKeys("samsung");
		cc.click();
         Thread.sleep(3000);
         driver.close();
         driver.quit();


	}



}
