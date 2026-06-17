import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class IRCTC {
    static void main(String[] args) throws InterruptedException {
        ChromeOptions chromeOptions=new ChromeOptions();
        chromeOptions.addArguments("disable-notifications");
        WebDriver driver= new ChromeDriver(chromeOptions);
        driver.get("https://www.irctc.co.in/nget/train-search");
        driver.manage().window().maximize();
        Thread.sleep(2000);

       WebElement SearchBox= driver.findElement(By.xpath("(//input[@role='searchbox'])[1]"));
       SearchBox.sendKeys("Pun");
        Thread.sleep(4000);
       driver.findElement(By.xpath("//a[@class='fa fa-window-close pull-right loginCloseBtn ng-tns-c25-12']")).click();
        Actions actions=new Actions(driver);
        actions.sendKeys(SearchBox, Keys.ENTER).perform();
 List<WebElement> ListBox=driver.findElements(By.xpath("//ul[@role='listbox']/li"));
 System.out.println(ListBox.size());
 for (WebElement Li:ListBox){
     System.out.println(Li.getText());
 }

    }
}
