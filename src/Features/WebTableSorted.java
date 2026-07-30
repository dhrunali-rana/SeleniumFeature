package Features;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebTableSorted {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().create();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
		//click on column 
		driver.findElement(By.xpath("//tr/th[1]")).click();
		
		//capture all webelement into list
		List<WebElement> list = driver.findElements(By.xpath("//tr/td[1]"));
		
		//capture of all list text
		List<String> OriginalList = list.stream().map(a->a.getText()).collect(Collectors.toList());
		//System.out.println(OriginalList);
		
		
		//sort the original list
		 List<String> SortedList = OriginalList.stream().sorted().collect(Collectors.toList());
		 //System.out.println(SortedList);
		 
		 
		// compare original and sorted stream
		 Assert.assertTrue(OriginalList.equals(SortedList) );
		 List<String> price ;
	
		 //scan the fruits name column with gettext   , text return rice rhe get the price od rice
		do {
			List<WebElement> rows = driver.findElements(By.xpath("//tr/td[1]"));
			price =  rows.stream().filter(a->a.getText().contains("Rice"))
			.map(a->getPriceVeggie(a)).collect(Collectors.toList());
			price.forEach(s-> System.out.println(s));
			if(price.size()<1) {
				driver.findElement(By.cssSelector("a[aria-label='Next']")).click();
				}
			}while(price.size()<1);
		
	}

	private static String getPriceVeggie(WebElement a) {
		String Pricevalue = a.findElement(By.xpath("following-sibling::td[1]")).getText();
		return Pricevalue;
	}
}
