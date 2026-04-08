package Features;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckBox {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().create();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
		WebElement checkbox = driver.findElement(By.id("checkBoxOption1"));
		checkbox.click();
		if(checkbox.isSelected() == true) {
				System.out.println("Checkbox is Selected");
		}else {
				System.out.println("Checkbox is UnSelected");
			}
		
	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		checkbox.click();
		if(checkbox.isSelected() == true) {
				System.out.println("Checkbox is Selected");
		}else {
				System.out.println("Checkbox is UnSelected");
			}
		}
				
}
	
