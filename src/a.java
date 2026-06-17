import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class a {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.navigate();
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
        driver.findElement(By.xpath("//input[@class='email-input']")).sendKeys("gayatri@gmail.com");
      WebElement password = driver.findElement(By.cssSelector("input#password"));
      password.click();
        Thread.sleep(2000);
      password.sendKeys("Sharvari");
      driver.quit();
    }
}
