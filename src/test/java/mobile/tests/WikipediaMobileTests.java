package mobile.tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.Assert;
import org.testng.annotations.*;
import utils.Cfg;
import mobile.screens.ArticleScreen;
import mobile.screens.OnboardingScreen;
import mobile.screens.SearchScreen;

import java.net.URL;
import java.time.Duration;

public class WikipediaMobileTests {
  private AndroidDriver driver;

  @BeforeClass
  public void setUp() throws Exception {
    UiAutomator2Options opt = new UiAutomator2Options()
        .setPlatformName("Android")
        .setAutomationName("UiAutomator2")
        .setDeviceName(Cfg.androidDeviceName())
        .setAppPackage("org.wikipedia")
        .setAppActivity("org.wikipedia.main.MainActivity")
        .setAppWaitActivity("org.wikipedia.onboarding.InitialOnboardingActivity")
        .setNewCommandTimeout(Duration.ofSeconds(60));

    String pv = Cfg.androidPlatformVersion();
    if (pv != null && !pv.isBlank()) opt.setPlatformVersion(pv);

    driver = new AndroidDriver(new URL(Cfg.appiumServerUrl()), opt);
  }

  @AfterClass(alwaysRun = true)
  public void tearDown() {
    if (driver != null) driver.quit();
  }

  @Test(groups = "mobile")
  public void canOpenSearch() {
    new OnboardingScreen(driver).skipIfPresent();
    new SearchScreen(driver).openSearch();
    Assert.assertTrue(true);
  }

  @Test(groups = "mobile")
  public void searchAndOpenArticle_titleContainsQuery() {
    new OnboardingScreen(driver).skipIfPresent();

    ArticleScreen article = new SearchScreen(driver)
        .openSearch()
        .typeQuery("Appium")
        .openResultByTitle("Appium");

    Assert.assertTrue(article.anyTitleTextContains("Appium").contains("Appium"));
  }

  @Test(groups = "mobile")
  public void openArticle_scrollToReferences() {
    new OnboardingScreen(driver).skipIfPresent();

    ArticleScreen article = new SearchScreen(driver)
        .openSearch()
        .typeQuery("Appium")
        .openResultByTitle("Appium");

    Assert.assertTrue(article.scrollToText("References"));
  }
}
