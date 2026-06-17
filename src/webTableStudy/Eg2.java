package webTableStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eg2 {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://velocityecommerceproject-agarb0aagdcvd7fy.canadacentral-01.azurewebsites.net/admin");
        driver.manage().window().maximize();
        driver.findElement(By.id("tab-admin")).click();
        driver.findElement(By.id("admin-username")).sendKeys("9923478750");
        driver.findElement(By.id("admin-password")).sendKeys("Velocity@123");
        driver.findElement(By.id("btn-admin-signin")).click();
        Thread.sleep(2000);
      String text=  driver.findElement(By.xpath("//h1[contains (text(),' Dashboard Overview')]")).getText();
      System.out.println(text);
    String T =driver.findElement(By.xpath("//div[@class='admin-stats-grid']")).getText();
        System.out.println(T);
    }
}
