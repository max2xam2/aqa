package java.firstHW.test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class FirstHWTest {
  protected WebDriver driver;
  protected WebDriverWait webDriverWait;

  @BeforeEach
  public void openStrFirstHW(){
    WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
    webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(30));
    driver.manage().window().maximize();
  }

  @AfterEach
  public void closeStrFirstHW(){
    driver.quit();
  }

  public WebDriver getDriver() {
    return driver;
  }

  public WebDriverWait getWebDriverWait() {
    return webDriverWait;
  }

  public void setDriver(WebDriver driver) {
    this.driver = driver;
  }

  public void setWebDriverWait(WebDriverWait webDriverWait) {
    this.webDriverWait = webDriverWait;
  }
}
