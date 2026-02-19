package pages;
import org.openqa.selenium.*;
public class DownloadPage{
   WebDriver driver;
   public DownloadPage(WebDriver driver) {
       this.driver=driver;
   }
   By middleText=By.xpath("//h1[contains(text(),'Get WordPress')]");
   public String getMiddleText(){
       return driver.findElement(middleText).getText();
   }
}