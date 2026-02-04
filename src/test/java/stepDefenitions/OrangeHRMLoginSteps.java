package stepDefenitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class OrangeHRMLoginSteps {
WebDriver driver;

    @Given("I launch chrome browser")
    public void i_launch_chrome_browser() {
        System.setProperty("webdriver.chrome.driver","C://chromedriver-win64//chromedriver-win64//chromedriver.exe");
driver=new ChromeDriver();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }
    @When("I open Orange HRM home page")
    public void i_open_orange_hrm_home_page() {
driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }
    @Then("I verify that logo present on page")
    public void i_verify_that_logo_present_on_page() {
        boolean status=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div")).isDisplayed();
        //Thread.sleep(3000);
        Assert.assertEquals(true,status);

    }
    @Then("close browser")
    public void close_browser() {
driver.quit();
    }
}
