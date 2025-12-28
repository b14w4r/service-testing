package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WikiArticlePage extends BaseWebPage {
  private final By heading = By.id("firstHeading");
  private final By toc = By.id("toc");

  public WikiArticlePage(WebDriver driver) { super(driver); }

  public String headingText() {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(heading)).getText();
  }

  public boolean tocVisible() {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(toc)).isDisplayed();
  }
}
