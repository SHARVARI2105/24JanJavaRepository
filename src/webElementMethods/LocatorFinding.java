package webElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorFinding {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
        Thread.sleep(3000);
driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Sharvari");
driver.findElement(By.cssSelector("input[id=subjects]")).sendKeys("Selenium Practice");
driver.findElement(By.cssSelector("input[id=hobbies]")).click();
driver.quit();

    }
}
