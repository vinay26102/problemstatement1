package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
public class HomePage{
   WebDriver driver;
   WebDriverWait wait;
   public HomePage(WebDriver driver) {
       this.driver=driver;
       this.wait=new WebDriverWait(driver,Duration.ofSeconds(15));
   }
   public String getPageTitle() {
       return driver.getTitle();
   }
   public void clickGetWordPress() {
	   wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Get WordPress"))).click();
   }
   public void clickCommunity() {
	   wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Community"))).click();
   }
   public void clickPhotoDirectory() {
	   wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Photo Directory"))).click();
   }
}