import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.time.Month;
import java.util.Arrays;
import java.time.format.TextStyle;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class datepickerredbus {
	public static void main(String[] args) throws InterruptedException {
		
		LocalDate todaysdate = LocalDate.now();
		System.out.println(todaysdate);
		
		String todaysday = String.valueOf(todaysdate.getDayOfMonth());                          // e.g., 22
        String todaysmonth = todaysdate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH); // e.g., "June"
        String todaysyear = String.valueOf(todaysdate.getYear()); 
		

		String day = "25";
		String month = "September";
		String year = "2025";

		
		// 1. Validate month name
        List<String> validMonths = Arrays.asList(
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        );

        
        //Check if monthe is valid
        if (!validMonths.stream().anyMatch(m -> m.equalsIgnoreCase(month))) {
            System.out.println("❌ Invalid month: " + month);
            return;
        }

        //Check if Feb date is valid
        if(month.equalsIgnoreCase("february") && Integer.parseInt(day)>29)
        {
        	System.out.println("Invalid Feb date: " +day);
        	return;
        }
		
        //Check valid date
        if(Integer.parseInt(day)>31)
        {
        	System.out.println("Invalid Feb date: " +day);
        	return;
        }
        
        //Check if past date
        
		
		
		// Step 2: Launch browser and open redbus
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://www.redbus.in/");

		// Step 3: Click on Date picker
		driver.findElement(By.cssSelector(".dateInputWrapper___580edb"));
		WebElement depDate = wait
				.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".dateInputWrapper___580edb")));
		depDate.click();
		Thread.sleep(5000);
		String monthyear = driver.findElement(By.xpath("//p[@class='monthYear___dc3801']")).getText();
		System.out.println(monthyear);

		// Step 4: Get month and year separately from current month year
		String currentmonth = monthyear.split(" ")[0].trim();
		String currentyear = monthyear.split(" ")[1].trim();
		System.out.println(currentmonth);
		System.out.println(currentyear);
		
		//select the desired Month and year
		while(!(currentmonth.equals(month) && currentyear.equals(year)))
		{
			driver.findElement(By.cssSelector("i[class='icon icon-arrow arrow___39c3ea right___fc1d59 ']")).click();
			monthyear = driver.findElement(By.xpath("//p[@class='monthYear___dc3801']")).getText();
			currentmonth = monthyear.split(" ")[0].trim();
			currentyear = monthyear.split(" ")[1].trim();
		}
		
		//Select the desired date
		driver.findElement(By.xpath("(//div[contains(@class,'calendarDate')])["+day+"]")).click();

		//Get the Current selected month year
		//System.out.println(driver.findElement(By.xpath("//p[@class='monthYear___dc3801']")).getText());

		
				
		//Step5: .
		

		// Done! Continue or close
		//driver.quit();
	}
}
