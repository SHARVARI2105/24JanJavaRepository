import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class ChromeActions {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.google.com/?zx=1779948060439");
        driver.manage().window().maximize();
        Thread.sleep(200);
     WebElement SearchBox = driver.findElement(By.id("APjFqb"));
     SearchBox.sendKeys("Flipkart");
        Thread.sleep(200);
        Actions actions=new Actions(driver);
       actions.sendKeys(SearchBox, Keys.ENTER).perform();

       List<WebElement> SearchList= driver.findElements(By.xpath("//li[@role='presentation']/li"));

       System.out.println(SearchList.size());


}}
