package Features;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dropdown {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().create();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//		//1. static dropdown
//		WebElement dropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
//		Select select = new Select(dropdown);
//		select.selectByVisibleText("AED");
//		select.selectByIndex(2);
//		System.out.println(select.getFirstSelectedOption().getText());
//		//driver.quit();
//		
//		
//		//2. dynamic dropdown
//		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
//		driver.findElement(By.xpath("//a[@value='PNQ']")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.findElement(By.xpath("(//a[@value='STV'])[2]")).click();
		
		
		//3. autosuggestive dropdown
		driver.findElement(By.id("autosuggest")).sendKeys("ind");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		List<WebElement> list = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
		for(WebElement option : list) {
			if(option.getText().equalsIgnoreCase("India")) {
				option.click();
				break;
			}
			
		}
		
		
	}

}
