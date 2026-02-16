package java.firstHW.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class FirstHWPages {
  By elementLastName = By.xpath("//input[@placeholder='Last Name']");
  By elementMailAdress = By.xpath("//input[@placeholder='name@example.com']");
  By elementNumberTelephone = By.xpath("//input[@placeholder='Mobile Number']");

  public WebDriver webDriver;
  public FirstHWPages(WebDriver webDriver){
    this.webDriver = webDriver;
  }


  By elementName = By.xpath("//input[@placeholder='First Name']");

  public void enterElementName(String text){
    WebElement webElement = webDriver.findElement(elementName);
    webElement.click();
    webElement.sendKeys(text);
  }

  public void enterElementLastName(String text){
    WebElement webElement = webDriver.findElement(elementLastName);
    webElement.click();
    webElement.sendKeys(text);
  }

  public void enterElementMailAdress(String text){
    WebElement webElement = webDriver.findElement(elementMailAdress);
    webElement.click();
    webElement.sendKeys(text);
  }

  public void enterElementNumberTelephone(String text){
    WebElement webElement = webDriver.findElement(elementNumberTelephone);
    webElement.click();
    webElement.sendKeys(text);
  }

  public static void main(String[] args) {
    WebDriver driver = new ChromeDriver(); // Не забудь WebDriverManager.chromedriver().setup();
    driver.get("https://demoqa.com/automation-practice-form");

    FirstHWPages page = new FirstHWPages(driver);
    System.out.println(driver.findElements(page.elementName).size());
    System.out.println(driver.findElements(page.elementLastName).size());

    System.out.println(driver.findElements(page.elementMailAdress).size());

    System.out.println(driver.findElements(page.elementNumberTelephone).size());

    System.out.println(driver.findElements(By.xpath("//input[@placeholder='First Name']")).size());

    driver.quit();
  }


}
