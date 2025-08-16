import java.time.Duration;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SpicejetCalender {
	


	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		//Get local date and get the string format of local date
		LocalDate localYYYYMMDD =LocalDate.now();		
		int todaysdate = localYYYYMMDD.getDayOfMonth();
		int todaysmonth = localYYYYMMDD.getMonthValue();
		int todaysyear = localYYYYMMDD.getYear();
		
		
		//Invoke driver and load URL
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.spicejet.com/");
		
		//Get input date from User
		String month = "July";
		String year = "2026";
		String date = "10";
		int imonth = Month.valueOf(month.toUpperCase()).getValue();
		int iyear = Integer.parseInt(year);
		int idate = Integer.parseInt(date);
		LocalDate inputDate = LocalDate.of(iyear, imonth, idate);
		
		//call wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		//Click on date picker and get the current month year
		WebElement datepicker = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div[data-testid='departure-date-dropdown-label-test-id']")));
		datepicker.click();
		String monthyear = driver.findElement(By.xpath("//div[@class='css-76zvg2 r-homxoj r-adyw6z r-1kfrs79']")).getText();
		System.out.println(monthyear);
		
		//go to the desired month and year
		long noofclicks = ChronoUnit.MONTHS.between(localYYYYMMDD, inputDate);
		System.out.println(noofclicks/2);
		for (long i=0; i<(noofclicks/2) ; i++)
		{
			driver.findElement(By.xpath("(//*[name()='g'][@fill='none'])[3]")).click();
		}
		
		
		
		//click for the next two months
		//driver.findElement(By.xpath("(//*[name()='g'][@fill='none'])[3]")).click();

		//System.out.println(noofclicks);
		//System.out.println(noofclicks/2);
		
		
		
		
		

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement myElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-testid='undefined-month-"+month+"-"+year+"']")));
//
//		if (myElement.isDisplayed()) {
//		    myElement.click(); // Safe to interact since it’s visible
//		} else {
//			driver.findElement(By.cssSelector("div[class='css-1dbjc4n r-1loqt21 r-u8s1d r-11xbo3g r-1v2oles r-1otgn73 r-16zfatd r-eafdt9 r-1i6wzkk r-lrvibr r-184en5c'] svg g circle")).click();
//		}
		
		Thread.sleep(Duration.ofSeconds(3));
		driver.findElement(By.xpath("//div[@data-testid='undefined-month-"+month+"-"+year+"']//div[@data-testid='undefined-calendar-day-"+date+"']")).click();
		
		//to print which date is selected.
		//System.out.println(driver.findElement(By.xpath("div[class='css-1dbjc4n r-18u37iz'] div[class='css-76zvg2 css-bfa6kz r-homxoj r-ubezar']")).getText());
		
		//To move to the next month
 		//driver.findElement(By.cssSelector("div[class='css-1dbjc4n r-1loqt21 r-u8s1d r-11xbo3g r-1v2oles r-1otgn73 r-16zfatd r-eafdt9 r-1i6wzkk r-lrvibr r-184en5c'] svg g circle")).click();


//		List<WebElement> currencylist = driver.findElements(By.cssSelector(".css-1dbjc4n.r-14lw9ot.r-z2wwpe.r-1rjd0u6.r-1g94qm0.r-h3f8nf.r-u8s1d.r-8fdsdq"));
//		Boolean currencyvisble = driver.findElement(By.xpath("//div[@class='css-1dbjc4n r-14lw9ot r-11u4nky r-z2wwpe r-1phboty r-rs99b7 r-1loqt21 r-13awgt0 r-ymttw5 r-5njf8e r-1otgn73'] //*[contains(text(), '"+expectedCurrency+"')]")).isDisplayed();
//		System.out.println(currencyvisble);

		
		
		
		//Selectparticular currency
//		boolean found = false;
//		for (WebElement currency : currencylist) {
//		    String text = currency.getText().trim();
//		    if (text.contains(expectedCurrency)) {
//		    	
//		        currency.click();
//		        System.out.println("✅ Clicked on: " + text);
//		        found = true;
//		        break;
//		    }
//		}
//
//		if (!found) {
//		    System.out.println("❌ Currency not found: " + expectedCurrency);
//		}

		
		


		
		//driver.quit();
		
	}

}
