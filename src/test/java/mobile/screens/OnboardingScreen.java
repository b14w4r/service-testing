package mobile.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;

public class OnboardingScreen {
  private final AndroidDriver driver;

  public OnboardingScreen(AndroidDriver driver) {
    this.driver = driver;
  }

  public void skipIfPresent() {
    try {
      driver.findElement(AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button")).click();
    } catch (NoSuchElementException ignored) {
      // onboarding might be absent
    }
  }
}
