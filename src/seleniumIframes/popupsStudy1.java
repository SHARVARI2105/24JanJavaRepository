package seleniumIframes;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class popupsStudy1 {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://demoqa.com/alerts");
        driver.manage().window().maximize();
        Thread.sleep(1000);
        driver.findElement(By.id("alertButton")).click();
        Thread.sleep(1000);
        Alert alt = driver.switchTo().alert();
        System.out.println(alt.getText());
        //alt.accept();
String myText= driver.findElement(By.xpath("//h1[@class='text-center']")).getText();
System.out.println(myText);

    }
}
