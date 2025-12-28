package mobile.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;

public class ArticleScreen {
  private final AndroidDriver driver;

  public ArticleScreen(AndroidDriver driver) {
    this.driver = driver;
  }

  public String anyTitleTextContains(String expected) {
    String ui = String.format("new UiSelector().textContains(\\\"%s\\\")", expected);
    WebElement el = driver.findElement(AppiumBy.androidUIAutomator(ui));
    return el.getText();
  }

  public boolean scrollToText(String text) {
    try {
      String ui = String.format(
          "new UiScrollable(new UiSelector().scrollable(true)).scrollTextIntoView(\\\"%s\\\")",
          text);
      driver.findElement(AppiumBy.androidUIAutomator(ui));
      return true;
    } catch (Exception e) {
      return false;
    }
  }
}
