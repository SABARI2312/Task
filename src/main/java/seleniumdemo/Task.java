package seleniumdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class Task {

public static void main(String[] args) throws InterruptedException {

    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();

    driver.get("https://tichi-app-webapp-stage.web.app/login");

    // Email
    driver.findElement(By.xpath("//input[@placeholder='Enter your email address']"))
          .sendKeys("anbu01@yopmail.com");

    driver.findElement(By.xpath("//button[normalize-space()='Continue']")).click();
    Thread.sleep(2000);

    // Password
    driver.findElement(By.xpath("//input[@type='password']"))
          .sendKeys("Anbuvel@1234");

    driver.findElement(By.xpath("/html/body/div[1]/div[2]/div/form/button")).click();
    Thread.sleep(4000);

    System.out.println("Login successful");

    // Navigate to Create Post
    driver.findElement(By.xpath("//button[contains(text(),'Post')]")).click();
    Thread.sleep(2000);

    driver.findElement(By.xpath("//button[normalize-space()='Create Post']")).click();
    Thread.sleep(2000);

    // Title
    driver.findElement(By.xpath("//input[@placeholder='Enter the title']"))
          .sendKeys("Software Testing");

    // Description
    driver.findElement(By.xpath("//textarea[@required]"))
          .sendKeys("Testing purpose");

    System.out.println("Entered Description");

    // Location
    driver.findElement(By.xpath("//button[contains(.,'Select a location')]")).click();
    Thread.sleep(2000);

    driver.findElement(By.xpath("//div[contains(text(),'Coimbatore')]")).click();
    Thread.sleep(2000);

    System.out.println("Entered Location");

    // Category
    driver.findElement(By.xpath("//button[contains(.,'Others')]")).click();
    Thread.sleep(2000);

    System.out.println("Area of interest successfully");

    driver.findElement(By.xpath("//input[@placeholder='Search']"))
          .sendKeys("Web");

    driver.findElement(By.xpath("//span[contains(text(),'Software & IT Services')]")).click();
    Thread.sleep(2000);

    // Price fields
    driver.findElement(By.xpath("//input[@type='number']"))
          .sendKeys("5000");

    driver.findElement(By.xpath("//button[.//span[normalize-space()='Per Hour']]/following::input[@type='number'][2]"))
          .sendKeys("10000");

    WebElement element = driver.findElement(By.xpath("//span[text()='Create Post']"));

    ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView(true);", element);

    try {
        element.click();
    } catch (Exception e) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    System.out.println("Post create successfully");
    
    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("window.scrollBy(0, 500)");    
    WebElement jobcard = driver.findElement(By.xpath("//h3[contains(text(),'Software Testing')]/ancestor::div[contains(@class,'cursor-pointer')]"));

    ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView(true);", jobcard);

    try {
        jobcard.click();
    } catch (Exception e) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", jobcard);
    } 
    
    
    
    driver.findElement(By.xpath("svg.lucide-ellipsis-vertical")).click();
    Thread.sleep(2000);
    
    driver.findElement(By.xpath("//button[contains(.,'Delete')]")).click();
    Thread.sleep(2000);
    
    driver.findElement(By.xpath("//button[contains(text(),'Delete')]")).click();
    Thread.sleep(2000);
    
    

    Thread.sleep(2000);
}

}