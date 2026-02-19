package stepdefinitions;
import base.BaseClass;
import pages.*;
import org.testng.Assert;
import io.cucumber.java.After;
import io.cucumber.java.en.*;
public class CompleteProcess extends BaseClass {
    HomePage home;
    DownloadPage download;
    CommunityPage community;
    @Given("User launches WordPress website")
    public void launchWebsite() {
        setup();  
        home=new HomePage(driver);
        download=new DownloadPage(driver);
        community=new CommunityPage(driver);
    }
    @Then("Verify page title")
    public void verifyTitle() {
        Assert.assertTrue(driver.getTitle().contains("WordPress"));
    }
    @When("User clicks Get WordPress")
    public void clickDownload() {
        home.clickGetWordPress();
    }
    @Then("Verify middle text as {string}")
    public void verifyText(String expected) {
        Assert.assertEquals(download.getMiddleText(), expected);
    }
    @When("User clicks on Community and Photo Directory")
    public void clickCommunity() {
        driver.navigate().to("https://wordpress.org/photos/");
    }
    @When("User searches for {string}")
    public void searchPic(String name) {
        community.searchPicture(name);
    }
    @Then("Verify pictures are displayed")
    public void verifyPictures() {
        Assert.assertTrue(community.areImagesDisplayed());
    }
    @After
    public void closeBrowser() {
        exitBrowser();
    }
}