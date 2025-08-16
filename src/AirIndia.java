import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AirIndia {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		

		//invoke browser
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.airindia.com/");
		
		//get the current page URL and title
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//find by class
		driver.manage().window().maximize();
		driver.findElement(By.id("onetrust-accept-btn-handler")).click();
		driver.findElement(By.cssSelector("tab-1")).click();
//		driver.findElement(By.cssSelector("#ai-od-input-wrapper ai-od-origin-wrapper")).sendKeys("DEL");
//		driver.findElement(By.cssSelector("ai-od-input-wrapper ai-od-dest-wrapper")).sendKeys("BOM");
// 
		//get the current page URL and title
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
