package webTableStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eg1 {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
    JavascriptExecutor  js = (JavascriptExecutor)driver;
    js.executeScript("window.scrollBy(0,400)");
        int NoOfRows = driver.findElements(By.xpath("//table[@name='courses']/tbody/tr")).size();
        System.out.println(NoOfRows);
     int NoOfColumns=  driver.findElements(By.xpath("//table[@name='courses']/tbody/tr/th")).size();
        System.out.println(NoOfColumns);
       String value= driver.findElement(By.xpath("//table[@name='courses']/tbody/tr[2]/td[2]")).getText();
        System.out.println(value);
        //for reading whole data od row
        for (int i=1; i<=NoOfColumns; i++){
            String text= driver.findElement(By.xpath("//table[@name='courses']/tbody/tr[10]/td[2]")).getText();
           System.out.print(" "+text+ "|");
        }System.out.println();

    }
}
// //table[@name='courses']/tbody/tr[2]/td[2]----->rows
// //table[@name='courses']/tbody/tr/th[2]----->columns