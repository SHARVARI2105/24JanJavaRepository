package webElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActualText {
    static void main(String[] args) {
        String ExpectedText= "Student Registration Form";
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
        WebElement myElement= driver.findElement(By.xpath("//h1[contains(text(),'Student Registration ')]"));
        String actualText= myElement.getText();
        System.out.println("this is actual text "+ actualText);
        if (ExpectedText.equals(actualText)){
            System.out.println("It is same");
        } else{
            System.out.println("Both are different");
        }

    }
}
