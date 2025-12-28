package web.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.Cfg;
import web.pages.WikiArticlePage;
import web.pages.WikiMainPage;

public class WikipediaWebTests {
  private WebDriver driver;

  @BeforeClass(alwaysRun = true)
  public void setUp() {
    WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
    driver.manage().window().maximize();
  }

  @AfterClass(alwaysRun = true)
  public void tearDown() {
    if (driver != null)
      driver.quit();
  }

  @Test(groups = "web")
  public void openMainPage_hasCorrectHeading() {
    driver.get(Cfg.webBaseUrl() + "/wiki/Main_Page");
    System.out.println("URL=" + driver.getCurrentUrl());
    System.out.println("TITLE=" + driver.getTitle());

    WikiMainPage main = new WikiMainPage(driver);
    Assert.assertEquals(main.headingText(), "Main Page");
  }

  @Test(groups = "web")
  public void searchArticle_opensCorrectTitle() {
    driver.get(Cfg.webBaseUrl() + "/wiki/Main_Page");
    WikiMainPage main = new WikiMainPage(driver);

    WikiArticlePage article = main
        .typeSearch("Selenium (software)")
        .submitSearch();

    Assert.assertEquals(article.headingText(), "Selenium (software)");
  }

  @Test(groups = "web")
  public void randomArticle_headingNotEmpty() {
    driver.get(Cfg.webBaseUrl() + "/wiki/Special:Random");
    System.out.println("URL=" + driver.getCurrentUrl());
    System.out.println("TITLE=" + driver.getTitle());

    WikiArticlePage article = new WikiArticlePage(driver);
    Assert.assertTrue(article.headingText() != null && !article.headingText().trim().isEmpty());
  }

  @Test(groups = "web")
  public void article_hasTableOfContents() {
    driver.get(Cfg.webBaseUrl() + "/wiki/Selenium_(software)");
    System.out.println("URL=" + driver.getCurrentUrl());
    System.out.println("TITLE=" + driver.getTitle());

    WikiArticlePage article = new WikiArticlePage(driver);
    Assert.assertTrue(article.tocVisible());
  }
}
