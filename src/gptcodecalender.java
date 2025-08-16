import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.time.Duration;

public class gptcodecalender {
    public static void main(String[] args) throws InterruptedException {
        // Step 1: Get future date (e.g., 10 days from now)
        LocalDate futureDate = LocalDate.now().plusDays(10);
        int day = 25;
        String month = "September";
        int year = 2025;

        // Step 2: Launch browser and open SpiceJet
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get("https://www.spicejet.com/");

        // Step 3: Click on "Departure Date"
        WebElement depDate = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Departure Date']")));
        depDate.click();

        // Step 4: Loop until correct month and year are visible
//        while (true) {
//            // Get visible month and year
//            WebElement monthYearElement = driver.findElement(By.xpath("//div[@class='css-1dbjc4n r-k8qxaj']"));
//            //WebElement monthYearElement = driver.findElement(By.xpath("(//div[@data-testid='undefined-calendar-picker']//div[@data-testid='undefined-calendar-month'])[1]"));            
//            String monthYearText = monthYearElement.getText(); // e.g., "July 2025"
//
//            if (monthYearText.contains(month) && monthYearText.contains(String.valueOf(year))) {
//                break; // Target month & year found
//            } else {
//                // Click next month arrow
//                WebElement nextBtn = driver.findElement(By.cssSelector("div[class='css-1dbjc4n r-1loqt21 r-u8s1d r-11xbo3g r-1v2oles r-1otgn73 r-16zfatd r-eafdt9 r-1i6wzkk r-lrvibr r-184en5c'] svg g circle"));
//                nextBtn.click();
//                WebElement currentmonthYearElement = driver.findElement(By.xpath("(//div[@class='css-1dbjc4n r-k8qxaj'])[1]"));
//                System.out.println(currentmonthYearElement);
//                Thread.sleep(5000); // Wait for transition
//            }
//        }

        while (true) {
            // Get both visible month-year elements
            List<WebElement> monthYearElements = driver.findElements(By.xpath("//div[@class='css-1dbjc4n r-k8qxaj']"));

            boolean foundMonth = false;

            for (WebElement element : monthYearElements) {
            	if (element.isDisplayed()) {  // ✅ Only check visible calendar months
                    String monthYearText = element.getText(); // e.g., "September 2025"
                    if (monthYearText.contains(month) && monthYearText.contains(String.valueOf(year))) {
                        foundMonth = true;
                        break;
                    }
                }
            }

            if (foundMonth) {
                break; // Found target month
            } else {
                // Click next arrow to show next 2 months
                WebElement nextBtn = driver.findElement(By.xpath("div[class='css-1dbjc4n r-1loqt21 r-u8s1d r-11xbo3g r-1v2oles r-1otgn73 r-16zfatd r-eafdt9 r-1i6wzkk r-lrvibr r-184en5c'] svg g circle"));
                nextBtn.click();
                Thread.sleep(5000); // Allow transition
            }
        }

        // Step 5: Click on the correct day
//        List<WebElement> allDays = driver.findElements(By.xpath("//div[@data-testid='undefined-calendar-day-" + day + "']"));
//        for (WebElement date : allDays) {
//            if (date.isDisplayed()) {
//                date.click();
//                break;
//            }
//        }

        // Done! Continue or close
        // driver.quit();
    }
}
