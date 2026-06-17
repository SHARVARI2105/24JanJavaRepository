package webElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayed {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        WebElement MyElement= driver.findElement(By.cssSelector("input#displayed-text"));
        if (MyElement.isDisplayed()){
            System.out.println("It is Not Hidden");
        }else {
            System.out.println("It is hidden");
        } Thread.sleep(4000);
        WebElement MyElement1= driver.findElement(By.cssSelector("hide-textbox"));
        MyElement1.click();
        if (MyElement1.isDisplayed()){
            System.out.println("It is displayed already");

        }else {
            System.out.println("It is displayed now");
        }
    }
}
