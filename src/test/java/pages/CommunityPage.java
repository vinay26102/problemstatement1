package pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
public class CommunityPage {
   WebDriver driver;
   WebDriverWait wait;
   public CommunityPage(WebDriver driver) {
       this.driver=driver;
       this.wait=new WebDriverWait(driver,Duration.ofSeconds(30));
   }
   By searchBox=By.cssSelector("input[placeholder='Search photos']");
   By imageResults=By.cssSelector("img[data-testid='photo-card-image']");
   public void searchPicture(String name) {
       wait.until(ExpectedConditions.urlContains("photos"));
       WebElement search=wait.until(ExpectedConditions.elementToBeClickable(searchBox));
       search.clear();
       search.sendKeys(name);
       search.sendKeys(Keys.ENTER);
       wait.until(ExpectedConditions.urlContains("search"));
   }
   public boolean areImagesDisplayed() {
       try{
           Thread.sleep(3000);
       }catch(InterruptedException e) {
           e.printStackTrace();
       }
       return driver.findElements(By.tagName("img")).size()>10;
   }
}