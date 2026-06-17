package webElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabled {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
        Thread.sleep(4000);
        WebElement MyElement=driver.findElement(By.cssSelector("input[type=radio]"));
        boolean ButtonStatus=MyElement.isEnabled();
        if (ButtonStatus){
            MyElement.click();
            System.out.println("Yes Button is clicked");
        } else{
            System.out.println("Yes Button not clicked");
        }

    }
}
