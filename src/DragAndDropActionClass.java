import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropActionClass {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://demo.guru99.com/test/drag_drop.html");
        driver.manage().window().maximize();
        Thread.sleep(400);
        WebElement Source=driver.findElement(By.id("fourth"));
        WebElement Destination= driver.findElement(By.id("amt7"));
        Actions actions=new Actions(driver);
        actions.clickAndHold(Source).moveToElement(Destination).release().build().perform();


    }
}
