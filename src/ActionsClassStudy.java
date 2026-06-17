import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClassStudy {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
        driver.manage().window().maximize();
        Thread.sleep(400);
       WebElement doubleClickAction=driver.findElement(By.xpath("//button[contains(text(),'Double-Click Me ')]"));
        Actions actions=new Actions(driver);
        //actions.doubleClick(doubleClickAction).perform();
        WebElement RightClickMe=driver.findElement(By.xpath("//span[contains(text(),'right click')]"));
        actions.contextClick(RightClickMe).perform();

    }
}
