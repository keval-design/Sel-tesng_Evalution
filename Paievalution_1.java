package paievalution;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Paievalution_1 {

	WebDriver driver;
	@BeforeClass
	void launchbrowser() {
		
		driver = new ChromeDriver();
		
		driver.get("https:/DevCom2025.com");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	    driver.manage().window().maximize();
	    
	}
	@Test(priority=1)
	void registration() {
		
		System.out.println(driver.getTitle().equals("DevCon 2025 Registration "));

		  driver.findElement(By.id("close")).click();
		
		Alert alert = driver.switchTo().alert();
		
		alert.dismiss();
		
		// personal details 
		
		driver.findElement(By.id("fname")).sendKeys("keval");
		driver.findElement(By.id("lname")).sendKeys("rathod");
		driver.findElement(By.id("email")).sendKeys("kevalrathod@gmail.com");
		
		

	    // radion button and checkboxes
		
		WebElement Vegeterian = driver.findElement(By.xpath("//input[@name='radio']"));
		
		Vegeterian.click();
		
		
		WebElement Ai = driver.findElement(By.xpath("//input[@name='checkbox1']"));
		Ai.click();
		
		WebElement Webdevlopment = driver.findElement(By.xpath("//input[@name='checkbox2']"));
		Webdevlopment.click();
		
		// dropdown 
		
		
	    WebElement dropdown = driver.findElement(By.id("Workshop"));
		  dropdown.click();
		
		Select drp = new Select(dropdown);
		drp.selectByContainsVisibleText("Data Science");
		
	
		
		// datepicker 
		
        WebElement date = driver.findElement(By.id("date"));
 
        date.sendKeys("22-04-2025");
        date.click();
 
 
	
	
		// Multiple window handel 
        
        
        
        driver.findElement(By.id("logo")).click();
        
        
        String parent = driver.getWindowHandle();
        
        
        Set<String> allwindow = driver.getWindowHandles();
          
        
        for(String windowonce: allwindow) {
        	driver.switchTo().window(windowonce);
        	
        }
		
		driver.switchTo().window(parent);
		
		
		
		// iframe
		
	WebElement frame1 = driver.findElement(By.xpath("//ifamre[@name='frame1']"));
	
	driver.switchTo().frame(frame1);
	
	
	WebElement Agree = driver.findElement(By.id("Term"));
	
	Agree.click();
	
	
	// Confirmation & submit 
	
	 driver.findElement(By.linkText("submit")).click();
	 
	 Alert alt = driver.switchTo().alert();
	 
	 alt.accept();
	
	

		
	}	
		
		@AfterClass
		void teardown() {
			
			driver.quit();
		}
	
	
}
