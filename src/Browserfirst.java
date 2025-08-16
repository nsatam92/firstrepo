import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browserfirst {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Invoke browser and if WebDriver import option is not available then use ctrl+shift+o
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		driver.quit();
		//wwe can also use driver.close(); instead of quit
		// only difference between both is the close stand =s for closing on that particular tab but quit stands for closing the whole window

	}

}
