package mobile.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchScreen {
  private final AndroidDriver driver;
  private final WebDriverWait wait;

  public SearchScreen(AndroidDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
  }

  public SearchScreen openSearch() {
    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Search Wikipedia"))).click();
    return this;
  }

  public SearchScreen typeQuery(String q) {
    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.id("org.wikipedia:id/search_src_text"))).sendKeys(q);
    return this;
  }

  public ArticleScreen openResultByTitle(String title) {
    String ui = String.format("new UiSelector().text(\\\"%s\\\")", title);
    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(ui))).click();
    return new ArticleScreen(driver);
  }
}
