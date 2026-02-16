package firstHW.elementsTests;

import java.firstHW.test.FirstHWTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import firstHW.test.FirstHWTest;
import firstHW.pages.FirstHWPages;


public class FirstHWElementsTests extends FirstHWTest {
  FirstHWPages firstHWPages;

  @BeforeEach
  @Override
  public void openStrFirstHW(){
    super.openStrFirstHW();
    firstHWPages = new FirstHWPages(getDriver());
    getDriver().get("https://demoqa.com/automation-practice-form");
  }

  @Test
  public void firstTest() throws InterruptedException {
    firstHWPages.enterElementName("Maksim");
    firstHWPages.enterElementLastName("Ne Maksim");
    firstHWPages.enterElementMailAdress("maksim_xam@mail.ru");
    firstHWPages.enterElementNumberTelephone("89381072888");
    Thread.sleep(10000);
  }
}
