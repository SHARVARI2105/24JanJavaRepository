package webElementMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.Scanner;

public class SeleniumTest {
static WebDriver driver;
    static void main(String[] args) {
        //WebDriver driver= null;
        Scanner scanner=new Scanner(System.in);
        System.out.println("please enter the browser name like chrome,firefox, edge");
        String browserName = scanner.next();
      if (browserName.equals("chrome")){
          driver= new ChromeDriver();

      } else if (browserName.equals("firefox")){
          driver= new FirefoxDriver();
      } else if (browserName.equals("edge")) {
          driver= new EdgeDriver();

      }
      driver.get("https://www.google.com/?zx=1777377085673");

      driver.navigate().to("https://www.canva.in/");
//Thread.sleep(8000);
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().refresh();
    }
}
