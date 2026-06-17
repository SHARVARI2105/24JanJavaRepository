package webElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelected {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/radio-button.php");
        driver.manage().window().maximize();
        WebElement button= driver.findElement(By.xpath("//input[@value='igotthree']"));

       if (button.isSelected()){
           System.out.println("Impressive button is already clicked");
       } Thread.sleep(2000);
       button.click();
       if (button.isSelected()){
           System.out.println("Impressive button is now selected");
        } else {
           System.out.println("Impressive button is not selected");
        }
       }

}
