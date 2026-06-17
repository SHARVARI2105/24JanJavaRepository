package webElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class DropDownSelector {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
       WebElement selectElement=driver.findElement(By.cssSelector("select[name='state']"));
       Select select =new Select(selectElement);
       select.selectByVisibleText("Haryana");
       Thread.sleep(2000);
       select.selectByIndex(2);
        Thread.sleep(2000);
       select.selectByValue("Rajasthan");
       System.out.println(select.isMultiple());//to see whether it is multiselector or not
        System.out.println("===============");
        //to get all the options
        List<WebElement> alloptions= select.getOptions();
        for (WebElement al:alloptions){
            System.out.println(al.getText());
        }


    }
}
