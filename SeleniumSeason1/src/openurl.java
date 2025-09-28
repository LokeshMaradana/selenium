import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;

public class openurl {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    driver.manage().window().maximize();
	    
	    
	    String currentUrl = driver.getCurrentUrl();
	    
	  System.out.println("Current URL"+ currentUrl);
	    
	    
	   WebElement findElement = driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']"));
	    findElement.click();
	   
	   Set<String> windowHandles = driver.getWindowHandles();
		
	System.out.println(windowHandles);
		
		
		


	}

}
