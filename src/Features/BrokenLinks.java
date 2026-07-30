package Features;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrokenLinks {

	public static void main(String[] args) throws MalformedURLException, IOException, URISyntaxException {
		WebDriverManager.chromedriver().create();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
					
		List<WebElement> list = driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		for( WebElement link : list) {
			String url = driver.findElement(By.cssSelector("a[href*='soapui']")).getAttribute("href");		
			HttpURLConnection conn = (HttpURLConnection)new URI(url).toURL().openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			int resCode = conn.getResponseCode();
			System.out.println(resCode);
			
			if(resCode>400) {
				System.out.println("The link with Text" + link.getText() + "is broken with code" + resCode);
				Assert.assertTrue(false);
			}
		}
	
	
	
	}
				
}
	
