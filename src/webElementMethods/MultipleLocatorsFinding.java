package webElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleLocatorsFinding {
    static void main(String[] args) {
       WebDriver driver= new ChromeDriver();
       driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
       driver.manage().window().maximize();
      WebElement newElement= driver.findElement(By.xpath("//input[@name='name']"));
      newElement.sendKeys("Sharvari");
      //driver.quit();


    }
}
