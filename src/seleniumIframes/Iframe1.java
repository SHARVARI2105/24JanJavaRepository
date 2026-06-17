package seleniumIframes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe1 {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://demoqa.com/frames");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        //focus shift from main page to iframe
       driver.switchTo().frame("frame1");
       //focus shift from iframe to main page
      // WebElement mainframe= driver.findElement(By.xpath("//h1[contains(text(),'This is a') ]"));
      // System.out.println("frame 1= "+ mainframe.getText());
        driver.switchTo().defaultContent();//focus directly to main page without going step by step


    }
}
