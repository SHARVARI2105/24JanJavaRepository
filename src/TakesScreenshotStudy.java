import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v145.media.model.Timestamp;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TakesScreenshotStudy {
    static void main(String[] args) throws IOException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.vctcpune.com/");
        driver.manage().window().maximize();
       String Timestamp= new SimpleDateFormat("YY_MM_HH_mm_ss").format(new Date());
       TakesScreenshot screenshot= (TakesScreenshot)driver;
       File source=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
       File destination= new File("C:\\Users\\gayat\\IdeaProjects\\untitled\\out\\production\\untitled\\webElementMethods\\ScreenShots\\Timestamp"+ source +".png");
        FileHandler.copy(source,destination);
    }
}
