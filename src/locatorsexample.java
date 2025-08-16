import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locatorsexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// invoke browser
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.spicejet.com/");

		// get the current page URL and title
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// find by class
		driver.manage().window().maximize();

		// CSSSelector and looping
		// Add adults
		driver.findElement(By.cssSelector("div[class='css-1dbjc4n'] div[data-testid='home-page-travellers']")).click();
		int i = 1;
		while (i < 3) {
			driver.findElement(By.cssSelector("div[class='css-1dbjc4n'] div[data-testid='Adult-testID-plus-one-cta']"))
					.click();
			i++;
		}

		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//

		// By Classname OR XPATH
		// driver.findElement(By.className("css-1cwyjr8")).sendKeys("BOM");
		driver.findElement(By.xpath("//div[@data-testid='to-testID-origin']//input[@type='text']")).sendKeys("BOM");

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		driver.findElement(By.xpath("//div[@data-testid='to-testID-destination']//input[@type='text']"))
				.sendKeys("DEL");

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// Data picker
		driver.findElement(By.xpath("//div[@data-testid='departure-date-dropdown-label-test-id']")).click();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// date picker
		driver.findElement(By.xpath(
				"//div[@data-testid='undefined-month-June-2025']//div[@data-testid='undefined-calendar-day-28']"));

		// checkbox
		driver.findElement(By.xpath("(//div[@class='css-1dbjc4n r-7o8qx1'])[2]")).click();

		driver.quit();

	}

}
