package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WikiMainPage extends BaseWebPage {
  private final By heading = By.id("firstHeading");
  private final By searchInput = By.id("searchInput");
  private final By searchButton = By.id("searchButton");

  public WikiMainPage(WebDriver driver) { super(driver); }

  public String headingText() {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(heading)).getText();
  }

  public WikiMainPage typeSearch(String q) {
    wait.until(ExpectedConditions.elementToBeClickable(searchInput)).clear();
    driver.findElement(searchInput).sendKeys(q);
    return this;
  }

  public WikiArticlePage submitSearch() {
    wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    return new WikiArticlePage(driver);
  }
}
